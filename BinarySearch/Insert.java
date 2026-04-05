public class Insert {
    public static void main(String[] args) {
       int[] nums={1,3,5,6};
       int target=2;
       int low=0,high=nums.length-1;
       while(low<=high){
        int mid=low+(high-low)/2;
         System.out.println("low:"+low+" mid:"+mid+" high:"+high);
         if(nums[mid]==target){System.out.println(mid);}
        if(nums[mid]<target){
            low=mid+1;
        }else{
            high=mid-1;
        }
        
       }
       System.out.println(low);
    }
}
