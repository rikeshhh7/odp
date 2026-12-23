
package week1workshop;

interface Runnable {
    void run();
}

class Car9 implements Runnable {
    public void run() {
        System.out.println("Car is running.");
    }
}

public class BasicInterface {
    public static void main(String[] args) {
        Car9 c = new Car9();
        c.run();
    }
}
