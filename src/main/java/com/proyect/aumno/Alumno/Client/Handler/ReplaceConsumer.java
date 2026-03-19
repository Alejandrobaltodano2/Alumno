package com.proyect.aumno.Alumno.Client.Handler;

import com.proyect.aumno.Alumno.Client.Messaging.ReplyInbox;
import com.proyect.aumno.Alumno.Client.Models.Reply;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;

import java.util.function.Consumer;

@Configuration
@AllArgsConstructor
public class ReplaceConsumer {

    private final ReplyInbox replyInbox;

    @Bean
    public Consumer<Message<Reply<?>>> handleReplies()
    {
        return replyMessage ->
        {
            String corretionId = replyMessage.getHeaders().get("correlationId", String.class);
            replyInbox.complete(corretionId,replyMessage.getPayload());
        };
    }

}