import java.util.Scanner;

public class Main {
  static Scanner input = new Scanner(System.in);
  static Player user1 = new Player(null, null, null, 0);
  static Manager manager1 = new Manager(null, null, null);
  static int k = 0;
  public static int error(String emaile, String username, String password) {
    k = 0;
    if (checkname(username) == 0) {
      k = 3;
    }
    for (int i = 0; i < Player.playerA.size(); i++) {
      user1 = Player.playerA.get(i);
      if ((user1.emaile.compareTo(emaile)) == 0) {
        k = 2;
        break;
      }
    }
    for (int i = 0; i < Manager.managerA.size(); i++) {
      manager1 = Manager.managerA.get(i);
      if ((manager1.emaile.compareTo(emaile)) == 0) {
        k = 2;
        break;
      }
    }
    if (!regex(emaile)) {
      k = 1;
    }
    return k;
  }
  public static void log() {

    System.out.println("username :");
    String a = input.next();

    for (int i = 0; i < Player.playerA.size(); i++) {
      user1 = Player.playerA.get(i);
      if ((user1.username.compareTo(a)) == 0) {
        k = 1;
        break;
      }
    }
    for (int i = 0; i < Manager.managerA.size(); i++) {
      manager1 = Manager.managerA.get(i);
      if ((manager1.username.compareTo(a)) == 0) {
        k = 2;
        break;
      }
    }

    if (k == 0) {
      System.out.println(" you have to sign up first");
    } else if (k == 1) {
      if (user1.login()) {
        System.out.println("secceeded");
        usermenu();
      } else {
        System.out.println("failed");
      }
    } else if (k == 2) {
      if (manager1.login()) {
        System.out.println("secceeded");
        managermenu();
      } else {
        System.out.println("failed");
      }
    }
    k = 0;
  }

  public static void usermenu() {

    int x = 0;
    while (x != 5) {
      System.out.println("1- edit account");
      System.out.println("2- delete account");
      System.out.println("3- game");
      System.out.println("4- score");
      System.out.println("5- exit");

      x = input.nextInt();

      switch (x) {
        case 1:
          user1.edit();
          break;

        case 2:
          if (delete()) {
            x = 5;
          }
          break;

        case 3:
          Round.start();
        case 4:
          System.out.println("Score:" + user1.score);
      }
    }
  }

  public static void managermenu() {

    int x = 0;
    while (x != 4) {
      System.out.println("1- view list of users");
      System.out.println("2- delete user");
      System.out.println("3- add admin(only for the Owner)");
      System.out.println("4- exit");

      x = input.nextInt();
      if (x == 1) {

        if (Player.playerA.size() == 0) {
          System.out.println("there is no user");
        } else {
          for (int i = 0; i < Player.playerA.size(); i++) {
            user1 = Player.playerA.get(i);
            System.out.println((i + 1) + " - " + user1.username);
            System.out.println("----------------------------------");
          }
        }

      } else if (x == 2) {

        if (Player.playerA.size() == 0) {
          System.out.println("thsre is no user to delete");
        } else {
          System.out.println("witch user ?");
          for (int i = 0; i < Player.playerA.size(); i++) {
            user1 = Player.playerA.get(i);
            System.out.println((i + 1) + " - " + user1.username);
          }
          int i = input.nextInt();
          user1 = Player.playerA.get(i - 1);
          delete();
        }
      } else if (x == 3) {

        System.out.println("if you're the owner please inter your password else you can't add admin");
        int i = input.nextInt();
        if (i == 887766) {
          Player.signup(1);
          manager1 = Manager.managerA.get(0);
        }
      }

    }

  }

  public static boolean delete() {
    int x = 0;
    while (x != 2) {
      System.out.println("1- delete");
      System.out.println("2- back");
      x = input.nextInt();
      if (x == 1) {
        Player.playerA.remove(user1);
        System.out.println("secceeded");
        return true;
      }
    }
    return false;

  }

  public static int checkname(String username) {
    int x = -1;
    for (int i = 0; i < Player.playerA.size(); i++) {
      user1 = Player.playerA.get(i);
      x = user1.username.compareTo(username);
      if (x == 0) {
        break;
      }
    }
    for (int i = 0; i < Manager.managerA.size(); i++) {
      manager1 = Manager.managerA.get(i);
      x = manager1.username.compareTo(username);
      if (x == 0) {
        break;
      }
    }
    return x;
  }

  private static boolean regex(String a) {

    String regex = "[a-zA-Z0-9.-_]{6,30}@[ge]mail.com";
    return a.matches(regex);

  }

  public static void main(String[] args) {

    Manager.managerA.add(new Manager("f.goli1122@gmail.com", "Owner", "887766"));

    int x = 0;
    while (x != 3) {
      System.out.println("1- sign up");
      System.out.println("2- log in");
      System.out.println("3- exit");

      x = input.nextInt();
      switch (x) {
        case 1:
          Player.signup(0);
          break;
        case 2:
          log();
          break;
      }
    }

  }

}
