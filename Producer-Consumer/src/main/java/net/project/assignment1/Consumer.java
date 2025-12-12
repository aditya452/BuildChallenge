package net.project.assignment1;

public class Consumer implements Runnable {

    private final QueueService queueService;

    public Consumer(QueueService queueService) {
        this.queueService = queueService;
    }

    @Override
    public void run() {
        int itemsToConsume = 10;

        while (itemsToConsume > 0) {
            try {
                queueService.consume();
                Thread.sleep(500);
                itemsToConsume--;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
