package decision;

public class NestedIfDemo {
    static void main() {
        String username="Admin";
        int pass=1234;

        if(username.equals("Admin"))
        {
            if(pass==1234)
            {
                System.out.println("Login Successful");
            }
            else {
                System.out.println("Login fail");
            }
        }
        else {
            System.out.println("User not fount");
        }
    }
}
