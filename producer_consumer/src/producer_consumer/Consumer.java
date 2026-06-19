package producer_consumer;

import producer_consumer.SharedBuffer;

public class Consumer extends Thread {
	
	public Consumer(SharedBuffer buffer) {
		this.buffer = buffer;
	}
	
	public void run() {
		try {
			while (true) {
				buffer.consume();
				Thread.sleep(300);
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private SharedBuffer buffer;
}
