package net.project.assignment1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProducerConsumerApplication {

    public static void main(String[] args) throws InterruptedException {
        SpringApplication.run(ProducerConsumerApplication.class, args);
    }
}