class Qn12LeapYear{
public static void main(String args[]){
int year;
System.out.println("Enter the year: ");
year=new java.util.Scanner(System.in).nextInt();
if(year%4==0 || year%400==0){
System.out.println("It is leap year");
}
else{
System.out.println("It is not a leap year");
}
}
}