import java.util.HashMap;
import java.util.Scanner;
public class LongCStr {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
         String str=sc.nextLine();
         int k=sc.nextInt();
         int left=0; 
         int maxLen=0;
         HashMap<Character,Integer> freq=new HashMap<>();

         for(int right=0;right<str.length();right++){
            char Curr=str.charAt(right);
            freq.put(Curr,freq.getOrDefault(Curr,0)+1);
            while(freq.size()>k){
                char Curr1=str.charAt(left);
               freq.put(Curr1,freq.get(Curr1)-1);
               if(freq.get(Curr1)==0){
                freq.remove(Curr1);
                left++;
               }
            }
            if(freq.size()==k){
                maxLen=Math.max(right-left+1,maxLen);
            }        
    }
    System.out.print(maxLen);
}
}
