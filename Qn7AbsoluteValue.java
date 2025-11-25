class Qn7AbsoluteValue{
public static void main(String args[]){
System.out.println("Enter the num: ");
int num=new java.util.Scanner(System.in).nextInt();
int ans=0;
if(num<0){
ans=(-1)*(num);
System.out.println(ans);
}
else{
ans=num;
System.out.println(num);
}
}
}