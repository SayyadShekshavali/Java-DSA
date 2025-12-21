import java.util.Stack;
public class NextGreater {
    public static void main(String[] args) {
    //    Stack<Integer> stack=new Stack<>();
    //     Map<Integer,Integer> NG=new HashMap<>();
    //     int[] nums1={2,4};
    //     int[] nums2={1,2,0,4};
    //     int[] ans=new int[nums1.length];
    //     for(int i=nums2.length-1;i>=0;i--){
    //         while(!stack.isEmpty()&&stack.peek()<=nums2[i]){
    //             stack.pop();
    //         }
    //         NG.put(nums2[i],!stack.isEmpty()?stack.peek():-1);
    //         stack.push(nums2[i]);
            
    //     }

    //    for (int i = 0; i < nums1.length; i++) {
    //        ans[i]=NG.getOrDefault(nums1[i], -1);
    //    }
    //    for(int num:ans){
    //     System.out.print(" "+num);
    //    }
    Stack<Integer> stack =new Stack<>();
  
    int[] nums={1,2,3,4,3};
    int n=nums.length;
    int[] ans=new int[n];
    for(int i=2*n-1;i>=0;i--){
        while(!stack.isEmpty()&&stack.peek()<=nums[i/n]){
            stack.pop();
        }
        
        if(i<n){
         ans[i]=!stack.isEmpty()?stack.peek():-1;
         System.out.print(ans[i]+" ");
        }
         stack.push(nums[i%n]);  
    }
   
}
}
