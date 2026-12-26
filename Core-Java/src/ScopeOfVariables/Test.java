package ScopeOfVariables;

public class Test {

    static int a;
    static void main() {
        System.out.println(a);
        print();
    }

   static void print()
    {
        int marks=10;
        System.out.println(marks);
        System.out.println("Hello ji");
    }

    void hello()
    {
        System.out.println("hello");
    }

    void m1()
    {
        hello();
        System.out.println("m1");
        print();
    }
}
