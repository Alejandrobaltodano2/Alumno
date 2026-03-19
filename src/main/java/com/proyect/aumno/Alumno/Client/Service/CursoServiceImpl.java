package com.proyect.aumno.Alumno.Client.Service;

import com.proyect.aumno.Alumno.Client.Messaging.ReplyInbox;
import com.proyect.aumno.Alumno.Client.Models.Command;
import com.proyect.aumno.Alumno.Client.Models.CommandType;
import com.proyect.aumno.Alumno.Client.Models.Reply;
import com.proyect.aumno.Alumno.Client.Models.ReplyStatus;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Service
public class CursoServiceImpl {

    private final StreamBridge bridge;
    private final ReplyInbox replyInbox;
    private static  final Logger logger = LoggerFactory.getLogger(CursoServiceImpl.class);

    public CursoServiceImpl(StreamBridge bridge, ReplyInbox replyInbox) {
        this.bridge = bridge;
        this.replyInbox = replyInbox;
    }
    @CircuitBreaker(name = "cursoService", fallbackMethod = "fallbackListCursos")
    public Reply<?> listCursos(Boolean activo,Duration timeOut) throws ExecutionException, InterruptedException, TimeoutException {
        Command<Object>  cmd = new Command<>(CommandType.READ_CURSOS,activo,null,null);
        return sendAndAwait(cmd,timeOut);
    }

    @CircuitBreaker(name = "cursoService", fallbackMethod = "fallbackBusquedaCursos")
    public Reply<?>postBusquedaCursosAlumno(Set<String> nombreCursos,Boolean activo,Duration timeOut) throws ExecutionException, InterruptedException, TimeoutException {
        Command<Object>  cmd = new Command(CommandType.READ_CURSO_BY_ID,activo,null,nombreCursos);
        logger.info("body-> {}",cmd.body());
        return sendAndAwait(cmd,timeOut);
    }


    private Reply<?> sendAndAwait(Command<?> cmd, Duration timeout) throws InterruptedException, ExecutionException, TimeoutException {
        String correlecionId = UUID.randomUUID().toString();
        logger.info("Curso ID  -> {}", correlecionId);

        var future = replyInbox.register(correlecionId);
        var msg = MessageBuilder.withPayload(cmd).setHeader("correlationId",correlecionId).build();
        boolean sent = this.bridge.send("commands-out-0",msg);
        if(!sent) throw new IllegalArgumentException("No se pudo enviar el comando a kafka");

        return future.get(timeout.toMillis(), TimeUnit.MILLISECONDS);
    }

    private Reply<?> fallbackListCursos(Boolean activo, Duration timeOut, Throwable ex) {
        return new Reply<>(ReplyStatus.ERROR, "Servicio de cursos no disponible", null);
    }

    private Reply<?> fallbackBusquedaCursos(Set<String> nombreCursos, Boolean activo, Duration timeOut, Throwable ex) {
        return new Reply<>(ReplyStatus.ERROR, "Servicio de cursos no disponible", null);
    }
}
