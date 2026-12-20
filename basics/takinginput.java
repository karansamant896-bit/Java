package basics;

import java.math.BigInteger;
import java.util.Scanner;

public class takinginput {
  public static void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter value of a:");
    int a = sc.nextInt();
    System.out.println("enter value of b:");
    int b = sc.nextInt();
    System.out.println("a+b:" + (a + b));

    System.out.println("enter value of big I:");
    BigInteger bg = sc.nextBigInteger();
    System.out.println("big int:" + bg);
    sc.close();

  }
}
