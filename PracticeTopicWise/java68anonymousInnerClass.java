package PracticeTopicWise;

public class java68anonymousInnerClass
{
    public static void main(String[] args)
    {
        System.out.println("main");
        // while clearing object itself we are creating method and implmentation as this will invoke only once

        A obj = new B (){
            public void show(){
                System.out.println("Show method in the main class ");
            }
        };
        obj.show();



    }
}

class A {
    public void show(){
        System.out.println("Inside A Class show");
    }
}

class B extends A {
    public void show(){
        System.out.println(" Inside B Class show");
    }
}