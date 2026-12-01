package producer_consumer;

import java.util.ArrayList;
import java.util.List;

public class SharedBuffer {
	public SharedBuffer(int capacity) {
		this.capacity = capacity;
		buffer = new ArrayList<Integer>();
	}

	public synchronized void produce(int value) throws InterruptedException {
		if (buffer.size() == capacity) {
			System.out.println("Queue full. Producer is waiting...");
			wait();
		}
		buffer.add(value);
		System.out.println("Produced: " + value);

		// Notify the waiting consumer thread that an item is available
		notifyAll();
	}

	public synchronized int consume() throws InterruptedException {
		while (buffer.isEmpty()) {
			System.out.println("Queue empty. Consumer is waiting...");
			wait();
		}
		
		int value = buffer.getLast();
		buffer.removeLast();
        System.out.println("Consumed: " + value);

        // Notify the waiting producer thread that space has freed up
        notifyAll(); 
        return value;
	}

	private int capacity = 0;
	private List<Integer> buffer;
}
