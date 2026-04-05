public class FindPeakII{
    private static int FindMax(int[][] mat,int col){
        int maxcol=0;
        for(int i=0;i<mat.length;i++){
            maxcol=Math.max(mat[col][i],maxcol);
        }
        return maxcol;
    }
public static void main(String[] args) {
    int[][] mat={{1,4},{2,3}};
    int low=0;
    int high=mat.length;
    while(low<=high){
        int mid=low+(high-low)/2;
        int max=FindMax(mat,mid);
        if(max)

    }
}
}