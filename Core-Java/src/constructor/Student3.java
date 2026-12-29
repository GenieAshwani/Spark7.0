package constructor;

public class Student3 {
    String name="nobody";

    void Student()
    {
        name="riya";
    }

    static void main() {
        System.out.println(new Student3().name);

        Student3 s3=new Student3();
        System.out.println(s3.name);
    }
}
