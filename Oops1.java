

public class Oops1 {
    public static void main(String args[]){
        int i = 1;
        int j = 10;
        calculator calc = new calculator();
        int res1 = calc.add(i,j);
        System.out.println("Result from the method:"+ res1);
    }
}
class calculator{
    public int add  (int num1, int num2){
        int result = num1 + num2;
        return result;
    }
}
