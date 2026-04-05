public class FindSqrt{
    public static void main(String[] args){
        System.out.println("Start");
        int n=28;
        int low=0,high=n;
        while(low<=high){
            
            int mid=low+(high-low)/2;
            System.out.println("low:"+low+" mid:"+mid+" high"+high);
            if(mid*mid==n)System.out.println("Found"+mid);
            if(mid*mid>n){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        System.out.println(low);
    }
} 