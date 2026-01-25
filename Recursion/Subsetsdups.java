
import java.util.ArrayList;
import java.util.List;
public class  Subsetsdups{
    public static void SubsetsDups(int[] nums,int index,List<Integer> current){
       
     System.out.println(current); 
    
         for(int i=index;i<nums.length;i++){
        current.add(nums[i]);
        SubsetsDups(nums, i+1, current);
        current.remove(current.size()-1);
        }
    }
    public static void main(String[] args) {
        int[] nums={1,2,3};
        List<Integer> current=new ArrayList<>();
        SubsetsDups(nums, 0,current);  
    }
}