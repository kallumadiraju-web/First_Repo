class Computer {
    public void playMusic (){
        System.out.println("Music Playing ..!");
    }

    public String getmePen (int cost){
        if (cost <= 10)
                return "Starting Pen price is 10$";
        else
            return "Pen";
    }
}

public class Oops2{
    public  static void main(String args[]){
        System.out.println("Inside Main Method");
        Computer com  = new Computer();
        com.playMusic ();
        String result = com.getmePen (12);
        System.out.println(result);
    }
}