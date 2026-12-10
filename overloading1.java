 public class overloading1{
 public static void m1(){
  System.out.println("no parameter");
 }
  public static void m1(int x){
     System.out.println("one parameter");
 }
    public static void m1(int x, int y){
          System.out.println("two parameter");
}
  public static void main(String[] args){
   m1(10,20);
   m1(10);
   m1();
}
}
