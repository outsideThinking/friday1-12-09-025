class Qn11LowerCaseAndUpperCase{
public static void main(String args[]) throws java.io.IOException{
System.out.println("Enter the character: ");
int x=System.in.read();
char ch=(char)x;
if(ch>='a' && ch<='z'){
System.out.println("It is lowercase");
}
else if(ch>='A' && ch<='Z'){
System.out.println("It is uppercase");
}
else{
System.out.println("It is invalid syntax");
}
}
}