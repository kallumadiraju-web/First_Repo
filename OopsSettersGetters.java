public class OopsSettersGetters
{
	public static void main(String[] args)
	{
        human obj = new human();
        obj.setAge(10);
        obj.setName("Jack");

        System.out.println(obj.getName());
        System.out.println(obj.getAge());



    }
}

class human
{
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }


    public void setAge(int age) {
        this.age = age;
    }
    public void setName(String name) {
        this.name = name;
    }

}