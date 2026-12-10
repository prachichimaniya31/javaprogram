import java.util.Scanner;
class percent{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int total;
double percentage;
int n1 , n2, n3,n4,n5;
System.out.println("Enter five marks");
 n1=sc.nextInt();
 n2=sc.nextInt();
 n3=sc.nextInt();
 n4=sc.nextInt();
 n5=sc.nextInt();
total = n1+n2+n3+n4+n5;
percentage=total/5.0;
System.out.println("total=" +total);
System.out.println("percentage=" +percentage);

if(percentage>=90){
  System.out.println("grade A");
 }
 else if(percentage>=60){
  System.out.println("grade B");
}
  else{
       System.out.println("fail");
}
}
}









