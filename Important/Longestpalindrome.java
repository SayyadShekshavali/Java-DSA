public class Longestpalindrome {
    public static  int expand(String s,int left,int right){
        while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
            right++;
            left--;
        }
        return right-left-1;
    }
    public static void main(String[] args) {
        String str="abcdcb";
        int len=0;
        int start=0,end=0;
        for(int i=0;i<str.length();i++){
          int even=expand(str,i, i+1);
            int odd=expand(str, i, i);
            len=Math.max(even,odd);
            if(len>end-start+1){
             start=i-(len-1)/2;
             end=i+(len)/2;
            }
        }
        System.out.println(str.substring(start,end+1));
    }
}
