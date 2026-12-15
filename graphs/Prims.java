package graphs;

import java.util.Scanner;

public class Prims {
      public static void main(String []args){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number of vertices");
        int n=sc.nextInt();
        int [][]graph=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                graph[i][j]=sc.nextInt();
            }
        }
        boolean visited[]=new boolean[n];
        int mincost=0;
        int edgecount=0;
        visited[0]=true;
        
        while(edgecount<n-1){
            int min=Integer.MAX_VALUE;
            int x=-1,y=-1;
            for(int i=0;i<n;i++){
                if(visited[i]){
                    for(int j=0;j<n;j++){
                        if(!visited[j] && graph[i][j]!=0 && graph[i][j]<min){
                            min=graph[i][j];
                            x=i;
                            y=j;
                        }
                    }
                }
            }
            visited[y]=true;
            mincost+=min;
            edgecount++;
            System.out.println("edge: " + x + " -> " + y + " cost: " + min);
        }
        System.out.println("mincost: "+mincost);
        
    }
    
}
