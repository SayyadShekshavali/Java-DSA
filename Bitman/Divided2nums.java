 public class Divided2nums{
    public static void main(String[] args){
        int divisor=3,dividend=20;
        long numerator=Math.abs((long)divisor);
        long denom=Math.abs((long)dividend);
        long ans=0;
        while(denom>=numerator){
            long temp=numerator;
            long count=1;
            while(denom>=(temp<<1)){
                temp<<=1;
                count<<=1;
            }
            denom-=temp;
            ans+=count;
        }
        if((dividend>0)^(divisor>0))ans=-ans;
    System.out.println((int)ans);
    }
};