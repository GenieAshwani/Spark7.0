package operators;

public class TackValues {
    static void main() {
        int x=10;
        int y=x++ + 5;
        int z= --x + y;
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
    }
}
