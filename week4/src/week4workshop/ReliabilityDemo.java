package week4workshop;


public class ReliabilityDemo {
	public static void main(String[] args) {
		String[] prices = { "100", "250", "abc", "50" };
		int total = 0;

		// one wrong value does not stop the whole program
		for (String price : prices) {
			try {
				total += Integer.parseInt(price);
				System.out.println("Added " + price);
			} catch (NumberFormatException e) {
				System.out.println("Skipped wrong value: " + price);
			}
		}

		System.out.println("Total = " + total);
	}
}
