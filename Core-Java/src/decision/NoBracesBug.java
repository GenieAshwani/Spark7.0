package decision;

public class NoBracesBug {
    static void main() {
        int marks=20;
        if(marks>=40)
        {
            System.out.println("Pass");
        }
        else {
            System.out.println("Fail");
        }

        System.out.println("OK");


    }
}
