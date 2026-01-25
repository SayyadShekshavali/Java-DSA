public class Practices {
    public static void main(String[] args) {
       char[] s = "abcd".toCharArray();
       char[] goal = "cbad".toCharArray();
       int count = 0;
       for(int i = 0; i < s.length - 1; i++){
           if(count <= 2 && s[i] != goal[i]){
               
               s[i] = goal[i];
              
               count++;
           }
       }
       if(s.toString()==goal.toString())System.out.println("true");
       else System.out.println("false");
    }
}
