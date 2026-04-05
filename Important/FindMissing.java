public class FindMissing {
    public static void main(String[] args){
        int[] nums={0,1,2,3,4};
        int Xor=0;
        int n=nums.length;
        Xor^=n;
        for (int i=0;i<n;i++) {
         Xor^=i;
         Xor^=nums[i];   
        }
        System.out.println(Xor);
    }
}
