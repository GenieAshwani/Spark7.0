package constructor;

public class Phone {

    int battery=50;
    Phone(int battery)
    {
        System.out.println("before "+battery);
        this.battery=battery;
        System.out.println("after "+battery);
    }

    static void main() {
        new Phone(100);
    }
}
