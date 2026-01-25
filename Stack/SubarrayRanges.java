import java.util.Stack;
public class SubarrayRanges {
    public static void main(String[] args) {
        int[] nums={3,1,2,4};
        long Minsum=0;
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<=nums.length;i++){
            while(!stack.isEmpty()&&(i==nums.length||nums[stack.peek()]>=nums[i])){
                int mid=stack.pop();
                int left=stack.isEmpty()?-1:stack.peek();
                int right=i;
                
                Minsum+=(long)nums[mid]*(mid-left)*(right-mid);
            }
             if (i < nums.length) {
                stack.push(i); 
            }
        }
        stack.clear();
        long maxSum=0;
         for(int i=0;i<=nums.length;i++){
            while(!stack.isEmpty()&&(i==nums.length||nums[stack.peek()]<=nums[i])){
                int mid=stack.pop();
                int left=stack.isEmpty()?-1:stack.peek();
                int right=i;
                
                maxSum+=(long)nums[mid]*(mid-left)*(right-mid);
            }
             if (i < nums.length) {
                stack.push(i); 
            }
        }
        System.out.println("Ranges of min and max:"+(maxSum-Minsum));

    }
}
