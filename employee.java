class employee{
  String name;
  int eid;
  String add;
  double salary;
  double tax;
  
  employee(String name, int eid, String add , double salary ,double tax){
  this.name = name;
  this.eid = eid;
  this.add = add;
  this.salary = salary;
  this.tax = tax;
  
}
}
  public class employee{
   public static void main (String[] args){
    employee e1 = new employee( "ram" , 101 , "Bhopal" , 60000 , 60000*7/100);
     System.out.println(e1.name+" "+e1.eid+" "+e1.add+"  "+e1.salary+"  "+e1.tax);
    employee e2 = new employee ("shyam", 102 , "gwalior" , 30000 , 30000*5/100);
     System.out.println(e2.name+" "+e2.eid+"  "+e2.add+"  "+e2.salary+"  "+e2.tax);
    employee e3 = new employee( "riya" , 103 , "pakistan" , 40000 , 40000*5/100);
          System.out.println(e3.name+" "+e3.eid+" "+e3.add+"  "+e3.salary+"  "+e3.tax);
}
}

  
  