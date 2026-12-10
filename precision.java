class precision{
  public static void main(String[] args){
    double d = 9.99;
    float f = 9.99f;
   
    d = d+0.01;
    f = f + 0.01f;
  System.out.println("double result=" +d);
  System.out.println("float result=" +f);
  
    System.out.println("double equals 10.0:" +(d==10.0));
   System.out.println("float equals 10.0:" +(f==10.0f));
  }
}

    