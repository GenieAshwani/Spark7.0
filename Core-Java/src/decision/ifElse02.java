package decision;

public class ifElse02 {
    static void main() {
        int marks=82;
        if(marks>=40)
        {
            System.out.println("Grade C");
        }
        else if(marks>=75)
        {
            System.out.println("Grade A");
        }
        else if(marks>=65)
        {
            System.out.println("Grade B");
        }
        else if(marks>=90)
        {
            System.out.println("Grade A+");
        }
        else {
            System.out.println("Fail");
        }
    }
}
