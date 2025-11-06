import java.io.*;
public class Categorize {
  static Question question1 = new Question(null, 0);
  static Answer answer1 = new Answer(null, false);

  static String a;
  static int k = 0;
  static int number;
  static String text;
  public static void cate(int x) {
    switch (x) {
      case 1:
        a = "math";
        break;

      case 2:
        a = "history";
        break;
      case 3:
        a = "art";
        break;
      case 4:
        a = "movies";
        break;
      case 5:
        a = "sports";
        break;
      case 6:
        a = "geography";
        break;

      default:
        a = null;
        break;

    }
  }

  public static void filereader() {

    try {
      String filename =  "project2/" + a + ".txt";

      FileReader fr = new FileReader(filename);
      BufferedReader br = new BufferedReader(fr);
      String line = null;
      k = 0;
      while ((line = br.readLine()) != null) {
        if (k == 0) {
          text = line;
          k++;
        } else if (k == 1) {
          number = Integer.parseInt(line);
          Question.questionA.add(new Question(text, number));

          k++;
        } else if (k == 2 || k == 4 || k == 6 || k == 8) {
          text = line;
          k++;
        } else if (k == 3 || k == 5 || k == 7 || k == 9) {
          number = Integer.parseInt(line);
          if (number == 0) {
            Answer.answerA.add(new Answer(text, false));

          } else {
            Answer.answerA.add(new Answer(text, true));

          }
          k++;
        }
        if (k == 10) {
          k = 0;
        }

      }

      br.close();
      fr.close();
    } catch (IOException e) {
      System.out.println("file does not exist.");

    }

  }

//  public static void filewriter() {
//    try {
//      a = "temp";
//      String filename = a + ".txt";
//      FileWriter fw = new FileWriter(filename);
//      BufferedWriter bw = new BufferedWriter(fw);
//
//      for (int i = 0; i < Question.questionA.size(); i++) {
//
//        question1 = Question.questionA.get(i);
//
//        bw.write(question1.text);
//        bw.newLine();
//
//        String str = String.valueOf(question1.score);
//        bw.write(str);
//        bw.newLine();
//
//        for (int j = 0; j < 4; j++) {
//          answer1 = Answer.answerA.get(4 * i + j);
//          bw.write(answer1.text);
//          bw.newLine();
//
//          boolean b = answer1.bool;
//
//          if (b) {
//            bw.write("1");
//            bw.newLine();
//          } else {
//            bw.write("0");
//            bw.newLine();
//          }
//
//        }
//
//      }
//
//      bw.close();
//    } catch (IOException ex) {
//      System.out.println("file does not exist.");
//    }
//
//  }

  public static void changecate() {
    Question.questionA.clear();
    Answer.answerA.clear();
  }

}
