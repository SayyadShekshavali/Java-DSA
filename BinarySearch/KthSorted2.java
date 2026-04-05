public class KthSorted2 {
    public static void main(String[] args) {
      int[] a = {2, 3, 6, 7};
      int[] b = {1, 4, 8, 10,11};
      int k = 5;
       int low=0,high=a.length;
       while(low<=high){
          int mid=low+(high-low)/2;
          int remains=k-mid;
           if (remains < 0 || remains > b.length) {
                if (remains < 0) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
                continue;
            }
          int leftA=(mid>0)?a[mid-1]:Integer.MIN_VALUE;
          int leftB=(remains>0)?b[remains-1]:Integer.MIN_VALUE;
          int rightA=(mid<a.length)?a[mid]:Integer.MAX_VALUE;
          int rightB=(remains<b.length)?b[remains]:Integer.MAX_VALUE;
          if(leftA<=rightB&&leftB<=rightA){
            System.out.println(Math.max(leftA,leftB));
            break;
          }else if(leftA>rightB){
            high=mid-1;
          }else{
            low=mid+1;
          }
        }
    }
}
