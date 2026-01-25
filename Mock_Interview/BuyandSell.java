import java.util.*;
public class BuyandSell {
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
     int buy=nums[0];
     int profit=0;
     for(int i=1;i<nums.length;i++){
          profit=nums[i]-buy;
          if(nums[i]-buy>profit){
            profit=nums[i]-buy;
          } 
          if(nums[i]<buy){
            buy=nums[i];
          }
     }
    System.out.print(profit);
    }
}
