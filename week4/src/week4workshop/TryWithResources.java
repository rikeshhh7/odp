package week4workshop;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TryWithResources {
	public static void main(String[] args) {
		// first creating a file so that we have something to read
		try (FileWriter writer = new FileWriter("sample.txt")) {
			writer.write("Hello Java\nException Handling\n");
		} catch (IOException e) {
			System.out.println("Could not write file");
		}

		// reader is closed automatically, no need of finally
		try (BufferedReader br = new BufferedReader(new FileReader("sample.txt"))) {
			String line;
			while ((line = br.readLine()) != null) {
				System.out.println(line);
			}
		} catch (IOException e) {
			System.out.println("Could not read file: " + e.getMessage());
		}
	}
}
