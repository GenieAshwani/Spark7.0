package ClassDemo;

import ClassAndObject.Student;

public class StudentDemo {
    String name;
    int marks;


    static void main() {
        StudentDemo s1=new StudentDemo();
        s1.name="riya";
        s1.marks=23;

        System.out.println(s1.marks);
        System.out.println(s1.name);

        StudentDemo s2=new StudentDemo();
        s2.marks=80;
        s2.name="hari";

        System.out.println(s2.marks);
        System.out.println(s2.name);

        StudentDemo s3=s1;
        System.out.println(s3.marks);
        System.out.println(s3.name);

        s3.marks=88;
        System.out.println(s3.name);
        System.out.println(s1.name);



    }
}
