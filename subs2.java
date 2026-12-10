import java.util.Scanner;
class subs2{
public static void main(String[] args){
 Scanner sc = new Scanner(System.in);
  System.out.println("enter value");
  int n = sc.nextInt();
  int sub = 0;
 while (n>0)
  {
    int digit = n % 10;
    System.out.println(digit);
   sub = sub - digit;
   n = n/ 10;
 }
System.out.println("substraction=" +sub);
 }
}