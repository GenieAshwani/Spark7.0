package ArrayDemo;

public class ArrayTest2 {
    static void main() {
        String[] names={"Riya", "Priya","Aman"};

        for(int i=0;i<names.length;i++)
        {
            System.out.println(i+"   "+names[i]);  /// by index
        }

        //foreach loop
        for(String name:names)
        {
            System.out.println(name);
        }
    }
}
