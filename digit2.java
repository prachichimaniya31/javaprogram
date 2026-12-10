import java.util.Scanner;
class firsec{
  public static void main(String[] args){
   Scanner sc = new Scanner(System.in);
   System.out.println("enter digit");
  int n = sc.nextInt();
   int last = n % 10;
   int first = n;
  while (first >= 10)
 {
   first = first / 10;
 }
    int sum = first + second;
   System.out.println(sum);
  }
}