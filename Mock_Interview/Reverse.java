
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public class Reverse{
    public static void swap(char[] s,int left,int right){
           char temp=s[left];
           s[left]=s[right];
           s[right]=temp;       
    }
public static void main(String[] args) {
 String s="IceCreAm";
 char[] str=s.toCharArray();
 Set<Character> vowels=new HashSet<>(Arrays.asList('a','e','i','o','u'));
 int left=0;
 int right=s.length()-1; 
 while(left<=right){
   char leftChar=Character.toLowerCase(str[left]);
      char rightChar=Character.toLowerCase(str[right]);
      boolean leftVowel=vowels.contains(leftChar);
      boolean rightVowel=vowels.contains(rightChar);
    if(leftVowel&&rightVowel){
        swap(str, left, right);
    }
    else if(!leftVowel){
        left++;
    }else{
        right--;
    }
 }
 System.out.println(str.toString());  
 }
}