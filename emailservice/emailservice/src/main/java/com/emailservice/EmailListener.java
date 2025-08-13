package com.emailservice;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class EmailListener {

    @RabbitListener(queues = com.emailservice.RabbitConfig.QUEUE_NAME)
    public void sendWelcomeEmail(UserDTO user) {
        System.out.println("📧 Sending welcome email to: "+user.getEmail());
        // Add real email sending logic here
    }
}
