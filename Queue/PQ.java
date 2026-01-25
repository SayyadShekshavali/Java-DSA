import java.util.PriorityQueue;
public class PQ {
    public static void main(String[] args) {
        //! Reverse order 
        //  PriorityQueue<Integer> pq=new PriorityQueue(Collections.reverseOrder());
        //!Sort in based on values  
        // new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->a-b);
        pq.add(1);
        pq.add(2);
        pq.add(3);
        pq.add(4);
       while(!pq.isEmpty()){
        System.out.println(pq.poll());
       }
    }
}
