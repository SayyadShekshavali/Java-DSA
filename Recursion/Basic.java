public class Basic {

//! Why multiple returns happen
// Each function call has its own return
// They were paused, waiting for the result
// Once they get it, they return their own value
// return 2 * (value from fact(1))
// return 2 * 1 = 2

//* single param check palindrome
public static void rever(char[] s,int i){
        if(i>=s.length/2){
            return ;
            // return true;
        }
        // if(s[i]!=s[s.length-1-i])return false;
        char temp=s[i];
       s[i]= s[s.length-1-i];
         s[s.length-1-i]=temp;
        rever(s,i+1);
    }
//*Reverse(int)
public static int  Reverse(int n,int rev){
    if(n==0)return rev;
        return Reverse(n/10,rev*10+n%10);
}
//* Reverse arr
 public static void rever(char[] s,int left,int right){
        if(left>=right){
            return ;
        }
        char temp=s[left];
        s[left]=s[right];
        s[right]=temp;
        rever(s,left+1,right-1);
    }
//*Sum  
    public static int Sum(int n){
    if(n<=1)return 1;
       return n+Sum(n-1);
    }

//*Factorial  
    public static int   factorial(int n){
       if(n<=1)return 1; 
       return n*factorial(n-1);   
    }

//* Recursion
    public static void recurs(int n,int i){   
       //(linear) System.out.println(i);  
        if(i==n)return ;        
             recurs(n, i+1);
            //(reverse)  System.out.println(i); 
    }

    //* GCD of 2 numbers 
    
    public static void main(String[] args) {
      int n=121;
    //  System.out.println(factorial(n));
    int rev=Reverse(n,0);
    if(n==rev)System.out.println("true");
    else System.out.println("False");
    // System.out.println(Sum(n));
    //  String s="ABHIR";
    //     char[] arr=s.toCharArray();
    //     rever(arr,0,arr.length-1);
    //     for(int i=0;i<arr.length;i++){
    //     System.out.println(arr[i]);
    // }
    }
}
