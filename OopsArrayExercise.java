public class OopsArrayExercise {
    public static void main(String[] args) {

        int numbers [] = {45, 22, 89, 16, 90, 33};
        int smallest = numbers[0];
        int largest = numbers[0];
        for  (int i:  numbers) {
            if (i < smallest) {
                smallest = i;
            }
            if (i > largest) {
                largest = i;
            }
        }
        System.out.println("Smallest: "+smallest);
        System.out.println("Largest: "+largest);

    }
}
