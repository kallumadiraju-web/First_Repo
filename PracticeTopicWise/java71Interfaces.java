package PracticeTopicWise ;

public class java71Interfaces {
    public static void main(String[] args) {
        System.out.println("Inside main method of java71Interfaces");
        //A obj = new B;
        //or
        A obj;
        obj = new B();
        obj.show();
        obj.config();

    }
}

interface A{
    int age = 20;
    String area= "Hyderabad";

    void show();
    void config();

}

class  B implements A{
    @Override
    public void show() {
        System.out.println("Inside show method of B");
    }
    @Override
    public void config() {
        System.out.println("Inside config method of B");
    }
}