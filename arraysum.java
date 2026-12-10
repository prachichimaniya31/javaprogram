import java.util.Scanner;
  class arraysum{
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     int size = sc.nextInt();
     System.out.println(size);

     int[] arr = new int[size];
     int sum = 0;
     for (int i=0; i<size; i++)
    {
      
     arr[i] =sc.nextInt();
    }
          for (int i=0; i<size; i++)
        {
          sum = sum + arr[i];
}
       System.out.println("sum of element=" +sum);
   }
}