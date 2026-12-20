public class OopsThisSuperClass {
    public static void main(String[] args) {

        B obj = new B(5);

    }
}

class A {

    public A () {
        System.out.println("Insider Default constructor of A : ");
    }

    public A (int i) {
        this();
        System.out.println("Insider Parameterized constructor of A with Param: " + i);
    }
}

class B extends A {
    public B ()
        {
            super(5);
        System.out.println("Insider Default constructor of B : ");
        }
    public B(int i) {
        this();
        System.out.println("Insider Parameterized constructor of B with Param : " + i);
    }
}