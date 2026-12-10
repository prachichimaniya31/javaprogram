import java.util.Scanner;
class array6{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
  System.out.println("enter size");
    int size = sc.nextInt();
    int arr[] = new int[size];
    for(int i = 0; i < size ; i++)
   {
     System.out.println("enter number: ");
    arr[i]  = sc.nextInt();
  }
     for(int i = 0; i < size ; i++) 
     {
        System.out.println(arr[i]);
  }
}
}
    

