package week4workshop;


public class ThrowVsThrows {

	// throw is used inside the method to actually throw an exception
	static void useThrow(int num) {
		if (num < 0) {
			throw new IllegalArgumentException("Negative value given to useThrow");
		}
	}

	// throws is written with method name to say it may give an exception
	static void useThrows() throws InterruptedException {
		Thread.sleep(500);
		System.out.println("useThrows finished");
	}

	public static void main(String[] args) {
		try {
			useThrow(-5);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}

		try {
			useThrows();
		} catch (InterruptedException e) {
			System.out.println("Thread interrupted");
		}
	}
}
