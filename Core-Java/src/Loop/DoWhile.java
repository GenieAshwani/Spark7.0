package Loop;

public class DoWhile {
    static void main() {
        int x=10;

        while(x<5)
        {
            System.out.println("while body runs");
        }


        do{
            System.out.println("do-while body run once x = "+x);
        }while(x<5);
    }
}
