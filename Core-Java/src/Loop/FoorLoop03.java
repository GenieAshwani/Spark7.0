package Loop;

public class FoorLoop03 {
    static void main() {
        int step=0;

        for(double d=0.0;d!=1.0;d+=0.1)
        {
            System.out.println(d);
            step++;
            if(step==12)
            {
                System.out.println("stopped");
                break;
            }
        }
    }
}
