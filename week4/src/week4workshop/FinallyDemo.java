package week4workshop;


public class FinallyDemo {
	public static void main(String[] args) {
		try {
			int result = 10 / 0;
			System.out.println(result);
		} catch (ArithmeticException e) {
			System.out.println("Exception handled");
		} finally {
			System.out.println("finally block always runs");
		}
	}
}
