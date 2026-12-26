package ClassDemo;

public class Student {
    String name; //instance
    int marks;

    //details
    void show()
    {
        System.out.println(name +" "+marks);
    }

    static void main() {
        Student s=new Student();
        System.out.println(s.name);
        System.out.println(s.marks);

        s.marks=40;
        s.name="ravi";

        System.out.println(s.name);
        System.out.println(s.marks);

    }
}
