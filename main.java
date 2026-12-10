class main{
  public static void main(String[] args){
    boolean a = true;
    Boolean b = false;

    System.out.println("a && b=" +(a&&b));
    System.out.println("a || b=" +(a||b));
    System.out.println("!a=" +(!a));
    System.out.println("!b=" +(!b));
    System.out.println(false && check());
    System.out.println(true && check());
   }
   static boolean check(){
         System.out.println("check() executed");
         return true;
     }
}
 