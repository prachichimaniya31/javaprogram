import java.util.Scanner;
 class evenodd{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number:");
    int n = sc.nextInt();
    
    if (n%2==0)
         System.out.println("Using% : even ");
    else
            System.out.println("Using %: odd");


    if ((n&1)== 0)
                System.out.println("Using% : even ");
      else
                   System.out.println("Using% : odd ");
    }
}
