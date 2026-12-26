package Loop;

public class All {
    static void main() {
        System.out.println(sumFor(10)+ "    "+sumWhile(10));
    }

    static int sumFor(int n)
    {
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            sum+=i;
        }
        return sum;
    }


    static int sumWhile(int n)
    {
        int sum=0;
        int i=1;
        while(i<=n) {
            sum += i;
            i++;
        }
        return sum;
    }
}
