class Student{
    String name;
    int age;
    char gender;
}

public class OopsArray3{
    public static void main (String args[]){

        Student s1 = new Student();
        s1.name = "Raju";
        s1.age=30;
        s1.gender = 'M';

        Student s2 = new Student();
        s2.name = "Kiran";
        s2.age=35;
        s2.gender = 'M';

        Student s3 = new Student();
        s3.name = "Anu";
        s3.age=25;
        s3.gender = 'F';

         System.out.println(s3);

        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for (int i = 0; i < students.length; i++) {
            System.out.print("Name: "+ students[i].name);
            System.out.print(" Age: "+ students[i].age);
            System.out.print(" Gender: "+ students[i].gender);
            System.out.println();
        }


    }
}