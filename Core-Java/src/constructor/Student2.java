package constructor;

public class Student2 {
    String name;
    int marks;
    String city;

    Student2(String name)
    {

        this();
        this.name=name;
    }

    Student2(String name, int marks)
    {
        this.name=name;
        this.marks=marks;
    }

    Student2(String name, int marks, String city)
    {
        this.name=name;
        this.marks=marks;
        this.city=city;
    }

    public Student2() {
        System.out.println("calling default constructor");
    }

    void show()
    {
        System.out.println(name+ "  "+marks+"  "+city);
    }

    void test()
    {
        String name="test";
        System.out.println(this.name);
    }

    static void main() {
        Student2 s1=new Student2("riya");
        s1.show();



    }
}
