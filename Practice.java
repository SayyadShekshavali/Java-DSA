public class Practice {
    public static void main(String[] args) {
        int n=123;
        int dum=n;
        int a=0,b=0;
        while(dum!=0){
            a=dum%10;
            b=b*10+a;
            dum/=10;
        }
        System.out.println(b);

    }
}
