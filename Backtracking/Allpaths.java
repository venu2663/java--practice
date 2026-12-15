// package Backtracking;

// import java.util.ArrayList;
// import java.util.Arrays;

// public class Allpaths {
//     public static void main(String[] args) {
//         boolean[][]board={
//                         {true,true,true},
//                         {true,false,true},
//                         {true,true,true},
//                     };
//         allpath("", board, 0, 0);
//         System.out.println(allpathlist("", board, 0, 0));
//         int[][]path=new int[board.length][board[0].length];
//         allpathPrint("", board, 0, 0, path, 1);
        
//     }
//  static void allpath(String p,boolean[][]maze,int row,int col){
//         if(row==maze.length-1 && col==maze[0].length-1){
//             System.out.println(p);
//             return;
//         }
//         if (maze[row][col]==false) {
//             return;
//         }
//         maze[row][col]=false;

//         if(row<maze.length-1){
//             allpath(p+'D', maze, row+1, col);
//         }
//         if(col<maze[0].length-1){
//             allpath(p+'R', maze, row, col+1);
//         }
//         if (row>0){
//             allpath(p+'U', maze, row-1, col);
//         }
//         if(col>0){
//             allpath(p+'L', maze, row, col-1);
//         }
//         maze[row][col]=true;
//     }  
//     static ArrayList<String> allpathlist(String p,boolean[][]maze,int row,int col){
//         if(row==maze.length-1 && col==maze[0].length-1){
//            ArrayList<String>list=new ArrayList<>();
//             list.add(p);
//             return list;
//         }
//         ArrayList<String>ans=new ArrayList<>();
//         if (maze[row][col]==false) {
//             return ans;
//         }
//         maze[row][col]=false;

//         if(row<maze.length-1){
//            ans.addAll(allpathlist(p+'D', maze, row+1, col));
//         }
//         if(col<maze[0].length-1){
//             ans.addAll(allpathlist(p+'R', maze, row, col+1));
//         }
//         if (row>0){
//             ans.addAll(allpathlist(p+'U', maze, row-1, col));
//         }
//         if(col>0){
//             ans.addAll(allpathlist(p+'L', maze, row, col-1));
//         }
//         maze[row][col]=true;
//         return ans;
//     }
//     static void allpathPrint(String p,boolean[][]maze,int row,int col,int[][]path,int step){
//         if(row==maze.length-1 && col==maze[0].length-1){
//             path[row][col]=step;
//             for(int[]arr:path){
//                 System.out.println(Arrays.toString(arr));
//             }
//             System.out.println(p);
//             System.out.println();
//             return;
//         }
//         if (maze[row][col]==false) {
//             return;
//         }
//         maze[row][col]=false;
//         path[row][col]=step;

//         if(row<maze.length-1){
//             allpathPrint(p+'D', maze, row+1, col,path,step+1);
//         }
//         if(col<maze[0].length-1){
//             allpathPrint(p+'R', maze, row, col+1,path,step+1);
//         }
//         if (row>0){
//             allpathPrint(p+'U', maze, row-1, col,path,step+1);
//         }
//         if(col>0){
//             allpathPrint(p+'L', maze, row, col-1,path,step+1);
//         }
//         maze[row][col]=true;
//         path[row][col]=0;
//     }    
// }
