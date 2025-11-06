import java.util.Scanner;

public class User {
    static Scanner input = new Scanner(System.in);

    protected String emaile;
    protected String username;
    protected String password;

    public User(String emaile, String username, String password) {
        this.emaile = emaile;
        this.username = username;
        this.password = password;
    }

    public boolean login() {
        System.out.println("password :");
        String x = input.next();
        return x.equals(password);
    }
}
