class Absolute{
public static void main(String args[]){
int num;
System.out.println("Enter the num: ");
num=new java.util.Scanner(System.in).nextInt();
int ans=0;
if(num<0){
ans=(-)(num);
System.out.println(ans);
}
else{
ans=num;
System.out.println(ans);
}
}
}