package com.example.demo.task;

import com.example.demo.service.DemoService;

public class CounterThread extends Thread {

    private final DemoService demoService;
    private final int number;

    public CounterThread(DemoService demoService, int number) {
        super("CounterWorker-" + number);
        this.demoService = demoService;
        this.number = number;
    }

    @Override
    public void run() {
        demoService.printInfo(getName(), number);
    }
}
