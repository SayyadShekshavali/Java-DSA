public class Maxprod {
    public static void main(String[] args) {
        int[] nums={2,3,-2,4};
          int n=nums.length;
      int maxProduct=0;
      for(int i=0;i<n;i++){
          int currProd=1;
          int j=i;
       while(j<nums.length&&nums[j]>0){
          currProd*=nums[j];
          j++;
        }
        maxProduct=Math.max(currProd,maxProduct);
      }
      System.out.println(maxProduct);   
    }
}
