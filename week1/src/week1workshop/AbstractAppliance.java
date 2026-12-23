
package week1workshop;

abstract class Appliance {
    void turnOn() {
        System.out.println("Appliance turned on.");
    }

    abstract void operate();
}

class WashingMachine extends Appliance {
    void operate() {
        System.out.println("Washing machine is washing clothes.");
    }
}

public class AbstractAppliance {
    public static void main(String[] args) {
        WashingMachine w = new WashingMachine();

        w.turnOn();
        w.operate();
    }
}
