public class Fstandscndocc {
    public static void main(String[] args) {
        int[] nums={1,7,7,8,8,9,10,10};
        int x=6;
        int left1=0,right1=nums.length-1;
        int ans=-1;
        while(left1<=right1){
            int mid=left1+(right1-left1)/2;
            if(nums[mid]>=x){
               if(nums[mid]==x) ans=mid;
                right1=mid-1;
            }else if(nums[mid]<x){
                left1=mid+1;
            }      
        }
        System.out.println(ans+"1st");
         int left2=0,right2=nums.length-1;
         int ans1=-1;
        while(left2<=right2){
            int mid=left2+(right2-left2)/2;
            System.out.println(left2+"left "+mid+"mid "+right2+"right ");
            if(nums[mid]>x){
                right2=mid-1;
            }else if(nums[mid]<=x){  
                 if(nums[mid]==x) ans1=mid;
          
                left2=mid+1;
            }      
        }
        System.out.println(ans1);

    }
}
