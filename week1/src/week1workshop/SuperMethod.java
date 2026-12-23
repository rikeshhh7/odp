
package week1workshop;

class Vehicle6 {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car6 extends Vehicle6 {
    @Override
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class SuperMethod {
    public static void main(String[] args) {
        Car6 c = new Car6();
        c.start();
    }
}

