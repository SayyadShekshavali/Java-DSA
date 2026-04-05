import java.util.ArrayList;
import java.util.List;

public class permutation {
 
    public static List<Integer> result=new ArrayList<>();  
  public static void allpermutaions(int[] nums,index,String str){
        if(str.length()==3){
            Integer curr=Integer.parseInt(str);
            if((curr)%2==0){
                result.add(curr);
            }
        }
        for(int i=0;i<nums.length;i++){
           str=str+nums[i];
           allpermutaions(nums,i+1,str);
        }

    }
    public static void main(String[] args) {
        int[] nums={0,1,2,3};
        
    }
}
