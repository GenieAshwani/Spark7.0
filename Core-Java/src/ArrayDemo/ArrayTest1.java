package ArrayDemo;

public class ArrayTest1 {
    static void main() {
        int[] marks={78,32,44,55,66};
        int total=0;
        for(int i=0;i<marks.length;i++)
        {
            total=total+marks[i];
        }

        System.out.println(total);


        String name="ravi";
        System.out.println(name.length());
    }
}
