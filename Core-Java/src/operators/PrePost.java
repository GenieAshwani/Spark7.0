package operators;

public class PrePost {

    static void main() {
        int a=5;
        int b =++a;

        int c=4;
        int c2=c++;

        System.out.println(a);
        System.out.println(b);

        System.out.println("--------------");
        System.out.println(c);
        System.out.println(c2);

        int p=5;
        int k= ++p + ++p - p++ + p--;  // 6 + 7 - 7 +8;
        System.out.println(k);
        System.out.println(p);

    }
}

