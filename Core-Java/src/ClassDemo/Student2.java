package ClassDemo;

public class Student2 {
    String name;
    static String school="CFS";
    static int count=0;

    static void showCount()
    {
        System.out.println(count+" Student at "+school);
    }

    static void main() {
        Student2 s1= new Student2();
        s1.name="riya";

        Student2 s2= new Student2();
        s2.name="Aman";

        System.out.println(s1.name);
        System.out.println(s1.school);

        System.out.println(s2.name);
        System.out.println(s2.school);

        s2.school="CofeForSuccess";
        System.out.println("--------------------------");

        System.out.println(s1.name);
        System.out.println(s1.school);

        System.out.println(s2.name);
        System.out.println(s2.school);



        //System.out.println(Student2.school);
    }
}
