class rectangle{
int length = 40;
int breadth = 30;
int area = length*breadth; 
}
 public class testrectangle{
  public static void main (String[] args){
  rectangle r1 = new rectangle();
  rectangle r2 = new rectangle();
  System.out.println(r1.area);
  System.out.println(r2.area);
  
}
}