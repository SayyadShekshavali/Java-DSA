import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Findingmissing{
    public static void main(String[] args) {
        int[] nums={4,3,2,7,8,2,3,1}; 
        Arrays.sort(nums);
       List<Integer> ans=new ArrayList<>();

        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1])continue;
          for(int missing=nums[i]+1;missing<nums[i+1];missing++){
              ans.add(missing);
          }
        }
     while (!ans.isEmpty()) {
    System.out.println(ans.remove(0));
}

    }
}