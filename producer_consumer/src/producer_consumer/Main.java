package producer_consumer;

import producer_consumer.*;

public class Main {

	public static void main(String[] args) {
		SharedBuffer buffer = new SharedBuffer(10);
		Producer producer = new Producer(buffer);
		Consumer consumer = new Consumer(buffer);
		producer.start();
		consumer.start();
	}

}
