public class OopsMethodOverriding {
    public static void main(String[] args) {
        System.out.println("Insider Parameterized constructor of human");
        calc c = new advCalc();
        int result = c.add(5,6);
        System.out.println(result);
    }
}

class calc{
    public int add (int a, int b){
        return a+b;
    }

    public int sub (int a, int b){
        return a-b;
    }
}

class advCalc extends calc{
    public int add (int a, int b){
        return a+b+1;
    }
    public int sub (int a, int b){
        return a-b-1;
    }
}
