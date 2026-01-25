import java.util.Scanner;
public class maxStreak {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n==1)System.out.print(n);
       int[] nums=new int[n];
        int count=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]<=0){
                max=Math.max(max,count);
             count=0;
            }else{
               count++;
            }
    }
    System.out.println(max);
    }
}
