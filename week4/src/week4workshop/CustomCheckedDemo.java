// extends Exception, so it is a checked exception
package week4workshop;



class LowBalanceException extends Exception {
	LowBalanceException(String message) {
		super(message);
	}
}

public class CustomCheckedDemo {

	// throws is compulsory for checked exception
	static void withdraw(int balance, int amount) throws LowBalanceException {
		if (amount > balance) {
			throw new LowBalanceException("Not enough balance");
		}
		System.out.println("Remaining balance: " + (balance - amount));
	}

	public static void main(String[] args) {
		try {
			withdraw(1000, 1500);
		} catch (LowBalanceException e) {
			System.out.println("Checked: " + e.getMessage());
		}

		// unchecked exception, compiler does not ask for try-catch
		try {
			Object value = "hello";
			Integer num = (Integer) value;
			System.out.println(num);
		} catch (ClassCastException e) {
			System.out.println("Unchecked: ClassCastException");
		}
	}
}
