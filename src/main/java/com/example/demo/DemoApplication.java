package com.example.demo;

import com.example.demo.service.DemoService;
import com.example.demo.task.CounterThread;
import com.example.demo.task.LoggerRunnable;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Set;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner run(DemoService demoService) {
		return args -> {

			Thread thread1 = new CounterThread(demoService, 1);
			Thread thread2 = new CounterThread(demoService, 2);

			Thread runnableThread1 =
					new Thread(new LoggerRunnable(demoService, 1), "LoggerThread-1");
			Thread runnableThread2 =
					new Thread(new LoggerRunnable(demoService, 2), "LoggerThread-2");

			thread1.start();
			thread2.start();
			runnableThread1.start();
			runnableThread2.start();

			System.out.println("Active threads:");

			Set<Thread> threads = Thread.getAllStackTraces().keySet();
			threads.forEach(t ->
					System.out.println(t.getName())
			);
		};
	}
}
