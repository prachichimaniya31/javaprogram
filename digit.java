import java.util.Scanner;
class digit{
  public static void main(String[] args){
   Scanner sc = new Scanner(System.in);
   System.out.println("enter digit");
  int n = sc.nextInt();
   
  int count = 0;
  while(n>0)
{ 
  int digit = n % 10;
   System.out.println(digit);
   count++;
   n = n / 10;
  }
 System.out.println("total digit=" + count);
 }
}