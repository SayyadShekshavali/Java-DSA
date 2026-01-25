public class Pract {
   public static void main(String[] args) {
    int[] nums={1,1};
    int i=0;
       
        long ans=Integer.MIN_VALUE;
        while(i<=nums.length-1){
        int prefixSum=0;
        int sufixSum=Integer.MAX_VALUE;
            for(int j=0;j<i;j++){
                prefixSum+=nums[j];
            }
            System.out.println("pS:"+prefixSum+"at i:"+i);
             for(int j=i+1;j<nums.length;j++){
                sufixSum=Math.min(nums[j],sufixSum);
            }
            System.out.println("Ss:"+sufixSum+"at i:"+i);
            ans=Math.max(prefixSum-sufixSum,ans);
            System.out.println(ans);
            i++;
        }
        System.out.println(ans);
   } 
}
