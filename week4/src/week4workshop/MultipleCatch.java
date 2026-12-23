package week4workshop;


public class MultipleCatch {
	public static void main(String[] args) {
		String[] values = { "10", "0", "hello" };

		for (int i = 0; i <= values.length; i++) {
			try {
				int num = Integer.parseInt(values[i]);
				System.out.println("100 / " + num + " = " + (100 / num));
			} catch (ArithmeticException e) {
				System.out.println("Cannot divide by zero");
			} catch (NumberFormatException e) {
				System.out.println("Not a valid number");
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println("Array index is out of range");
			} catch (Exception e) {
				// general catch should always be at the last
				System.out.println("Something went wrong");
			}
		}
	}
}
