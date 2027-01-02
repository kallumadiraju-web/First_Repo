package PracticeTopicWise;
import  java.lang.annotation.ElementType;

public class java76Annotation  {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
    }
}

public class A {
    public void show()  {
        System.out.println(" In Method A");
    }
}

class B extends A {
    @java.lang.Override
    public void show() {
       System.out.println(" In Method B");
    }
}