package method;

public class MethodInsideMethod {
    static void main() {
        greet();
    }

    static void greet()
    {

        //i need name
        String name=giveName();
        System.out.println("Hello "+name);
    }

    static String giveName()
    {
        return "Aman";
    }
}
