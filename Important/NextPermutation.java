public class NextPermutation {
    public static void main(String[] args) {
        int[] num={2,0,0,0,7,6,3,0};
        int i=num.length-2;
        while(num[i]>=num[i+1]){
            i--;
        }
        int j=num.length-1;
        while(num[j]<=num[i]){
            j--;
        }
        swap(i, j, num);
        reverse(i+1,num.length-1, num);
        for(int n:num){
            System.out.print(n+" ");
        }
    }
    private static void swap(int i,int j,int[] num){
       int temp=num[i];
       num[i]=num[j];
       num[j]=temp;
    }
    private static void reverse(int start,int end,int[] num){
        while(start<end){
            swap(start++, end--, num);
        }
    }
}
