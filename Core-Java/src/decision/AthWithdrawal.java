package decision;

public class AthWithdrawal {
    static void main() {
        int bal=5000;
        int amount=2000;

        if(amount%100==0 && amount<=bal)
        {
            bal-=amount;
            System.out.println("Withdrawal Successful. Remaining Balance "+bal);
        }
        else {
            System.out.println("Transaction Failed:");
        }
    }
}
