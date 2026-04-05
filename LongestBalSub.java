import java.util.HashMap;
import java.util.HashSet;

public class LongestBalSub {
    public static void main(String[] args){
        int[] nums={1,2,3,4,5,2,1};
        HashSet<Integer> set=new HashSet<>();
        HashMap<Integer,Integer> freq=new HashMap<>();
        int even=0,odd=0;
        for(int i=0;i<nums.length;i++){
            if(!set.contains(nums[i])&&nums[i]%2==0){
                 even++;
            }else if(!set.contains(nums[i])&&nums[i]%2==1){
                odd++;
            }
            set.add(nums[i]);
            freq.put(nums[i],freq.getOrDefault(nums[i],0)+1);
        }
        if(even==odd){
            System.out.println(nums.length);
        }else{
            freq.get()
        }
    }
}
