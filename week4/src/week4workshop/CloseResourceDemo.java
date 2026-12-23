package week4workshop;


import java.io.FileWriter;
import java.io.IOException;

public class CloseResourceDemo {
	public static void main(String[] args) {
		FileWriter writer = null;

		try {
			writer = new FileWriter("notes.txt");
			writer.write("Learning finally block");
			System.out.println("Data written");
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			try {
				if (writer != null) {
					writer.close();
					System.out.println("File closed");
				}
			} catch (IOException e) {
				System.out.println("Could not close file");
			}
		}
		// database connection is also closed in finally in the same way
	}
}
