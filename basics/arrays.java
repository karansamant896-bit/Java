package basics;

public class arrays {
  public static void main() {
    // declaration
    int arr[];
    // allocation
    arr = new int[5]; // 1 integer take 4 byte then 5 integer will take 20 byte memory.
    // initialisation
     /*int brr[] = { 10, 23, 32, 45, 50 };
    System.out.println("value of 0 index:" + brr[0]);
    System.out.println("value of 1 index:" + brr[1]);*/
    int crr[] = {10,20,30,40,50};
    int n = crr.length;
for(int index=0; index<=n-1;index++){
System.out.println(crr[index]);
}

  }
}
