package StringDemo;

public class StringTest {

    static void main() {
        String city="Mumbai";
        System.out.println(city.charAt(3));

        String s="Java Full Stack";
        System.out.println(s.length());
        System.out.println(s.charAt(0));
        System.out.println(s.indexOf("full"));
        System.out.println(s.contains("Stack"));
        System.out.println(s.substring(5,10));  //start,end-1
        System.out.println(s.toUpperCase());
        System.out.println(s.replace("Java","Web"));
        System.out.println(s.startsWith("Java"));
        System.out.println(s.isEmpty());

        System.out.println(s);
        String upperCase = s.toUpperCase();
        System.out.println(upperCase);
    }
}
