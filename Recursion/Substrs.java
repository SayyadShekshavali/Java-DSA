public class Substrs{
    static  int count=0;
    public static void genSubset(String s,int idx){
        if(idx==s.length()){
           count++;
        }
        for(int i=0;i<s.length();i++){
        genSubset(s,i+1);
        genSubset(s,i);
        }
    }
    public static void main(String[] args){
        String s="ABCABA";
   genSubset(s, 0);
   System.out.println(count);
    }
}