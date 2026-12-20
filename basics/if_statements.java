package basics;

import java.util.Scanner;

public class if_statements {
  public static void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter your marks: ");
    int a = sc.nextInt();

    if (a >= 30 && a > 0) {

      if (a <= 100) {
        System.out.println("your passed");
      } else {
        System.out.println("invalid marks");
      }
    } else if (a <= 0) {
      System.out.println("invalid marks");

    } else {
      System.out.println("you are failed");
    }
    sc.close();

  }
}
