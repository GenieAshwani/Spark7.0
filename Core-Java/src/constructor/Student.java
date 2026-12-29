package constructor;

public class Student {
    String name;
    int marks;
    String city;

    Student(String name)
    {
        this.name=name;
    }

    Student(String name,int marks)
    {
        this.name=name;
        this.marks=marks;
    }

    Student(String name,int marks,String city)
    {
        this.name=name;
        this.marks=marks;
        this.city=city;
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
        Student s1=new Student("riya");
        s1.show();
        s1.test();

        System.out.println(s1.name);

        Student s2=new Student("ravi",19);

        System.out.println(s2.name);
    }
}
