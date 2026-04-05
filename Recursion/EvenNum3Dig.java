import java.util.ArrayList;
import java.util.*;
public class EvenNum3Dig {
    public static List<List<Integer>> resuList;
    public static void recursion(int[] nums,int idx,List<Integer> curr){
        if(curr.size()==3||idx==nums.length){
            
            return ;
        }
    }
    public static int isEven(List<Integer> curr,int i){
        int result=0;
        if(curr.size()-1%2!=0)return 0;
        while(i!=0){
            result*=10+curr.get(i);
        }
        return String rev=
    }
    public static void main(String[] args) {
        int[] nums={2,1,3,0};
       resuList=new ArrayList<>();
    }
}
