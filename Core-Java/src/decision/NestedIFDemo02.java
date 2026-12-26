package decision;

public class NestedIFDemo02 {
    static void main() {
        int a=45,b=75,c=63;

        if (a >= b)
        {
            if(a>=c)
            {
                System.out.println("Largest = "+a);
            }
            else {
                System.out.println("Largest = "+c);
            }
        }
        else {
            if(b>=c)
            {
                System.out.println("Largest ="+b);
            }
            else {
                System.out.println("Largest "+c);
            }
        }
    }
}
