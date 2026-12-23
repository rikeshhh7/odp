/*
 Exception Hierarchy

 Object
   |
 Throwable
   |-- Error (serious problems, not handled usually)
   |     |-- VirtualMachineError
   |     |     |-- StackOverflowError
   |     |     |-- OutOfMemoryError
   |     |-- AssertionError
   |
   |-- Exception
         |-- IOException (checked)
         |     |-- FileNotFoundException
         |-- SQLException (checked)
         |-- InterruptedException (checked)
         |-- RuntimeException (unchecked)
               |-- ArithmeticException
               |-- NullPointerException
               |-- IllegalArgumentException
               |     |-- NumberFormatException
               |-- IndexOutOfBoundsException
                     |-- ArrayIndexOutOfBoundsException
*/
package week4workshop;



public class HierarchyDemo {
	public static void main(String[] args) {
		try {
			int number = Integer.parseInt("abc");
			System.out.println(number);
		} catch (NumberFormatException e) {
			// printing all parent classes of this exception
			Class<?> c = e.getClass();
			while (c != null) {
				System.out.println(c.getSimpleName());
				c = c.getSuperclass();
			}
		}
	}
}
