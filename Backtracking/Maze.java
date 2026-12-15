// package Backtracking;

// import java.util.ArrayList;
// import java.util.List;

// public class Maze {
//     public static void main(String[] args) {
//         // System.out.println(maze(3, 3));
//         // mazepath("", 3, 3);
//         // System.out.println(mazepathret("", 3, 3));
//         // mazedaigonal("", 3, 3);
//         // System.out.println(mazedaigonalret("", 3, 3));
//         // boolean[][]board={
//         //     {true,true,true},
//         //     {true,false,true},
//         //     {true,true,true},
//         // };
//         // mazepathobstacles("", board, 0, 0);
//         // System.out.println(mazepathobstaclesret("", board, 0, 0));

        
//     }
//     // static int maze(int row,int col){
//     //     if(row==1||col==1){
//     //         return 1;
//     //     }
//     //     int left=maze(row-1, col);
//     //     int right=maze(row,col-1);
//     //     return left+right;
//     // }
//     // static void mazepath(String p,int row,int col){
//     //     if(row==1 && col==1){
//     //         System.out.println(p);
//     //         return;
//     //     }
//     //     if(row>1){
//     //         mazepath(p+'D', row-1, col);
//     //     }
//     //     if(col>1){
//     //         mazepath(p+'R', row, col-1);
//     //     }
       
//     // }
//     // static ArrayList<String> mazepathret(String p,int row,int col){
//     //     if(row==1 && col==1){
//     //      ArrayList<String>list=new ArrayList<>();
//     //         list.add(p);
//     //         return list;
//     //     } 
//     //     ArrayList<String>ans=new ArrayList<>();
//     //     if(row>1){
//     //         ans.addAll(mazepathret(p+'D', row-1, col));
//     //     }
//     //     if(col>1){
//     //       ans.addAll(mazepathret(p+'R', row, col-1));
//     //     }
//     //     return ans;
       
//     // }
//     // static void mazedaigonal(String p,int row,int col){
//     //     if(row==1 && col==1 ){
//     //         System.out.println(p);
//     //         return;
//     //     }
//     //     if (row>1&& col>1){
//     //         mazedaigonal(p+"D", row-1, col-1);
            
//     //     }
//     //     if(row>1){
//     //         mazedaigonal(p+'V', row-1, col);
//     //     }
//     //     if(col>1){
//     //         mazedaigonal(p+'H', row, col-1);
//     //     }
       

//     // }
//     // static ArrayList<String>mazedaigonalret(String p,int row,int col){
//     //     if(row==1 && col==1 ){
//     //         ArrayList<String>list=new ArrayList<>();
//     //         list.add(p);
//     //         return list;
//     //     }
//     //     ArrayList<String>ans=new ArrayList<>();

//     //     if (row>1&& col>1){
//     //        ans.addAll(mazedaigonalret(p+"D", row-1, col-1));
            
//     //     }
//     //     if(row>1){
//     //         ans.addAll(mazedaigonalret(p+'V', row-1, col));
//     //     }
//     //     if(col>1){
//     //         ans.addAll(mazedaigonalret(p+'H', row, col-1));
//     //     }
//     //     return ans;
       

//     // }
//     // static void mazepathobstacles(String p,boolean[][]maze,int row,int col){
//     //     if(row==maze.length-1 && col==maze[0].length-1){
//     //         System.out.println(p);
//     //         return;
//     //     }
//     //     if (maze[row][col]==false) {
//     //         return;
//     //     }
//     //     if(row<maze.length-1){
//     //         mazepathobstacles(p+'D', maze, row+1, col);
//     //     }
//     //     if(col<maze[0].length-1){
//     //         mazepathobstacles(p+'R', maze, row, col+1);
//     //     }
       
//     // }
//     // static ArrayList<String>mazepathobstaclesret(String p,boolean[][]maze,int row,int col){
//     //     if(row==maze.length-1 && col==maze[0].length-1){
//     //         ArrayList<String>list=new ArrayList<>();
//     //         list.add(p);
//     //         return list;
//     //     }
//     //     ArrayList<String>ans=new ArrayList<>();
//     //     if (maze[row][col]==false) {
//     //         return ans;
//     //     }
//     //     if(row<maze.length-1){
//     //         ans.addAll(mazepathobstaclesret(p+'D', maze, row+1, col));
//     //     }
//     //     if(col<maze[0].length-1){
//     //         ans.addAll(mazepathobstaclesret(p+'R', maze, row, col+1));
//     //     }
//     //     return ans;
       
//     // }

// }
