public class Gcd {
 public static void main(String[] args) {
    System.out.print(gcd(9,12));
 }   
 public static int gcd(int a,int b){
    if(b==0)return a;
   return  gcd(b, a%b);
 }
}
