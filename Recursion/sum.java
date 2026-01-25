import java.util.Scanner;
public class sum {
    public static int ans=0;
    public static int recursion(int n){
        if(n<10){
        return n;
        }
        int sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        return recursion(sum);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int result = recursion(n);
        System.out.println(result);
        sc.close();
    }
}
