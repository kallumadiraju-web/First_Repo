import Learning.*;

class hello {

    public static void main (String[] args){
        int i = 256;
        byte b = (byte) i;
        float f = 3.6f;
        int t = (int) f;
        System.out.println("byte value: "+ i);
        System.out.println("byte value: "+ t);

        //Type prmotion
        byte a = 10;
        byte b1 = 30;
        int result = a * b1;
        System.out.println("reult: "+ result);

    }
}