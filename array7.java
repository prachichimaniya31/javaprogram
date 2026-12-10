import java.util.Scanner;
  class arraysum{
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     System.out.println(size);
     int size = sc.nextInt();
     int[] arr = new int[size];
     int sum = 0;
     for (i=0; i<size; i++)
    {
      System.out.println("enter number");
     arr[i] =sc.nextInt();
    }
          for (i=0; i<size; i++)
        {
          sum = sum + arr[i];
       System.out.println("sum of element=" +sum);
   }
}