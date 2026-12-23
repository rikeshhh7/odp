package week4workshop;


public class MultipleExceptions {
	public static void main(String[] args) {
		// change choice to 1, 2 or 3 to get different exceptions
		for (int choice = 1; choice <= 3; choice++) {
			try {
				if (choice == 1) {
					System.out.println(10 / 0);
				} else if (choice == 2) {
					int[] arr = new int[3];
					System.out.println(arr[5]);
				} else {
					String name = null;
					System.out.println(name.length());
				}
			} catch (ArithmeticException e) {
				System.out.println("ArithmeticException handled");
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println("ArrayIndexOutOfBoundsException handled");
			} catch (NullPointerException e) {
				System.out.println("NullPointerException handled");
			}
		}
	}
}
