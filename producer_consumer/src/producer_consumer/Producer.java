package producer_consumer;

public class Producer extends Thread {
	public void run() {
		try {
			while (true) {
				System.out.println("Producer is working");
				Thread.sleep(500);
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
