// package patterns;

// public class Main {
    
// }

// 1.  *****
//     *****
//     *****
//     *****
//     *****

// public class Main {
//     public static void main(String[] args) {
//         for(int i=0;i<5;i++){
//             System.out.println(" ");
//             for(int j=0;j<5;j++){
//                 System.out.print("*");
//             }
//         }
//     }

    
// }

// 2.  *
//     **
//     ***
//     ****
//     *****

// public class Main{
//     public static void main(String[]args){
//         for(int row=0;row<5;row++){
            
//             //for every row run the coloumn
//             for(int col=0;col<=row;col++){ 

//                 System.out.print("* ");
//             }
//             //when one row is printed we need to add a new line 
//             System.out.println();
//         }
//     }
// }

// 3.  *****
//     ****
//     ***
//     **
//     *

// public class Main{
//     public static void main(String[] args) {
//         for(int row=1;row<=5;row++){
//             //we want to print cols in  descreasing order so it is taken as n-i+1;
//             for(int col=1;col<=5-row+1;col++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }

// 4.  1
//     1 2
//     1 2 3
//     1 2 3 4
//     1 2 3 4 5
// public class Main{
//     public static void main(String[] args) {
//         for(int row=1;row<=5;row++){
//             for(int col=1;col<=row;col++){
//                 System.out.print(col+" ");
//             }
//             System.out.println();
//         }
//     }
// }


// 5.  *
//     **
//     ***
//     ****
//     *****
//     ****
//     ***
//     **
//     *

// public class Main{
//     public static void main(String[] args) {
//         pattern5(5);
//     }
//     static void pattern5(int n){
//         for(int row=0;row<2*n;row++){
//             int totalColsInRow=row > n? 2*n-row:row;
//             for(int cols=0;cols<totalColsInRow;cols++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }

// }

// 6.       *
//         **
//        ***
//       ****
//      *****
// public class Main{
//     public static void main(String[] args) {
//         int rows=5;
//         for(int i=0;i<rows;i++){
//             for(int j=0;j<rows-i-1;j++){
//                 System.out.print(" ");

//             }
//             for(int j=0;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


// 7.   *****
//       ****
//        ***
//         **
//          *


// 8.      *
//        ***
//       *****
//      *******
//     *********


// 9.  *********
//      *******
//       *****
//        ***
//         *


// 10.      *
//         * *
//        * * *
//       * * * *
//      * * * * *


// 11.  * * * * *
//       * * * *
//        * * *
//         * *
//          *


// 12.  * * * * *
//       * * * *
//        * * *
//         * *
//          *
//          *
//         * *
//        * * *
//       * * * *
//      * * * * *


// 13.      *
//         * *
//        *   *
//       *     *
//      *********


// 14.  *********
//       *     *
//        *   *
//         * *
//          *


// 15.      *
//         * *
//        *   *
//       *     *
//      *       *
//       *     *
//        *   *
//         * *
//          *


// 16.           1
//             1   1
//           1   2   1
//         1   3   3   1
//       1   4   6   4   1


// 17.      1
//         212
//        32123
//       4321234
//        32123
//         212
//          1
// public class Main{
//     public static void main(String[] args) {
//         pattern17(5);
//     }static void pattern17(int n){
//         for(int row=1;row<2*n;row++){
//             int c=row>n?2*n-row:row;
//             for(int space=0;space<n-c;space++){
//                 System.out.print("  ");
//             }
//             for(int col=c;col>=1;col--){
//                 System.out.print(col +" ");
//             }
//             for(int col=2;col<=c;col++){
//                 System.out.print(col +" ");
//             }
//             System.out.println();
//         }
//     }
// }


// 18.   **********
//       ****  ****
//       ***    ***
//       **      **
//       *        *
//       *        *
//       **      **
//       ***    ***
//       ****  ****
//       **********


// 19.    *        *
//        **      **
//        ***    ***
//        ****  ****
//        **********
//        ****  ****
//        ***    ***
//        **      **
//        *        *


// 20.    ****
//        *  *
//        *  *
//        *  *
//        ****

// 21.    1
//        2  3
//        4  5  6
//        7  8  9  10
//        11 12 13 14 15

// 22.    1
//        0 1
//        1 0 1
//        0 1 0 1
//        1 0 1 0 1

// 23.        *      *
//          *   *  *   *
//        *      *      *

// 24.    *        *
//        **      **
//        * *    * *
//        *  *  *  *
//        *   **   *
//        *   **   *
//        *  *  *  *
//        * *    * *
//        **      **
//        *        *

// 25.       *****
//          *   *
//         *   *
//        *   *
//       *****

// 26.   1 1 1 1 1 1
//       2 2 2 2 2
//       3 3 3 3
//       4 4 4
//       5 5
//       6

// 27.   1 2 3 4  17 18 19 20
//         5 6 7  14 15 16
//           8 9  12 13
//             10 11

// 28.      *
//         * *
//        * * *
//       * * * *
//      * * * * *
//       * * * *
//        * * *
//         * *
//          *
// public class Main{
//     public static void main(String[] args) {
//         pattern28(5);
//     }
//     static void pattern28(int n){
//         for(int rows=0;rows<2*n;rows++){
//             int totalColsInRow=rows>n?2*n-rows:rows;
//             int noOfSpaces=n-totalColsInRow;
//             for(int s=0;s<noOfSpaces;s++){
//                 System.out.print(" ");
//             }
//             for(int col=0;col<totalColsInRow;col++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }

// }

// 29.      
//        *        *
//        **      **
//        ***    ***
//        ****  ****
//        **********
//        ****  ****
//        ***    ***
//        **      **
//        *        *

// 30.         1
//           2 1 2
//         3 2 1 2 3
//       4 3 2 1 2 3 4
//     5 4 3 2 1 2 3 4 5
// public class Main{
//     public static void main(String[] args) {
//         pattern30(5);
//     }
//     static void pattern30(int n){
//         for(int row=1;row<=n;row++){
//             for(int space=0;space<n-row;space++){
//                 System.out.print("  ");
//             }
//             for(int col=row;col>=1;col--){
//                 System.out.print(col+" ");
//             }
//             for(int col=2;col<=row;col++){
//                 System.out.print(col+" ");
//             }
//             System.out.println();
//         }
//     }
// }


// 31.      4 4 4 4 4 4 4  
//          4 3 3 3 3 3 4   
//          4 3 2 2 2 3 4   
//          4 3 2 1 2 3 4   
//          4 3 2 2 2 3 4   
//          4 3 3 3 3 3 4   
//          4 4 4 4 4 4 4  
// public class Main{
//     public static void main(String[] args) {
//         pattern31(8);
        
//     }
//     static void pattern31(int n){
//         for(int row=0;row<=n;row++){
//             for(int col=0;col<=n;col++){
//                 int atEveryIndex=Math.max(Math.max(row, col), Math.max(n-row, n-col));
//                 System.out.print(atEveryIndex+" ");
//             }
//             System.out.println();
//         }
//     }
// } 

// 32.    E
//        D E
//        C D E
//        B C D E
//        A B C D E

// 33.    a
//        B c
//        D e F
//        g H i J
//        k L m N o
     
// 34.    E D C B A
//        D C B A
//        C B A
//        B A
//        A
       
// 35.    1      1
//        12    21
//        123  321
//        12344321
