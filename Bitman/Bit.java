public class Bit {
    public static void main(String[] args) {
    //! Decimal to Binary */
        int n=13;
        String binary="";
        int reminder;
        int temp=n;
        while(temp>0){
           reminder=temp%2;
           binary=reminder+binary;
            temp=temp/2;
        }
          System.out.println("Decimal to Binary:"+binary);
    //! Binary to Decimal
        int  res=Integer.parseInt(binary,2);
         System.out.println("Single line(B-D) :"+res);
       int decimalnum=0;
       int power=0;
        for(int i=binary.length()-1;i>=0;i--){
            int digit=binary.charAt(i)-'0';
            decimalnum+=digit*Math.pow(2, power);
            power++;
        } 
        System.out.println("Binary to Decimal:"+decimalnum);

    //! Swap 2 number without extra var
    int x=4;
    int y=7;
    System.out.println("Og:"+x+"\n"+"Og:"+y);
    x=x^y;
    y=x^y;
    x=x^y;
        System.out.println("Swapped:"+x+"\n"+"Swapped:"+y);

    //! Check if ith bit is set or not 
        int a=Integer.parseInt("1101",2);
        int i=2;
        if((a&(1<<i))!=0){
            System.out.println("Set ");
        }else{
              System.out.println("Not Set");
        }

    //!Set the ith bit
         int b=Integer.parseInt("1001",2);
        int j=2;
        int c=b|(1<<j);
         System.out.println("Set ith Bit:"+c);

    //! Clear ith bit
     int d=Integer.parseInt("1101",2);
     int e=d&~(1<<j);
       System.out.println("Cleared bit:"+e);

    //! Toggle ith Bit
    int f=Integer.parseInt("1101",2);
    int g=f^(1<<j);
    System.out.println("Toggled:"+Integer.toBinaryString(g));

    //!Remove the last set Bit(N&N-1)
    //! To Check the Power of 2 (N&N-1==0)
    //! Count the Number of set's
    int h=Integer.parseInt("110100101",2);
    int count=0;
    while(h>0){
        count+=h&1;
        h=h>>1;
    }
     int l=Integer.parseInt("110100101",2);
    int cnt=0;
    while(l>0){
         l = l & (l - 1); 
         cnt++;
    }
    System.out.println("1)Number of sets :"+count);
   System.out.println("2)Number of sets :"+cnt); 
//! Minimum number of bit to change
int ans=4^3;
int count1=0;
while(ans>0){
    ans=ans&(ans-1);
    count1++;
}
System.out.println("Minimum number of the bits:"+count1);
}
}

