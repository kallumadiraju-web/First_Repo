package PracticeTopicWise;

public class java74EnumIfSwitch {
    public static void main(String[] args) {
       // System.out.println("Inside main method of java74EnumIfSwitch");

        Status s = Status.Success;

        if (s == Status.Pending)
            System.out.println("Status is Pending");
        else if  (s == Status.Running)
            System.out.println("Status is Running");
        else if (s == Status.Failed)
            System.out.println("Status is Failed");
        else
            System.out.println("Status is Success");

        switch(s) {
            case Pending:
                System.out.println("Switch Status is Pending");
                break;

                case Running:
                    System.out.println("Switch Status is Running");
                    break;

                    case Failed:
                        System.out.println("Switch Status is Failed");
                        break;

                        default:
                            System.out.println("Switch Status is Success");
        }


    }
}

enum Status {
    Running, Failed, Pending, Success;
}