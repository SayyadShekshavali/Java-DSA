public class Search {
    public static void main(String[] args) {
         int[] nums={-1,-1,3,3,5,9,12};
         int k=3;
        int low=0,high=nums.length-1;
        int mid=0;
        while(low<high){
             mid=low+(high-low)/2;
             System.out.println("low:"+low+" mid:"+mid+" high:"+high);
            if(nums[mid]<=k){
                low=mid;
            }else if(nums[mid]>k){
                high=mid-1;
            }
        }    
        System.out.println(low);
    }
}
