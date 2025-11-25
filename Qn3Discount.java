class Qn3Discount{
public static void main(String [] args){
System.out.println("Enter the Units: ");
int units=new java.util.Scanner(System.in).nextInt();
int quantity=units*100;
int totalcost=0;
if(quantity>1000){
totalcost=quantity;
totalcost=totalcost-(totalcost*10)/100;
System.out.println("After discount 10% total cost: "+totalcost);
}
else{
totalcost=quantity;
System.out.println("Total cost: "+totalcost);
}
}
}