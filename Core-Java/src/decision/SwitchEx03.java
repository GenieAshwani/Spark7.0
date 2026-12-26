package decision;

public class SwitchEx03 {
    static void main() {
        String command="stop";
        switch (command)
        {
            case "start":
                System.out.println("Starting....");
                break;
            case "stop":
                System.out.println("Stopping....");
                break;
            default:
                System.out.println("Unknown command");
        }

        char ch='e';

    }
}
