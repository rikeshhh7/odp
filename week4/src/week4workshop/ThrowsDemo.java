package week4workshop;


import java.io.FileReader;
import java.io.IOException;

public class ThrowsDemo {

	// this method does not handle the exception, it passes it to the caller
	static void openFile() throws IOException {
		FileReader reader = new FileReader("data10.txt");
		System.out.println("File opened");
		reader.close();
	}

	public static void main(String[] args) {
		try {
			openFile();
		} catch (IOException e) {
			System.out.println("Handled in main: " + e.getMessage());
		}
	}
}
