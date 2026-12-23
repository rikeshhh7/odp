
package week1workshop;

interface A {
    default void show() {
        System.out.println("Default method from A");
    }
}

interface B {
    default void show() {
        System.out.println("Default method from B");
    }
}

class C implements A, B {
    @Override
    public void show() {
        A.super.show();
        B.super.show();
    }
}

public class DefaultConflict {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}
