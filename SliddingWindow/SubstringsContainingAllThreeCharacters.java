import java.util.Arrays;

public class SubstringsContainingAllThreeCharacters {

    public static void main(String[] args) {
        String s="aaabbc";
       
        int right=0;
        int count=0;
        int[] abc=new int[3];
          Arrays.fill(abc, -1);
        char[] chars=s.toCharArray();
        while(right<s.length()){
            abc[chars[right]-'a']=right;
             int minIdx = Integer.MAX_VALUE;
            for(int i=0;i<3;i++){
                minIdx=Math.min(minIdx,abc[i]);
            }
            count+=minIdx+1;
            right++;
        }
        System.out.println(count);
    }
}