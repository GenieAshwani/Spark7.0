package decision;

public class ElectrycityBill {
    static void main() {
        int unit=260;
        int bill;
        if(unit<=100)
        {
            bill=unit*5;
        }
        else if (unit<=200) {
            bill=100*5 + (unit-100)*7;
        }
        else {
            bill=100*5+100*7+(unit-200)*10;
        }
        System.out.println("Units : "+unit+" Bill : rs"+bill);
    }
}
