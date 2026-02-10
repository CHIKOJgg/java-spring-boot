package com.example.demo.messageservice;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class Runner implements CommandLineRunner {
    private final MessageService messageService;
    @Override
    public void run(String... args) throws Exception {
        System.out.println(messageService.getMessage());
    }
}
