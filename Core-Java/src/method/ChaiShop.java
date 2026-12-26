package method;

public class ChaiShop {

    static void main() {

        double aman=40;
        double amanTax=billFor(aman);
        System.out.println(amanTax);

        double riya=50;
        System.out.println(billFor(riya));
    }

    static double billFor(double price)
    {
        return price*0.05;
    }
}
