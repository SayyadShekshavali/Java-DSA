import java.util.*;
import java.util.Stack;
public class Graphs{
     static class Edge{
        int src;
        int dst;
        int weight;
public Edge(int s,int d,int w){
            this.src=s;
            this.dst=d;
            this.weight=w;
        }
    }

    public static void  CreateGraph(ArrayList<Edge> graphs[]){
        for(int i=0;i<graphs.length;i++){
          graphs[i]=new ArrayList<Edge>(); 
        }
          graphs[0].add(new Edge(0,2,3));
           graphs[1].add(new Edge(1,2,9));
            graphs[1].add(new Edge(1,3,1));
             graphs[2].add(new Edge(2,3,2));
              graphs[2].add(new Edge(2,1,5));
               graphs[3].add(new Edge(3,2,6));
                graphs[3].add(new Edge(3,1,8));

    }

    public static void Bfs(ArrayList<Edge> graphs[],int V){
        Queue<Integer> queue=new LinkedList<>();
        boolean[] Visited=new boolean[V];
        queue.add(0);
        while(!queue.isEmpty()){
          int curridx=queue.remove();

          if(Visited[curridx]==false){
            System.out.println(curridx);
           Visited[curridx]=true;
          }
          for(int i=0;i<graphs[curridx].size();i++){
              Edge e=graphs[curridx].get(i);
              if(!Visited[e.dst]){
              queue.add(e.dst);
          }
        }

        }
    }
    public static void DFS(ArrayList<Edge> graphs[],int Curr ,boolean[] Vis){
      System.out.println(Curr+" ");
      Vis[Curr]=true;
      for(int i=0;i<graphs[Curr].size();i++){
        Edge e=graphs[Curr].get(i);
        if(Vis[e.dst]==false){
         DFS(graphs,e.dst, Vis);
        }
      }

    }
    public static void PrintallPaths(ArrayList<Edge> graphs[],int Curr,int target ,boolean[] Vis,String paths){
   if(Curr==target){
  System.out.println(paths);
  return ;
   }
   for(int i=0;i<graphs[Curr].size();i++){
    Edge e=graphs[Curr].get(i);
    if(!Vis[e.dst]){
      Vis[Curr]=true;
      PrintallPaths(graphs, e.dst, target, Vis, paths+e.dst);
       Vis[Curr]=false;
    }
   }

  
    }
   public static  boolean CycleDetection(ArrayList<Edge> graphs[],int Curr,boolean[] Vis,boolean[] recstack){
    Vis[Curr]=true;
    recstack[Curr]=true;
    for(int i=0;i<graphs[Curr].size();i++){
      Edge e=graphs[Curr].get(i);
      if(recstack[e.dst]){
        return true;
      }
       else if (!Vis[e.dst]){
        if(CycleDetection(graphs, e.dst, Vis, recstack)){
          return true;
        };
      }
      
    }
    recstack[Curr]=false;
return false;
  };

  public static void topSort(ArrayList<Edge> graphs[],int Curr,boolean vis[],Stack<Integer> stack){
    vis[Curr]=true;
    for(int i=0;i<graphs[Curr].size();i++){
      Edge e=graphs[Curr].get(i);
      if(!vis[e.dst]){
        topSort(graphs,e.dst, vis, stack);
      }
      stack.push(Curr);
    }
  }
    public static void topSortPrnt(ArrayList<Edge> graphs[],int V){
      boolean vis[]=new boolean[V];
      Stack<Integer> stack=new Stack<>();
      for(int i=0;i<V;i++){
        if(!vis[i]){
          topSort(graphs, i, vis, stack);
        }
      }
      while(!stack.isEmpty()){
        System.out.println(stack.pop()+" ");
      }
    }
  
    public static boolean CycleDetectionUndirected(ArrayList<Edge> graphs[],int Curr,boolean Vis[],int parent){

      Vis[Curr]=true;
      for(int i=0;i<graphs[Curr].size();i++){
        Edge e=graphs[Curr].get(i);
        if(Vis[e.dst]==true&&e.dst!=parent){
          return true;
        }
        else if(!Vis[e.dst]){
        if(CycleDetectionUndirected(graphs,e.dst,Vis,Curr)){
          return true;
        }
        }
      }
      return false;
    }

    public static class Pair implements Comparable<Pair>{
        int node;
        int dist;
        public Pair(int n,int d){
        this.node=n;
        this.dist=d;
        }

        @Override
        public int compareTo(Pair p2){
          return this.dist-p2.dist;
        }
    }
    //O(E+ElogV)
    public static void dijkstra(ArrayList<Edge> graphs[],int src,int V){
      PriorityQueue<Pair> pair=new PriorityQueue<>();
      int[] dist=new int[V];
        for(int i=0;i<V;i++){
      if(i!=src){
          dist[i]=Integer.MAX_VALUE;
        }

      }
         dist[src] = 0;
      boolean Vis[]=new boolean[V];
      pair.add(new Pair(0, 0));
      while(!pair.isEmpty()){
        Pair Curr=pair.remove();
        if(!Vis[Curr.node]){
          Vis[Curr.node]=true;
          for(int i=0;i<graphs[Curr.node].size();i++){
            Edge e=graphs[Curr.node].get(i);
            int u=e.src;
            int v=e.dst;
            //*Relaxation */
            if(dist[u]+e.weight<dist[v]){
              dist[v]=dist[u]+e.dst;
            }
             pair.add(new Pair(v, dist[v]));
          }
        }
      }
      for (int i = 0; i < V; i++) {
     System.out.println(dist[i]+" ");          
      }
      System.out.println();
    }
    public static void BellmanFord(ArrayList<Edge> graphs[],int src, int V){
      int dist[]=new int[V];
      for(int i=0;i<V;i++){
        if(i!=src){
        dist[i]=Integer.MAX_VALUE;
      }
    }
    for(int k=0;k<V-1;k++){
      for(int i=0;i<V;i++){
        for(int j=0;j<graphs[i].size();j++){
          Edge e=graphs[i].get(j);
          int u=e.src;
          int v=e.dst;
          if(dist[u]!=Integer.MAX_VALUE&&dist[u]+e.weight<dist[v]){
            dist[v]=dist[u]+e.weight;
          }
        }
      }
    }
    for(int i=0;i<V;i++){
      System.out.print(dist[i]+" ");
    }
    }
    public static void main(String[] args){
        int V=4;
        ArrayList<Edge> graphs[]=new ArrayList[V];
        CreateGraph(graphs);
        boolean[] Vis=new boolean[V];
        boolean[] recstack=new boolean[V];
        //   for (int i = 0; i < V; i++) {
        //     System.out.print("Vertex " + i + " connects to: ");
        //     for (Edge e : graphs[i]) {
        //         System.out.print(e.dst + " "+"Weights"+e.weight);
        //     }

        //     System.out.println();
        // }
        // Bfs(graphs, V);
        // DFS(graphs,0, Vis);
        // PrintallPaths(graphs, 0, 1, Vis, "0");
    // System.out.println(CycleDetection(graphs, 0, Vis, recstack));
    // topSortPrnt(graphs, V);
    // System.out.println(CycleDetectionUndirected( graphs,0, Vis,1));
    // dijkstra(graphs, 0, V);
    BellmanFord(graphs, 0, V);
    }
}