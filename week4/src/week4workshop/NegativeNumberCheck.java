package week4workshop;


import java.util.Scanner;

class NegativeNumberException extends Exception {
	NegativeNumberException(String message) {
		super(message);
	}
}

public class NegativeNumberCheck {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");

		try {
			int num = sc.nextInt();
			if (num < 0) {
				throw new NegativeNumberException("Number cannot be negative");
			}
			System.out.println("You entered: " + num);
		} catch (NegativeNumberException e) {
			System.out.println(e.getMessage());
		} catch (java.util.InputMismatchException e) {
			System.out.println("Please enter an integer only");
		}
		sc.close();
	}
}
