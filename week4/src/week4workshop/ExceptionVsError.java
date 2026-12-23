package week4workshop;


public class ExceptionVsError {

	// this method calls itself forever, so the stack gets full
	static void callAgain() {
		callAgain();
	}

	public static void main(String[] args) {
		// Exception: a problem in the program that we can handle
		try {
			int a = 10 / 0;
			System.out.println(a);
		} catch (ArithmeticException e) {
			System.out.println("Exception caught: " + e.getMessage());
		}

		// Error: a serious problem in the JVM, normally we should not catch it
		// it is caught here only to show the difference
		try {
			callAgain();
		} catch (StackOverflowError e) {
			System.out.println("Error occurred: StackOverflowError");
		}
	}
}
