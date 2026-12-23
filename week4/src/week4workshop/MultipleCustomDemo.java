package week4workshop;


class InvalidNameException extends Exception {
	InvalidNameException(String message) {
		super(message);
	}
}

class InvalidMarksException extends Exception {
	InvalidMarksException(String message) {
		super(message);
	}
}

public class MultipleCustomDemo {

	static void addStudent(String name, int marks) throws InvalidNameException, InvalidMarksException {
		if (name.isEmpty()) {
			throw new InvalidNameException("Name cannot be empty");
		}
		if (marks < 0 || marks > 100) {
			throw new InvalidMarksException("Marks are not valid");
		}
		System.out.println("Student added: " + name);
	}

	public static void main(String[] args) {
		String[] names = { "Ram", "", "Sita" };
		int[] marks = { 80, 70, 150 };

		for (int i = 0; i < names.length; i++) {
			try {
				addStudent(names[i], marks[i]);
			} catch (InvalidNameException e) {
				System.out.println(e.getMessage());
			} catch (InvalidMarksException e) {
				System.out.println(e.getMessage());
			}
		}
	}
}
