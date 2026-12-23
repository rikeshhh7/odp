package week4workshop;


public class MultiCatch {
	public static void main(String[] args) {
		try {
			String text = null;
			System.out.println(text.length());
		} catch (ArithmeticException | NullPointerException e) {
			System.out.println("Caught: " + e.getClass().getSimpleName());
		}

		try {
			int[] arr = new int[2];
			arr[3] = Integer.parseInt("5");
		} catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
			System.out.println("Caught: " + e.getClass().getSimpleName());
		}
	}
}
