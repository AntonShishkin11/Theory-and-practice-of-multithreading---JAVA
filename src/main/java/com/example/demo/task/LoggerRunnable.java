package com.example.demo.task;

import com.example.demo.service.DemoService;

public class LoggerRunnable implements Runnable {

    private final DemoService demoService;
    private final int number;

    public LoggerRunnable(DemoService demoService, int number) {
        this.demoService = demoService;
        this.number = number;
    }

    @Override
    public void run() {
        demoService.printInfo(
                Thread.currentThread().getName(),
                number
        );
    }
}
