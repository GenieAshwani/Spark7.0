package decision;

public class MordenSwitch {
    static void main() {
        int day=7;
        switch (day)
        {
            case 1,7 -> System.out.println("Weekend");
            case 2, 3,4,5,6 -> System.out.println("Weekday");
            default -> System.out.println("Invalid");
        }
        String type = switch (day)
        {
            case 1,7 -> "Holiday";
            case 2, 3,4,5,6 -> "Working day";
            default -> "Unknown";
        };
        System.out.println("type = "+type);

        int month=4;
        int days=switch (month)
        {
            case 4,6,9,11->30;
            case 2->
            {
                System.out.println("not checking lear year here");
                yield 28;
            }
            default -> 31;
        };
        System.out.println("days "+days);
    }
}
