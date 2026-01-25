public class Reversek {
    public static void reverse(int left,int right,int[] nums){
        while(left<right){
        int temp=nums[left];
        nums[left]=nums[right];
        nums[right]=temp;
        left++;
        right--;
        }
    }
    public static void main(String[] args){
    int[] nums={1,2,3,4,5};
    int k=6;
    k%=nums.length;
    reverse(0,nums.length-1,nums);
    reverse(0,k-1,nums);
    reverse(k,nums.length-1,nums);
    for(int i=0;i<nums.length;i++){
        System.out.print(nums[i]);
    }
    }
}
