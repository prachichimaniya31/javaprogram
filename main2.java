import java.util.Scanner;
   class main2{
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
       System.out.println("Enter age:");
       int age = sc.nextInt();
      
         System.out.println("Do you have a driving license ? (true/false)");
         boolean haslicense = sc.nextBoolean();
     
        boolean canvote = age>=18;
        Boolean candrive = age>=16;
        Boolean seniorcitizen = age>=60;
 
    System.out.println("can vote:" +canvote);
    System.out.println("can drive:" +candrive);
    System.out.println("seniorcitizen:" +seniorcitizen);
  }
}
