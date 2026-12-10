public class overloading{
 public static void m1(){
  System.out.println("no parameter");
 }
  public static void m2(int x){
     System.out.println("one parameter");
 }
    public static void m2(int x, int y){
          System.out.println("two parameter");
}
  public static void main(string[] args)[
   m1(10,20);
   m1(10);
   m1();
}
}
