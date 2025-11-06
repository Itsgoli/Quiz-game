import java.util.ArrayList;

public class Player extends User {
  public static ArrayList<Player> playerA = new ArrayList<Player>(100);
  static int k;
  int score;

  public Player(String emaile, String username, String password, int score) {
    super(emaile, username, password); // فراخوانی سازنده کلاس User
    this.score = score;
  }

  public static void signup(int t) {
    while (true) {
      k = 0;

      System.out.println("emaile :");
      String emaile = input.next();

      System.out.println("username :");
      String username = input.next();

      System.out.println("password :");
      String password = input.next();

      k = Main.error(emaile, username, password);
      if (k == 0) {
        if (t == 0) {
          playerA.add(new Player(emaile, username, password, 0));
        } else if (t == 1) {
          Manager.managerA.add(new Manager(emaile, username, password));
        }
        System.out.println("secceeded");
        break;
      } else if (k == 1) {
        System.out.println("please put a real email");
      } else if (k == 2) {
        System.out.println("that emaile already is in our system ");
      } else if (k == 3) {
        System.out.println("that username already is in our system ");
      }
    }
    k = 0;
  }

  public void edit() {
    int x = 0;
    while (x != 3) {
      System.out.println("choose to edit");
      System.out.println("1- username");
      System.out.println("2- password");
      System.out.println("3- back");
      x = input.nextInt();

      if (x == 1) {
        while (true) {
          System.out.println("new username: ");
          String newname = input.next();
          if (Main.checkname(newname) != 0) {
            username = newname;
            System.out.println("secceeded");
            break;
          } else {
            System.out.println("that username is already in our system");
          }
        }
      } else if (x == 2) {
        while (true) {
          System.out.println("current password");
          String oldpass = input.next();
          if (oldpass.equals(password)) {
            System.out.println("new password");
            String newpass = input.next();
            password = newpass;
            System.out.println("secceeded");
            break;
          } else {
            System.out.println("wrong password");
          }
        }
      }
    }
  }
}
