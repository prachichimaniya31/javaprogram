class father{
 void property(){
  System.out.println("cash+gold+land");
 }
  void marry(){
   System.out.println("Anushka");
}
}
 class son extends father{
   final void marry(){
   System.out.println("Katrina");
 }
}
 public class overridingexample{
  public static void main(String[] args){
   son s = new son();
   s.property();
   s.marry();
 }
}