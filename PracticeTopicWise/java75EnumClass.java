package PracticeTopicWise;

public class java75EnumClass {
    public static void main(String[] args) {
        //System.out.println("Inside main method of java75EnumClass");
        //Laptop   lap = Laptop.MacBook;
        //System.out.println(lap +"   "+ lap.getPrice() );

        for(Laptop l : Laptop.values()){
            System.out.println(l +"   "+ l.getPrice() );

        }
    }
}

enum Laptop {
    MacBook(2000), XPS(2200), Surface, ThinkPad(1800);

    private int price;

    private Laptop() {
        price = 500;
    }

    private Laptop(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}