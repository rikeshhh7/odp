package week4workshop;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadUserFile {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter file name: ");
		String fileName = input.nextLine();

		try (Scanner fileReader = new Scanner(new File(fileName))) {
			while (fileReader.hasNextLine()) {
				System.out.println(fileReader.nextLine());
			}
		} catch (FileNotFoundException e) {
			System.out.println("File not found: " + fileName);
		}
		input.close();
	}
}
