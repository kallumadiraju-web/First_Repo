 class A{
public void show1(){
    System.out.println("Inside A Class Show method");

}
}

class B extends A{
    public void show2(){
        System.out.println("Inside B Class Show method");
    }
}

public class CastingExample  {
    public static void main(String[] args) {

        System.out.println("Inside Main Method of public class ");

        A obj = new B (); //Up Casting
        obj.show1();

        B obj2 = (B) obj; //Down casting
        obj2.show2();

    }
}