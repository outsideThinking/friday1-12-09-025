class Qn8StudentOfAttendence{
public static void main(String args[]){
System.out.println("Enter the no of held class: ");
int heldClass=new java.util.Scanner(System.in).nextInt();
System.out.println("Enter the no of attend class: ");
int attend=new java.util.Scanner(System.in).nextInt();
int totalClass=heldClass+attend;
int percentage=(totalClass*75)/100;
if(attend>percentage){
System.out.println("They can sit in exam");
}
else{
System.out.println("They can't sit in the exam");
}
}
}