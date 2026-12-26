package Learning.TestPackage;

public class Exercise {
    public static void main(String[] args) {
        // TODO: Print numbers 1 to 5 using for loop

        String result = "For Loop:";
        int i = 1 ;
        for (; i<=5; i++){
            result = result + " "+ i;
        }
        System.out.println(result);

        // TODO: Print numbers 1 to 5 using while loop
        i = 1 ;
        result = "While Loop:";

        while (i<=5){
            result = result + " "+ i;
            i++;
        }
        System.out.println(result);

        // TODO: Print numbers 1 to 5 using do-while loop

        i = 1 ;
        result = "Do-While Loop:";

        do {
            result = result + " "+ i;
            i++;
        }
        while (i<=5);
        System.out.println(result);
    }
}
