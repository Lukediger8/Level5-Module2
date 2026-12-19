package _03_Threaded_Greeting;

public class ThreadedGreeter implements Runnable{
	private int i;
	public ThreadedGreeter(int i) {
		// TODO Auto-generated constructor stub
		 this.i = i;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		int n = i+1;
		System.out.println("Hello from thread number: " + i);
		if(i <= 50) {
			Thread r = new Thread(new ThreadedGreeter(n));
		r.start();
		try {
			r.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
	
}
