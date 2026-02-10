package com.example.demo.calcservice;

import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;
@Service
public class CalculateService implements Calculate{

    @Override
    public int calc() {
        return ThreadLocalRandom.current().nextInt(10,100)+15;
    }
}
