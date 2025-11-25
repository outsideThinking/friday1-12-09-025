class Qn6YoungestAndOldest{
public static void main(String [] args){
System.out.println("Enter the age1: ");
int age1=new java.util.Scanner(System.in).nextInt();
System.out.println("Enter the age2: ");
int age2=new java.util.Scanner(System.in).nextInt();
System.out.println("Enter the age3: ");
int age3=new java.util.Scanner(System.in).nextInt();
if(age1>age2 && age1>age3){
System.out.println("age1 is oldest");
}
else if(age2>age1 && age2>age3){
System.out.println("age2 is oldest");
}
else{
System.out.println("age3 is oldest");
}
if(age1<age2 && age1<age3){
System.out.println("age1 is youngest");
}
else if(age2<age1 && age2<age3){
System.out.println("age2 is youngest");
}
else{
System.out.println("age3 is youngest");
}
}
}