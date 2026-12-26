package method;

public class TypeOfMethods {

    static void main() {
        hello();
        greet("Sawpnil");
        String time=time();
        System.out.println("time "+time);

        int res=add(10,10,11);
        System.out.println("Add = "+res);
    }


    static void hello()
    {
        System.out.println("Hello Hello");
    }


    static void greet(String name)
    {
        System.out.println("Your name is "+name);
        System.out.println("Good Morning "+name);
    }

    static String time()
    {
        return "12:10";
    }

    static int add(int a, int b, int c)
    {
        int res=a+b+c;
        return res;
    }

}
