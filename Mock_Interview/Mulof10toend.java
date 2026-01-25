import java.util.ArrayList;
import java.util.Scanner;
public class Mulof10toend {
    public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
     ArrayList<Integer> list=new ArrayList<>();

     while(sc.hasNextInt()){
        list.add(sc.nextInt());
     }

     int[] nums=new int[list.size()];
     for(int i=0;i<list.size();i++){
         nums[i]=list.get(i);
     }
     
     int[] result=new int[nums.length];
     int i;
     for( i=nums.length-1;i>0;i--){
        if(nums[i]%10==0){
        result[i]=nums[i];
        }
     }
      for(int j=0;j<i;j++){
         result[j]=nums[j];
     }
     for(int j=0;j<result.length;j++){
         System.out.print(result[i]+" ");
     }
    }
}
