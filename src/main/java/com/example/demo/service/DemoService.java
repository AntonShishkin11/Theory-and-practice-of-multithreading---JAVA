package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class DemoService {

    public void printInfo(String threadName, int number) {
        System.out.println(
                "Thread name: " + threadName + ", number: " + number
        );
    }
}
