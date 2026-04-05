public class Basics{
    public static void main(String[] args) {
        
        //!Check i-th bit set or not
        int n=2;
        int i=1;
        System.out.println(1<<i);
        if((n&(1<<i))!=0){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
        //!Check n is even or not
        int n1=5;
         if((n1&1)!=0){
            System.out.println("Odd");
        }else{
            System.out.println("Even");
        }

        //! Count bits 
        int n2=31;
        int k=0;
        int bitsCount=0;
        while(k!=n2){
            if((n2&(1<<k))!=0){
             bitsCount++;
            }
            k++;
        }
        System.out.println(bitsCount+" "+Integer.bitCount(n2));


        //! Set rightmost bit 
        int n3=5;
        if((n3&(n3+1))==0){
            System.out.println("Already set");
        }else{
         n3|=(n3+1);  
         System.out.println(n3);
        }
        //! Swap two numbers
        int a=2;
        int b=9;
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println(a+" "+b);
      }
    }