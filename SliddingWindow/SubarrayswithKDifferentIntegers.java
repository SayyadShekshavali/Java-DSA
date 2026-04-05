
import java.util.HashMap;


class SubarrayswithKDifferentIntegers {
public static void main(String[] args){
    int[] arr={1,2,1,2,3};
    int k=2;
    int count=0;
    for(int i=0;i<arr.length-1;i++){
    HashMap<Integer,Integer> freq=new HashMap<>();
        int j=i;
        while(j<arr.length){
            freq.put(arr[j],freq.getOrDefault(arr[j],0)+1);
        if(freq.size()>k){
            break;
           }else if(freq.size()==k){
            count++;
           }
            j++;
        }
       
        
    }
    System.out.println(count);
}     
}