package Loop;

public class FoorLoop02 {
    static void main() {
        int round=0;

        for(byte b=1;b<200;b++)
        {
            round++;
            System.out.println("round = "+round);

            if(round==300)
            {
                System.out.println("we stopped it after 300 rounds");
                break;
            }
        }
    }
}
