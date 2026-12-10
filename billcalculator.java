import java.util.Scanner;
class billcalculator{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);        System.out.println("enter electricity unit");
        int unit = sc.nextInt();
        
        int bill;

        if(unit<=100){
            bill=unit*2;
        }
        else if(unit<=200){
          bill=(100*2) +(unit-100) *3;
               }
        else{
            bill=(100*2)+(100*3)+(unit-200)*5;
        }
    System.out.println("bill= Rs." +bill);
    
    
    }
}
