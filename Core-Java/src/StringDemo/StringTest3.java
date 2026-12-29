package StringDemo;

public class StringTest3 {

    static void main() {
        String a="Java"; //literal
        String b="Java";
        String c=new String("Java");  //new keyword

        System.out.println(a==b);
        System.out.println(a.equals(b));
        System.out.println(c.equals(b));
    }
}
