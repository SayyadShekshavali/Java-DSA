public class Basic {
    
    // public static void factorial(int n,int fact){
    //     if(n>5){
    //      System.out.println("Factorial:"+fact);
    //      return;
    //     }
    //      System.out.println("Factorial:"+fact); 
    //  factorial(n+1,fact*n);
     
    // }
  public static void fibonacci(int n,int a,int b){
        if(n==0){
         return;
        }
        int c=a+b;
         System.out.println(c); 
        fibonacci(n-1, b, c);
        
    }
    public static void main(String[] args) {
        int n=7;
        int a=0;
        int b=1;
        fibonacci(n-2, a, b);
    }
}