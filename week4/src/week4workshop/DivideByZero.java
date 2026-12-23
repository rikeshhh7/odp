package week4workshop;


public class DivideByZero {
	public static void main(String[] args) {
		int num1 = 20;
		int num2 = 0;

		try {
			int result = num1 / num2;
			System.out.println("Result: " + result);
		} catch (ArithmeticException e) {
			System.out.println("Cannot divide by zero");
		}

		System.out.println("Program continues...");
	}
}
