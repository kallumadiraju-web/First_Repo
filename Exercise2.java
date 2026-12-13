class Exercise2
{
    public static void main (String[] args){
        double num1 = 7;
        double num2 = 3;
        char   operator = '+';
        String again = "Y";
        double result = 0;

        while (again == "Y"){
            if (num2 == 0) {
                System.out.println("Cannot divide by zero.");
                again = "N";
            }
            else if (operator == '+') {
                result = num1 + num2;
                again = "N";
            }
            else if (operator == '-') {
                result = num1 - num2;
                again = "N";
            }
            else if (operator == '*') {
                result = num1 * num2;
                again = "N";
            }
            else if (operator == '/') {
                result = num1 / num2;
                again = "N";
            }
        }

        System.out.println("Result: "+ result);
        System.out.println("Thank you for using the calculator.");
    }
}