package ClassDemo;

public class Person {
    String name;
    int marks;

    void show()
    {
        System.out.println("name "+name+" marks = "+marks);
        System.out.println("name "+this.name+" marks = "+this.marks);
    }

    static void main() {
        Person p1= new Person();
        p1.name="priya";
        p1.marks=44;

        Person p2= new Person();
        p2.name="ravi";
        p2.marks=34;

        p1.show();
        p2.show();


    }
}
