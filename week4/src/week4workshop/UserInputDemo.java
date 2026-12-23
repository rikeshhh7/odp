package week4workshop;


import java.util.Scanner;

public class UserInputDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// keep asking until the user gives a correct number
		while (true) {
			System.out.print("Enter a number: ");
			try {
				int num = Integer.parseInt(sc.nextLine());
				System.out.println("Square is " + (num * num));
				break;
			} catch (NumberFormatException e) {
				System.out.println("Invalid input, try again");
			}
		}
		sc.close();
	}
}
