import java.util.Scanner;
import java.util.ArrayList;

public class Question {
  public static ArrayList<Question> questionA = new ArrayList<Question>(100);
  Scanner input = new Scanner(System.in);
  String text;
  int score;

  public Question(String text, int score) {
    this.text = text;
    this.score = score;
  }
}
