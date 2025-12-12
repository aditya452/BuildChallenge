package net.project.assignment1;

public class Producer implements Runnable {

    private final QueueService queueService;

    public Producer(QueueService queueService) {
        this.queueService = queueService;
    }

    @Override
    public void run() {
        int counter = 1;

        while (counter <= 10) {
            try {
                queueService.produce(new Item(counter));
                Thread.sleep(100);
                counter++;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
