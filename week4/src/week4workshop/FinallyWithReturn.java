package week4workshop;


public class FinallyWithReturn {

	static int fromTry() {
		try {
			return 1;
		} finally {
			System.out.println("finally runs after return in try");
		}
	}

	static int fromCatch() {
		try {
			return 10 / 0;
		} catch (ArithmeticException e) {
			return 2;
		} finally {
			System.out.println("finally runs after return in catch");
		}
	}

	public static void main(String[] args) {
		System.out.println("Returned: " + fromTry());
		System.out.println("Returned: " + fromCatch());
	}
}
