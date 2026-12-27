package PracticeTopicWise;

public class java70NeedOfInterface {
    public static void main(String[] args) {
        System.out.println("Main method inside the java70NeedOfInterface");
        computer lap = new laptop();
        computer desk =  new desktop();
        developer dev =  new developer();
        dev.devApp(lap);
    }
}

class developer{
    public void devApp(computer lap)
        {
        lap.code();
        }
}
//Instead of abstract , we can create interfact , instread os extend we need to use implements

//abstract class computer  {
//    public abstract void code();
//
//}
//class laptop extends computer {
//    public void code()
//        {
//        System.out.println("Coding in laptop");
//        }
//}
//
//class desktop extends computer {
//    public void code()
//        {
//        System.out.println("Coding in desktop");
//        }
//}

interface  computer  {
      void code();

}
class laptop implements computer {
    public void code()
    {
        System.out.println("Coding in laptop");
    }
}

class desktop implements computer {
    public void code()
    {
        System.out.println("Coding in desktop");
    }
}