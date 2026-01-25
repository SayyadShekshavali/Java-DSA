import java.util.Scanner;

public class Pushzeros{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int[] nums=new int[n];
       for(int i=0;i<n;i++){
           nums[i]=sc.nextInt();
       } 
       int[] result=new int[n];
       int count=0;
       for(int i=0;i<n;i++){
        if(nums[i]!=0)result[count++]=nums[i];
       }
       for(int i=count;i<n;i++){
        result[i]=0;
       }
        for(int i=0;i<n;i++){
        System.out.print(result[i]+" ");
       }
    }
}