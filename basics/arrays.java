package basics;

import java.util.Scanner;

public class arrays {
  public static void main() {
    // // declaration
    // int arr[];
    // // allocation
    // arr = new int[5]; // 1 integer take 4 byte then 5 integer will take 20 byte
    // memory.
    // // initialisation
    // int brr[] = { 10, 23, 32, 45, 50 };

    // System.out.println("value of 0 index:" + brr[0]);
    // System.out.println("value of 1 index:" + brr[1]);

    // int crr[] = { 10, 20, 30, 40, 50 };
    // int n = crr.length;
    // for (int index = 0; index <= n - 1; index++) {
    // System.out.println(crr[index]);
    // }

    // for (int val : brr) {
    // System.out.println(val);
    // }

    // int arr[] = new int[5];
    // Scanner sc = new Scanner(System.in);
    // int n = arr.length;

    // //input
    // for(int i = 0; i<=n-1;i++){
    // System.out.println("provide input for index "+i);
    // arr[i]= sc.nextInt();
    // }

    // System.out.println("Yours arrays contains: ");
    // //print
    // for(int val:arr){
    // System.out.println(val);
    // }

    // Scanner sc = new Scanner(System.in);
    // int brr[] = new int[5];

    // int b = brr.length;
    // for(int i = 0;i<=b-1;i++){
    // System.out.println("provide input for index "+i);
    // brr[i]= sc.nextInt();
    // }
    // for(int val:brr){
    // System.out.println(val);
    // }
    // sc.close();

    // int arr[] = {10,20,30,40,50};
    // int n = arr.length;
    // for(int index = 0 ; index<= n-1;index++){
    // System.out.println(arr[index]);
    // }

    // int arr[] = new int[5];
    // Scanner sc = new Scanner(System.in);
    // int n = arr.length;
    // int sum = 0;

    // for(int i = 0; i<= n-1;i++){
    // System.out.println("provide the input for index "+i);
    // arr[i] = sc.nextInt();
    // sum = sum + arr[i];
    // }
    // System.out.println("sum of the elements in your: " + sum);

    // sc.close();

    // int arr[] = new int[5];
    // Scanner sc = new Scanner(System.in);
    // int n = arr.length;
    // int sum = 1;

    // for(int i = 0; i<=n-1;i++){
    // System.out.println("Provide the input for the index "+i);
    // arr[i] = sc.nextInt();
    // sum = sum*arr[i];
    // }
    // System.out.println("multiplication of all the values in your array: "+sum);

    // sc.close();

    // int arr[] = new int[5];
    // Scanner sc = new Scanner(System.in);
    // int n = arr.length;

    // for(int i = 0; i<=n-1; i++){
    // System.out.println("Provide the input for the index "+i);
    // arr[i] = sc.nextInt();

    // }
    // int max = arr[0];
    // for(int i = 1; i < n; i++) // index yha pe i = 1 se start hora kyu ki index 0
    // ki value max mai pehele se input kardi hai aur i = 1 karke time bach raha
    // hai.

    // {
    // if (arr[i]>max) {
    // max = arr[i];
    // }
    // }

    // System.out.println( max +" is the biggest input in array");
    // sc.close();

    // int arr[] = new int[5];
    // Scanner sc = new Scanner(System.in);
    // int n = arr.length;

    // for(int i = 0; i<=n-1; i++){
    // System.out.println("Provide the input for the index "+i);
    // arr[i] = sc.nextInt();

    // }
    // int small = arr[0];
    // for(int i = 1; i < n; i++) // index yha pe i = 1 se start hora kyu ki index 0
    // ki value max mai pehele se input kardi hai aur i = 1 karke time bach raha
    // hai.

    // {
    // if (arr[i]<small) {
    // small = arr[i];
    // }
    // }

    // System.out.println( small +" is the smallest input in array");
    // sc.close();


// int arr[][] = {{1,2},
//                {3,4},
//                {5,6}};

// int rl = arr.length;
// int cl = arr[0].length;

// for(int rowindex = 0 ; rowindex <= rl-1;rowindex++){
//   for(int colindex = 0 ; colindex <= cl-1;colindex++){
// System.out.print(arr[rowindex][colindex] + " ");

//   }

// System.err.println();
// }

// int arr[][] = {{1,2},
//                {3,4,6,0,10},
//                {80,1,42},
//                {5,7,32,6},
//                {1}};

// int rl = arr.length;

// for(int rowindex = 0 ; rowindex <= rl-1;rowindex++){
//   int cl = arr[rowindex].length;
//   for(int colindex = 0 ; colindex <= cl-1;colindex++){
// System.out.print(arr[rowindex][colindex] + " ");

//   }

// System.err.println();
// }




// int arr[][] = new int[2][3];
// Scanner sc = new Scanner(System.in);

// for(int i=0;i<=arr.length-1;i++){
//   for(int j =0; j<=arr[i].length-1;j++){
//     System.out.println("provide value for row = "+i+" and for column = "+ j);
//     arr[i][j] = sc.nextInt();

//   }
// }
// sc.close();

// System.out.println("your 2D array = ");

// for(int i = 0 ; i<= arr.length-1;i++){
//   for(int j = 0; j<= arr[i].length-1;j++){
//     System.out.print(arr[i][j]+" ");
//   }
//     System.out.println();

// }





// int arr[][] = new int[2][3];
// Scanner sc = new Scanner(System.in);


// for(int i=0; i<=arr.length-1;i++){

// for(int j=0;j<=arr[i].length-1;j++){
// System.out.println("provide value for row = "+i+" and for column = "+ j);
// arr[i][j] = sc.nextInt();
// }

// }
// sc.close();

// System.out.println("multiplication of your 2D array: ");
// int sum = 0;

// for(int i=0; i<=arr.length-1;i++){

// for(int j=0;j<=arr[i].length-1;j++){
// sum = sum + arr[i][j];
// }

// }
// System.out.println(sum);


int arr[][] = new int[2][3];
Scanner sc = new Scanner(System.in);


for(int i=0; i<=arr.length-1;i++){

for(int j=0;j<=arr[i].length-1;j++){
System.out.println("provide value for row = "+i+" and for column = "+ j);
arr[i][j] = sc.nextInt();
}

}
sc.close();

System.out.println("smallest element of your 2D array: ");
int min = arr[0][0];

for(int i=0; i<=arr.length-1;i++){

for(int j=0;j<=arr[i].length-1;j++){
if (arr[i][j]<min) {
  min = arr[i][j];
}
}

}
System.out.println(min);


  }
}
