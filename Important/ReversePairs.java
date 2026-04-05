public class ReversePairs {
    public static void merged(int[] nums,int si,int ei,int mid){
        int[] merged=new int[ei-si+1];
        int idx1=si;
        int idx2=mid+1;
        int x=0;
        while(idx1<=mid&&idx2<=ei){
            if(nums[idx1]<nums[idx2]){
                merged[x++]=nums[idx1++];
            }else{
                merged[x++]=nums[idx2++];
            }
        }
        while(idx1<=mid){
         merged[x++]=nums[idx1++];
        }
        while(idx2<=ei){
            merged[x++]=nums[idx2++];
        }
        for(int i=0,j=si;i<merged.length;i++,j++)
          nums[j]=merged[i];
        };
    public static int Countpairs(int[] nums,int si,int ei,int mid){
        int count=0;
        int right=mid+1;
        for(int left=si;left<=mid;left++){
            while(right<=ei&&(long)nums[left]>2L*nums[right]){
                right++;
            }
            count+=(right-(mid+1));
        }
        return count;
    }
    public static int divide(int[] nums,int si,int ei){
        int count=0;
        if(si>=ei){
            return count;
        }
        int mid=si+(ei-si)/2;
        count+=divide(nums,si, mid);
        count+=divide(nums, mid+1,ei);
        count+=Countpairs(nums,si,ei,mid);
        merged(nums, si, ei, mid);
    return count;
    }
    public static void main(String[] args) {
        int[] nums={2,4,3,5,1};
       System.out.print(divide(nums, 0, nums.length-1));
    }
}
