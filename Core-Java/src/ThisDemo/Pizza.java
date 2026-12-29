package ThisDemo;

public class Pizza {
    String text="Pizza";


    Pizza add(String toppings)
    {
        text=text+" + "+toppings;
        return this;
    }

    void serve()
    {
        System.out.println(text);
    }

    static void main() {
        new Pizza().add("cheese").add("corn").add("paneer").serve();
    }
}
