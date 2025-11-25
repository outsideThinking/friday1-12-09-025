class Qn1ChechSquare{
public static void main(String [] args){
int length;
int width;
System.out.println("Enter the length: ");
length=new java.util.Scanner(System.in).nextInt();
System.out.println("Enter the width: ");
width=new java.util.Scanner(System.in).nextInt();
int rectangle=length*width;
if(length==width){
System.out.println("It is square");
}
else{
System.out.println("It is rectangle"+rectangle);
}
}
}