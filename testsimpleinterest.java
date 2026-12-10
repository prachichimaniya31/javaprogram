class simpleinterest{
int principleamount = 55;
int rate = 30;
double time = 4;
double SI = principleamount*rate*time/100; 
}
 public class testsimpleinterest{
  public static void main (String[] args){
  simpleinterest s1 = new simpleinterest();
    System.out.println(s1.SI);
  
  
}
}