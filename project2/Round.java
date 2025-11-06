import java.util.Scanner;
import java.util.Random;

public class Round {

  static Question question1 = new Question(null, 0);
  static Answer answer1 = new Answer(null, false);

  static Scanner input = new Scanner(System.in);
  static Random generator = new Random();

  public static void start() {

    for (int i = 0; i < 3; i++) {

      int[] cate = new int[3];
      System.out.println("round " + (i + 1) + " :");
      System.out.println("choose a categorize");

      for (int t = 0; t < 3; t++) {


        int j;
        while (true) {
          j = generator.nextInt(6) + 1;
          if (j != cate[0] && j != cate[1] && j != cate[2]) {
            cate[t] = j;
            break;
          }
        }
        switch (j) {
          case 1:
            System.out.println("1- math");
            break;
          case 2:
            System.out.println("2- history");
            break;
          case 3:
            System.out.println("3- art");
            break;
          case 4:
            System.out.println("4- movies");
            break;
          case 5:
            System.out.println("5- sports");
            break;
          case 6:
            System.out.println("6- geography");
            break;
          default:
            System.out.println("Invalid choice");
            break;
        }

      }
      int x = input.nextInt();
      Categorize.cate(x);
      Categorize.filereader();
      game();
      Categorize.changecate();
    }
  }

  public static void game() {

    int[] que = new int[3];
    que[0] = que[1] = que[2] = -1;

    int v, i;
    for (int t = 0; t < 3; t++) {

      while (true) {
        v = generator.nextInt((Question.questionA.size())) ;
        if (v != que[0] && v != que[1] && v != que[2]) {
          que[t] = v;
          question1 = Question.questionA.get(v);
          System.out.println(question1.text);
          i = 4 * v;
          for (int j = 0; j < 4; j++) {
            answer1 = Answer.answerA.get(i + j);
            System.out.println((j + 1) + "- " + answer1.text);
          }
          break;
        }

      }
      int x = input.nextInt();
      answer1 = Answer.answerA.get(i + x - 1);
      if (answer1.bool) {
        Main.user1.score += question1.score;
        System.out.println("score : " + Main.user1.score);
      }
    }
  }

}
