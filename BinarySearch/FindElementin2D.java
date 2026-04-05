public class FindElementin2D{
    public static void main(String[] args){
        int[][] mat={{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        int target=0;
        int n=mat[0].length;
        int m=mat.length;
        int low=0,high=n*m;
        while(low<=high){
        int mid=low+(high-low)/2;
        System.out.println(low+"low "+mid+"mid "+high+"high");
        if(mat[mid/n][mid%n]==target){
            System.out.println("True");
            break;
        }else if(target<mat[mid/n][mid%n]){
            high=mid-1;
        }else{
            low=mid+1;
        }
        }
        System.out.println("false");
    }
} 