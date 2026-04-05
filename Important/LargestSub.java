public class LargestSub {
    public static void main(String[] args) {
        int[] nums={4, 2, 2, 6, 4};
        int sum=0,k=6,maxLen=0;
        for(int i=0;i<nums.length-1;i++){
                 sum^=nums[i];
                 if(sum==k)maxLen++;
            for(int j=i+1;j<nums.length;j++){
                sum^=nums[j];
                if(sum==k){
                    maxLen++;
                }
            }
            sum=0;
        }
        System.out.print(maxLen);
    }
}
