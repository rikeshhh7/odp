package week4workshop;


import java.io.FileReader;
import java.io.IOException;

public class CheckedUnchecked {
	public static void main(String[] args) {
		// checked exception: compiler forces us to handle it
		try {
			FileReader reader = new FileReader("missing.txt");
			reader.close();
		} catch (IOException e) {
			System.out.println("Checked exception: " + e.getClass().getSimpleName());
		}

		// unchecked exception: compiler does not force us, it happens at runtime
		try {
			String text = null;
			text.length();
		} catch (NullPointerException e) {
			System.out.println("Unchecked exception: " + e.getClass().getSimpleName());
		}
	}
}
