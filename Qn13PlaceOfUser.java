class Qn13PlaceOfUser{
public static void main(String args[]) throws java.io.IOException{
System.out.println("Enter the age: ");
int age=new java.util.Scanner(System.in).nextInt();
System.out.println("Enter the gender (m/f): ");
int x=System.in.read();
char ch=(char)x;
System.out.println("Enter the marrage status (y/n): ");
int y=System.in.read();
char marrageStatus=(char)y;
if(ch=='f'){
System.out.println("She works in urban areas");
}
else if(ch=='m' && age>=20 && age<=40){
System.out.println("He can work anywhere");
}
else if(ch=='m' && age>40 && age<=60){
System.out.println("He works in arban area");
}
else{
System.out.println("Error");
}

}
}