//package Learning.TestPackage;

class A {
    public void show() {
        System.out.println("Inside A Class Show Method");
    }
}

class B extends A {

    public void show() {
        System.out.println("Inside B Class Show Method");
    }
}

class C extends A {
    public void show() {
        System.out.println("Inside C Class Show Method");
    }
}

public class DynamicMethodDispatch
{
    public static void main(String[] args)
    {

        System.out.println("Inside the Main Method");

        A obj = new B ();
        obj.show();

       // obj = new C ();
       // obj.show();

        //obj = new A();
        //obj.show();

    }
}