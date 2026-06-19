package producer_consumer;

import producer_consumer.SharedBuffer;

public class Producer extends Thread {
	
	public Producer(SharedBuffer buffer) {
		this.buffer = buffer;
	}
	
	public void run() {
		try {
			while (true) {
				buffer.produce(value++);
				Thread.sleep(600);
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private SharedBuffer buffer;
	private int value=0;

}
