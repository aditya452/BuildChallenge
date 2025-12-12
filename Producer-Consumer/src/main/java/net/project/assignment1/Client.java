package net.project.assignment1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class Client {
    @Autowired private QueueService queueService;

    @PostConstruct
    public void run() throws InterruptedException {
        Producer producer = new Producer(queueService);
        Consumer consumer = new Consumer(queueService);

        Thread t1 = new Thread(producer);
        Thread t2 = new Thread(consumer);

        t1.start();
        t2.start();
    }
}
