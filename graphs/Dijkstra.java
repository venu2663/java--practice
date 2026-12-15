// package graphs;
// import java.util.*;

// public class Dijkstra {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[][] graph = new int[n][n];
        
//         for (int i = 0; i < n; i++)
//             for (int j = 0; j < n; j++)
//                 graph[i][j] = sc.nextInt();


//         System.out.println("enter the source vertex:");
//         int src = sc.nextInt();
//         int[] dist = new int[n];
//         boolean[] visited = new boolean[n];
        
//         Arrays.fill(dist, Integer.MAX_VALUE);
//         dist[src] = 0;

//         for (int count = 0; count < n - 1; count++) {
//             int u = -1;
//             int min = Integer.MAX_VALUE;
            
//             for (int i = 0; i < n; i++)
//                 if (!visited[i] && dist[i] < min) {
//                     min = dist[i];
//                     u = i;
//                 }

//             if (u == -1) break; 

//             visited[u] = true;
            
//             for (int v = 0; v < n; v++) {
//                 if (!visited[v] 
//                     && graph[u][v] != 0 
//                     && dist[u] != Integer.MAX_VALUE
//                     && dist[u] + graph[u][v] < dist[v])
//                 {
//                     dist[v] = dist[u] + graph[u][v];
//                 }
//             }
//         }

//         System.out.println("Shortest distances from source " + src + ":");
//         for (int i = 0; i < n; i++)
//             System.out.println("To " + i + " = " + dist[i]);
            
//         sc.close();
//     }
// }
 