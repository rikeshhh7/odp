package week4workshop;


import java.util.Scanner;

class InvalidAgeException extends Exception {
	InvalidAgeException(String message) {
		super(message);
	}
}

public class AgeCheck {

	static void checkAge(int age) throws InvalidAgeException {
		if (age < 18) {
			throw new InvalidAgeException("Age must be 18 or above");
		}
		System.out.println("You are eligible");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your age: ");

		try {
			checkAge(Integer.parseInt(sc.nextLine()));
		} catch (InvalidAgeException e) {
			System.out.println(e.getMessage());
		} catch (NumberFormatException e) {
			System.out.println("Please enter a valid age");
		}
		sc.close();
	}
}
