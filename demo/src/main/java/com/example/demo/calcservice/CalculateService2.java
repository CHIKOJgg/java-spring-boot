package com.example.demo.calcservice;

import org.springframework.stereotype.Service;

@Service
public class CalculateService2 implements Calculate{
    @Override
    public int calc() {
        return 123;
    }
}
