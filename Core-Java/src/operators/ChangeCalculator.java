package operators;

public class ChangeCalculator {

    static void main() {

        int a=10;
        System.out.println(a/3);
        System.out.println(a%3);


        int paid=500;
        int bill=347;

        int change=paid-bill;
        System.out.println("change = "+change);
        System.out.println("100 x "+ (change/100));

        change=change%100;
        System.out.println("50 x "+(change/50));

        change=change%50;

        System.out.println("10 x" +(change / 10));
        change=change%10;
        System.out.println("1 x"+ change);

    }
}
