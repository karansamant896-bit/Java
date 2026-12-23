package basics;

import java.util.Scanner;

public class methods {

  static void table_of_n(int n){

    for(int i = 1;i<=10;i++){

      System.out.println(n+"*"+i+"="+(n*i));

    }

  }
  public static void main(){
  Scanner sc = new Scanner(System.in);

        System.out.println("enter the value of n: ");
        int n = sc.nextInt();
        table_of_n(n);

        sc.close();

  }

}
