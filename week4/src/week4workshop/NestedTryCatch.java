package week4workshop;


public class NestedTryCatch {
	public static void main(String[] args) {
		try {
			System.out.println("Outer try block");
			try {
				System.out.println(10 / 0);
			} catch (ArithmeticException e) {
				System.out.println("Inner catch: divide by zero");
			}

			int[] arr = { 1, 2, 3 };
			System.out.println(arr[10]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Outer catch: wrong array index");
		}
	}
}
