public class example1{
  public static void main (String[] args){
   String S1= "java";
   String S2 = "java";
   String S3 = new String("java");
   String S4 = new String("java");
   System.out.println(S1==S2);
   System.out.println(S3==S4);

      System.out.println(System.identityHashCode(S1));
      System.out.println(System.identityHashCode(S2));
      System.out.println(System.identityHashCode(S3));
      System.out.println(System.identityHashCode(S4));
  }
}

      