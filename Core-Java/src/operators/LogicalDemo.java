package operators;

public class LogicalDemo {
    static void main() {
        int age=22;
        boolean hasLicense=true;
        boolean isStudent = false;

        System.out.println("can drive = "+ (age >=18 && hasLicense));
        System.out.println("Get discount = "+ (isStudent || age >=60));
        System.out.println("Not a student = "+ (!isStudent));
        System.out.println("age 18 to 25 "+(age>=18 && age<=25));
    }
}
