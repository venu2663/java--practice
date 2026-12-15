// package Sorting;

// import java.util.Arrays;

// public class Bubblesort {
//     public static void main (String[]args){
//         int []arr={4,5,3,1,2};
//         bubble(arr);
//         System.out.println(Arrays.toString(arr));

//     }
//     static void bubble(int[]arr){
//         boolean swapped;
//         //run the loops n-1 times because for every iteration the greatest element in the array will be sorted 
//         for(int i=0;i<arr.length;i++){
//             swapped=false;
//             for(int j=1;j<arr.length-i;j++){
//                 if (arr[j]<arr[j-1]) {
//                     //swap
//                     int temp=arr[j];
//                     arr[j]=arr[j-1];
//                     arr[j-1]=temp;

//                    swapped=true;
//                 }
//             }
//             //if you did not swap for a particular value of i,this means the array is sorted so no need to excecute the inner loop
//             if ( swapped==false) {
//                 break;
//             }
//         }
//     }
//  }
