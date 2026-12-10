class person{
 string name;
 string address;
 int age;
 person(string name, string address , int age){
 this.name=name;
 this.address=address;
 this.age=age;
}
}
 void disp(){
 System.out.println(name+", "+address+", "+age);

}
 class teacher extends person{
  double salary;
 teacher(string name, string address,int age, double salary){
 
  this.salary = salary;
}

 void disp2(){
 super.disp();
 System.out.println(salary);
}
}
 public class superkeyword{
 public static void main (String[] args){
  teacher t = new teacher("sandhiya", "Gwalior", 28,2500);
  t.disp2();
 System.out.println(t.salary);
   }
  }
