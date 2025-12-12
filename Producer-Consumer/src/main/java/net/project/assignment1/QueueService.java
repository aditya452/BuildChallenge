package net.project.assignment1;

import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.Queue;

@Service
public class QueueService {

    private final Queue<Item> queue = new LinkedList<>();
    private final int CAPACITY = 5;

    public synchronized void produce(Item item) throws InterruptedException {
        while (queue.size() == CAPACITY) {
            System.out.println("Buffer is full. Producer is waiting...");
            wait(); // wait until space is free
        }

        queue.add(item);
        System.out.println("Produced: " + item.getValue());

        notifyAll(); // wake consumer
    }

    public synchronized Item consume() throws InterruptedException {
        while (queue.isEmpty()) {
            wait(); // wait until an item is available
        }

        Item item = queue.poll();
        System.out.println("Consumed: " + item.getValue());

        notifyAll(); // wake producer
        return item;
    }
}
