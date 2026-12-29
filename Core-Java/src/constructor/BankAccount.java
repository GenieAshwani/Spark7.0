package constructor;

public class BankAccount {

    static int lastNumber=1000;
    int number;
    String owner;
    double balance;

    BankAccount(String owner)
    {
        this(owner,0);
    }

    BankAccount(String owner,double opening)
    {
        lastNumber++;
        this.number=lastNumber;
        this.owner=owner;
        this.balance=(opening>0) ?opening:0;
    }

    void deposit(double amount)
    {
        if(amount>0) balance+=amount;
    }

    boolean withdraw(double amount)
    {
        if(amount<=0 || amount > balance) return false;
        balance-=amount;
        return true;
    }

    void show()
    {
        System.out.println(number+"   "+owner+ "   "+balance );
    }

    static void main() {
        BankAccount shyam=new BankAccount("shyam",5000);
        BankAccount riya=new BankAccount("riya");

        shyam.show();
        riya.show();
    }

}
