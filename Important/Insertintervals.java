public class Insertintervals {
 public static void main(String[] args) {
     int[][] intevals={{1,3},{6,9}};
     int[] newInterval={2,5};
    int[] current=new int[2];
    int[] prev=new int[2];
     for(int i=0;i<intevals.length;i++){
            if(newInterval[0]>=intevals[i][0]&&newInterval[0]<=intevals[i][1]){
                current[0]=Math.min(intevals[i][0],newInterval[0]);
                current[1]=Math.max(intevals[i][1],newInterval[1]);
            }
            prev=intevals[i];
        }
     }
 }   
}
