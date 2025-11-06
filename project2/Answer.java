import java.util.ArrayList;

public class Answer {

  public static ArrayList<Answer> answerA = new ArrayList<Answer>(100);
  String text;
  boolean bool;
  public Answer(String text, boolean bool) {
    this.text = text;
    this.bool = bool;
  }

}