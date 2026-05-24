package com.example.bai2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TestRunner implements CommandLineRunner {

    private final DemoService demoService;

    public TestRunner(DemoService demoService) {
        this.demoService = demoService;
    }

    @Override
    public void run(String... args) {

        demoService.checkDiscount("U001", "VIP");

        demoService.checkDiscount("U002", "EXPIRED");

        demoService.checkDiscount("U003", "ABC");

    }
}