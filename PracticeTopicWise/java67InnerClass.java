package PracticeTopicWise;

public class java67InnerClass {
    public static void main(String[] args) {
        System.out.println("Hello World");

        A obj =  new A();
        obj.show();

        // to Access metods of an inner class need to follwo below to create an object of inner class
        //if you make inner class a static class then we can create without object
        //A.B obj1 = new A.B ();
        // outer class you can't make it as a static class
        A.B obj1 = obj.new B ();
        obj1.config();
    }
}

class A {
    int age;
    public void show(){
        System.out.println("show");
    }

    class B {
    public void config(){
        System.out.println("config");
    }
    }
}