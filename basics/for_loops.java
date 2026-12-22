package basics;

import java.util.Scanner;

public class for_loops {
  public static void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter value of n: ");
    int n = sc.nextInt();
    for (int i = 1; i <= n; i++) {

      System.out.println(i);

      sc.close();
    }
  }

}
