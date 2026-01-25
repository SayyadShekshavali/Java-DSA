public class RangeofSum {
    public static void main(String[] args){
        int[] num={1,2,3,4,5};
        int[] prefix=new int[num.length];
        prefix[0]=num[0];
        for(int i=1;i<num.length;i++){
            prefix[i]=prefix[i-1]+num[i];
        }
    System.out.print(prefix[4]-prefix[2-1]);
    }
}
