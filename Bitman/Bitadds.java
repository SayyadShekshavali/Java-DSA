import java.util.Scanner;
public class Bitadds {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String bit1=sc.nextLine();
    String bit2=sc.nextLine();
    int n=Math.max(bit1.length(),bit2.length());
    int carry=0;
    StringBuilder result=new StringBuilder();
    for(int i=n-1;i>=0;i--){
       int a=bit1.charAt(i)-'0';
       int b=bit2.charAt(i)-'0';
    int sum=a+b+carry;
    carry=sum/2;
    result.append(sum%2);
    }
    if(carry>0){
        result.append(carry);
    }
    System.out.println(result.reverse().toString());
    }
}
