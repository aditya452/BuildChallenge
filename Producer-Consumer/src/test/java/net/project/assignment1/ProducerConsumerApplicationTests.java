package net.project.assignment1;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProducerConsumerApplicationTests {

	@Test
	public void testProduceConsume() throws Exception {
		QueueService queue = new QueueService();

		queue.produce(new Item(42));
		Item item = queue.consume();

		assertEquals(42, item.getValue());
	}

	@Test
	public void testConsumerWaitsWhenQueueIsEmpty() throws Exception {
		QueueService queue = new QueueService();

		Thread consumer = new Thread(() -> {
			try {
				queue.consume();  // should block until produce() is called
			} catch (Exception ignored) {}
		});

		consumer.start();

		Thread.sleep(500); // ensure consumer starts run

		assertEquals(Thread.State.WAITING, consumer.getState()); // still waiting

		queue.produce(new Item(10));

		consumer.join(1000);
		assertFalse(consumer.isAlive()); // consumer finished after item produced
	}

	@Test
	public void testProducerWaitsWhenQueueIsFull() throws Exception {
		QueueService queue = new QueueService();

		// Fill capacity
		for (int i = 0; i < 5; i++) {
			queue.produce(new Item(i));
		}

		Thread producer = new Thread(() -> {
			try {
				queue.produce(new Item(99)); // should block until consumer consumes
			} catch (Exception ignored) {}
		});

		producer.start();

		Thread.sleep(500); // ensure producer starts run
		assertEquals(Thread.State.WAITING, producer.getState());

		queue.consume(); // free space

		producer.join(1000);
		assertFalse(producer.isAlive());
	}

}
