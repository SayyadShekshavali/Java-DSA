
import java.util.Arrays;


public class AggressiveCows{
    private static  boolean canPlace(int[] nums,int mid,int cows){
        int last=nums[0];
        int count=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]-last>=mid){
                last=nums[i];
                count++;
                if(cows==count)return true;
            }
        }
    return cows<=count;
    };
    public static void main(String[] args) {
        int[] nums={0,3,4,7,10,9};
        int ans=-1;
        int cows=4;
        Arrays.sort(nums);
        int low=1;
        int high=nums[nums.length-1]-nums[0];
       
        while(low<=high){
            int mid=low+(high-low)/2;
            System.out.println(low+"low "+mid+"mid "+high+"high");
            if(canPlace(nums,mid,cows)){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        System.out.println(high);
    }
}