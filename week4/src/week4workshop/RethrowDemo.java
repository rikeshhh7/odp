package week4workshop;


public class RethrowDemo {

	static void check() {
		try {
			int[] arr = new int[2];
			System.out.println(arr[5]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Caught inside check()");
			throw e; // throwing the same exception again
		}
	}

	public static void main(String[] args) {
		try {
			check();
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Caught again in main");
		}
	}
}
