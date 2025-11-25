class OldestYoungest{
public static void main(String args[]){
System.out.println("Enter the age1: ");
int age1=new java.util.Scanner(System.in).nextInt();
System.out.println("Enter the age2: ");
int age2=new java.util.Scanner(System.in).nextInt();
System.out.println("Enter the age3: ");
int age3=new java.util.Scanner(System.in).nextInt();
if(age1>age2 && age1>age3){
System.out.println("max age="+ age1);
}
else if(age2>age1 && age2>age3){
System.out.println("max age="+ age2);
}
else{
System.out.println("max age="+ age3);
}

if(age1<age2 && age1<age3){
System.out.println("min age="+ age1);
}
else if(age2<age3 && age2<age1){
System.out.println("min age="+ age2);
}
else{
System.out.println("min age="+ age3);
}
}
}