
import  java.util.*;

public class Mergeintervals {
    public static void main(String[] args) {
        int[][] intervals={{1,3},{2,6},{8,10},{15,18}};
Arrays.sort(intervals,(a,b)->(a[1]==b[1])?Integer.compare(a[0],b[0]):Integer.compare(a[1],b[1]));
List<int[]> list=new ArrayList<>();
int[] Curr1=intervals[0];
int currStart=Curr1[0];
list.add(Curr1);
for(int[] interval:intervals){
    int currEnd=Curr1[1];
    int nextStart=interval[0];
    int nextEnd=interval[1];
    if(nextStart>=currEnd){
      Curr1[1]=Math.max(nextEnd,currEnd);
    }else{
          Curr1=interval;
        list.add(interval);
    }

  
    list.toArray(new int[list.size()][]);
}
    }
}
