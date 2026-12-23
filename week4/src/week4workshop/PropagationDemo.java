package week4workshop;


public class PropagationDemo {

	static void method3() throws Exception {
		System.out.println("Inside method3");
		throw new Exception("Problem in method3");
	}

	static void method2() throws Exception {
		System.out.println("Inside method2");
		method3();
	}

	static void method1() throws Exception {
		System.out.println("Inside method1");
		method2();
	}

	public static void main(String[] args) {
		try {
			method1();
		} catch (Exception e) {
			System.out.println("Caught in main: " + e.getMessage());
		}
	}
}
