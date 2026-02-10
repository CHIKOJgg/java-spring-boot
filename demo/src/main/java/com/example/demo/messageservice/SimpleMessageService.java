package com.example.demo.messageservice;

import org.springframework.stereotype.Component;

@Component
public class SimpleMessageService implements MessageService {
    @Override
    public String getMessage() {
        return "hello from message service";
    }
}
