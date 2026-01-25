
import java.util.Arrays;
public class strPermutation {

    public static void generatePermutation(String str,String result){
        if(str.length()==0){
            System.out.println("["+result+"]");
            return;
        }
        for (int i = 0; i <str.length(); i++) {
             if (i > 0 && str.charAt(i) == str.charAt(i - 1)) continue;
         char currChar=str.charAt(i);
         String combo=str.substring(0, i)+str.substring(i+1);
         generatePermutation(combo, result+currChar);
        }
    }
    public static void main(String[] args) {
        String str="abcc";
        String result="";
        char[] arr=str.toCharArray();
        Arrays.sort(arr);
        generatePermutation(new String(arr),result);
    }
}
