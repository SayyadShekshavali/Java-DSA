
import java.util.ArrayList;
import java.util.List;

public class SumisK {
     public static  int count=0;
     public static void countSubseq(int[] nums,int i ,int target,int Currsum,List<List<Integer>> result,List<Integer>curr){
        
        if(i==nums.length){
            if(Currsum==target){
                count++;
                result.add(new ArrayList<>(curr)); 
            System.out.println(curr);
        }
         return ;
    }
       
        curr.add(nums[i]);
        countSubseq(nums, i+1,target,Currsum+nums[i],result,curr);
        curr.remove(curr.size()-1);
        countSubseq(nums, i+1, target, Currsum,result,curr);
     } 
    public static void main(String[] args) {
        int[] nums={1,3,2,3};
        int k=5;
    List<List<Integer>> result=new ArrayList<>(); 
        countSubseq(nums,0,k,0,result,new ArrayList<>());
        System.out.println("Count="+count);
    }
    }