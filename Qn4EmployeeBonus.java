class Qn4EmployeeBonus{
public static void main(String [] args){
System.out.println("Enter your salary: ");
int salary=new java.util.Scanner(System.in).nextInt();
System.out.println("Enter year: ");
int year=new java.util.Scanner(System.in).nextInt();
int bonus=0;
if(year>5){
bonus=salary+(salary*5)/100;
System.out.println("Your salary after getting 5% bonus: "+bonus);
}
else{
System.out.println("Your salary: "+salary);
}
}
}