import java.util.Scanner;
class add5{
public static void main(String[] args){
 Scanner sc = new Scanner(System.in);
 System.out.println("enter no");
 int n = sc.nextInt();
 System.out.println("ener first position");
 int p1 = sc.nextInt();
 System.out.println("enter second position");
 int p2 = sc.nextInt();
 int temp = n;
 int count = 0;
while (temp >0)
  { 
    count++;
    temp = temp / 10 ;
  }
    int d1 = 0;
    int d2 = 0;
     
    temp = n ;
    int position = count ;
    
    while (temp > 0 )
  {   
     int digit = temp % 10;
     System.out.println(digit);
     
   if (position == p1)
    {
      d1 = digit ;
    }
   if ( position == p2 )
  { 
    d2 = digit ;
  }
temp = temp / 10;
   position--;
  }
 System.out.println("first selected digit:" +d1);
System.out.println("second selected digit:" +d2);
System.out.println("sum:" +(d1+d2));
 }
}
