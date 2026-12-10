class animal{
  void eat(){
  System.out.println("Animal is eating");
}
}
 class dog extends animal{
 void bark(){
 System.out.println("dog is barking");
}
}
  class puppy extends dog{
 void weep(){
 System.out.println("puppy is weeping");
}
}
 public  class multipleinheritance{
 public static void main (String[] args){
  puppy p = new puppy();
 p.eat();
p.bark();
p.weep();
}
}
   
