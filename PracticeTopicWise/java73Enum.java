package PracticeTopicWise;

public class java73Enum {
    public static void main(String[] args) {
        System.out.println("Inside main method of java73Enum");
    Status [] ss = Status.values();

        for(Status s: ss) {
            System.out.println(s + " " + s.ordinal());
        }

    }
}

enum Status {
    Running, Failed, Pending, Success;
}