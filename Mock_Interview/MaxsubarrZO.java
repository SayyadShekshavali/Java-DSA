import java.util.ArrayList;
import java.util.Scanner;
public class MaxsubarrZO {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<>();
        while(sc.hasNextInt()){
        list.add(sc.nextInt());
        }
        int maxlen=Integer.MIN_VALUE;
    for(int i=0;i<list.size();i++){
        int zerosCount=0;
        int onesCount=0;
        for(int j=i;j<list.size();j++){
          if(list.get(j)==1){
            onesCount++;
          }else{
            zerosCount++;
          }
          if(zerosCount==onesCount){
            maxlen=Math.max(j-i+1,maxlen);
          }
        }
    }
    System.out.print(maxlen);   
    }
}
