package constructor;

public class AccountTest {
     static void main() {
        Account a1=new Account("saving",224L);
        /*a1.type="saving";
        a1.accountNum=232123455554L;*/

        System.out.println("Account type = "+a1.type);
        System.out.println("Account num = "+a1.accountNum);

        Account a2=new Account("current",8765567890L);
        a2.accountNum=8765567890L;
        System.out.println("Account type = "+a2.type);
        System.out.println("Account num = "+a2.accountNum);



    }
}
