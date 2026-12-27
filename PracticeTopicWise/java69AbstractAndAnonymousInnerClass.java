package PracticeTopicWise;

public class java69AbstractAndAnonymousInnerClass  {
    public static void main(String[] args) {
        System.out.println("Inside main method of java69AbstractAndAnonymousInnerClass");
        A obj = new A (){
            public void show(){
                System.out.println("Show method in the main class ");
            }
            public void config() {
                System.out.println("Inside config method of java69AbstractAndAnonymousInnerClass");
            }
        };
        obj.show();
        obj.config();
        }
    }

abstract class A{
    public abstract void show();
    public abstract void config();
}

//B Class is there to implement the show method
//class B extends A{
//    public void show(){
//        System.out.println("inside B show method");
//    }
//}

//instead of creating one more class to just implement the abstract method we can
// create a anonymous class when we are creating an object to a abstract class
