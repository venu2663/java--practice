import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class apnacollege {
    static class Edge{
        int src;
        int dest;
        int weight;
        Edge(int src,int dest){
            this.src = src;
            this.dest = dest;

        }
         Edge(int src,int dest,int weight){
            this.src = src;
            this.dest = dest;
            this.weight = weight;

        }
    }
    static  void creategraph(ArrayList<Edge>graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0, 2));
        graph[1].add(new Edge(1, 2));
        graph[1].add(new Edge(1, 3));
        
        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));
        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 2));


    }

    public static  void bfs(ArrayList<Edge> graph[],int V,boolean vis[],int start){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        
        while (!q.isEmpty()) {
            int curr = q.remove();
            if(vis[curr]== false){
                System.out.print(curr+" ");
                vis[curr]= true;
                for(int i=0;i<graph[curr].size();i++){
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);

                }

            }
        }

    }

    public static  void dfs(ArrayList<Edge> graph[],int curr,boolean vis[]){
        System.out.print(curr + " ");
        vis[curr]= true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(vis[e.dest]== false){
                 dfs(graph, e.dest, vis);

            }
        }
       
    }


    public static void main(String[] args) {
        int V = 4;
        ArrayList<Edge> graph[] = new ArrayList[V];
        creategraph(graph);

        for(int i=0;i<graph[2].size();i++){
            Edge e = graph[2].get(i);
            System.out.print(e.dest+ " ");
            
        }
        System.out.println();
        boolean vis[] = new boolean[V];
        // for(int i=0;i<V;i++){
        //     if(vis[i]== false){
        //         bfs(graph,V,vis,i);
        //     }
        // }
        for(int i=0;i<V;i++){
            if(vis[i]== false){
                 dfs(graph, i, vis);
                
            }
        }

        
    }
}
