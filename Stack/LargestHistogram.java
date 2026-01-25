import java.util.Stack;
public  class LargestHistogram{
 public static void main(String[] args){
    int Area=0;
   int[] height={2,1,5,6,2,3};
    int[] PLE=new int[height.length];
    int[] NLE=new int[height.length];
    Stack<Integer> stack=new Stack<>();
    for (int i = 0; i < height.length; i++) {
         while(!stack.isEmpty()&&height[stack.peek()]>=height[i])stack.pop();
         PLE[i]=stack.isEmpty()?-1:stack.peek();
         stack.push(i);   
    }
    stack.clear();
    for (int i = height.length-1; i >=0; i--) {
         while(!stack.isEmpty()&&height[stack.peek()]>=height[i])stack.pop();
         NLE[i]=stack.isEmpty()?height.length:stack.peek();
         stack.push(i);   
    }
    for(int i =0;i<height.length;i++){
        int Width=NLE[i]-PLE[i]-1;
        Area=Math.max(height[i]*Width,Area);
    }
System.out.println(Area);
}   
}