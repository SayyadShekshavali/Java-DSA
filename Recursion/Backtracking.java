import java.util.ArrayList;
import java.util.List;

public class Backtracking {
    public static void PrintSubsets(List<Integer> subsets) {
        System.out.println(subsets);
    }
    public static int k=2;
public static void generateSubsets(int[] arr,int index,List<Integer> current){
    if(current.size()>=k){
        PrintSubsets(current);
        return;
    }
    //      //! Include the current element
    // current.add(arr[i]);
    // generateSubsets(arr, i+1, current);

    //         //! Exclude the current element
    // current.remove(current.size() - 1);
    // generateSubsets(arr, i+1, current);
  
    for(int i=index;i<arr.length;i++){
    // if ( i>index&& arr[i] == arr[i - 1]) continue;

        current.add(arr[i]);
         generateSubsets(arr, i+1, current);
         current.remove(current.size()-1);    
        }
    }
    
    public static void main(String[] args) {
        
        int[] arr={1,2,3};
    
        generateSubsets(arr,0,new ArrayList<>());
    }
}
