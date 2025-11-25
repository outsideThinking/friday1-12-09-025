class Qn9MedicalCause{
public static void main(String args[]) throws java.io.IOException{
System.out.println("Enter your medical cause y/no: ");
int x=System.in.read();
char cause=(char)x;
if(cause=='y'){
System.out.println("You can't sit in exam");
}
else if(cause=='n'){
System.out.println("You can sit in exam");
}
else{
System.out.println("Enter the valid input");
}
}
}