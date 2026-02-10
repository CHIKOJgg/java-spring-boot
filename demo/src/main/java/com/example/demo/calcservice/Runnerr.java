package com.example.demo.calcservice;

import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Runnerr implements CommandLineRunner {
    private final Calculate calculate;
    Runnerr(@Qualifier("calculateService2") Calculate calculate){
        this.calculate = calculate;
    }

    @Override
    public void run(String @NonNull ... args) throws Exception {
        System.out.println(calculate.calc());;
    }
}
