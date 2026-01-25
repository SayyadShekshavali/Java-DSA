
import java.util.HashMap;
import java.util.PriorityQueue;
public class Str {
    public static void main(String[] args) {
        String [] banned={"hit","ball"};
        String paragraph = "Bob hit a ball, the hit BALL flew far after it was hit.";
        
       HashMap<String,Integer> freq=new HashMap<>();
        String[] s=paragraph.replaceAll("[.,]", "").toLowerCase().split(" ");
        for(String str:s){
            freq.put(str,freq.getOrDefault(str, 0)+1);
        };
        PriorityQueue<Map.Entry<String,Integer>> pq=new PriorityQueue<>((a,b)->Integer.compare(b.getValue(),a.getValue()));
     pq.addAll(freq.entrySet());
       while(!pq.isEmpty()){
        Map<String,Integer> e=pq.poll();
       for(int i=0;i<banned.length;i++){
        if(e.getKey()==banned[i]){
            System.out.println("str"+e.getKey()+"val"+e.getValue());
        }
       } 
     }

    }
}
