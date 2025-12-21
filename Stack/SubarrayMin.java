import java.util.Stack;
public class SubarrayMin {
    public static void main(String[] args) {
        int[] nums={3,1,2,4};
    Stack<Integer> stack=new Stack<>();
    int[] PM=new int[nums.length];
    int[] NM=new int[nums.length];
    //! Next Smaller Element
    for(int i=nums.length-1;i>=0;i--){
        while(!stack.isEmpty()&&nums[stack.peek()]>=nums[i]){
         stack.pop();
        }
          NM[i] = stack.isEmpty() ? nums.length : stack.peek();
        stack.push(i);
    }
   stack.clear();

   //!Previous Smaller Element
    for(int i=0;i<nums.length;i++){
        while(!stack.isEmpty()&&nums[stack.peek()]>=nums[i]){
         stack.pop();
        }
            PM[i] = stack.isEmpty() ? -1 : stack.peek();
        stack.push(i);
    }
  
//! Three key points to calculate sum of minimums of all subarrays:
//! 1. No element smaller to left: PM[i] = -1 (smallest till start)
//! 2. No element smaller to right: NM[i] = nums.length (smallest till end)
//! 3. Range where nums[i] is min: (i - PM[i]) * (NM[i] - i)
//! Multiply range by nums[i] to get sum of minimums.
int ans=0;
for (int i = 0; i < nums.length; i++) {
    ans+=(NM[i]-i)*(i-PM[i])*nums[i];
}
System.out.println(ans);
    }
}
