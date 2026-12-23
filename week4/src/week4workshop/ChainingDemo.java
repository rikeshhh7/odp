package week4workshop;


public class ChainingDemo {

	static void process() throws Exception {
		try {
			System.out.println(10 / 0);
		} catch (ArithmeticException e) {
			// the original exception is passed as the cause
			throw new Exception("Calculation failed", e);
		}
	}

	public static void main(String[] args) {
		try {
			process();
		} catch (Exception e) {
			System.out.println("Message: " + e.getMessage());
			System.out.println("Cause: " + e.getCause());
		}
	}
}
