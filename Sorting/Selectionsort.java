// package Sorting;

// import java.util.Arrays;

// public class Selectionsort {
//     public static void main(String[] args) {
//         int []arr={5,3,6,4,1};
//         selection(arr);
//         System.out.println(Arrays.toString(arr));
//     }

//     static void selection(int[]arr){
//         for(int i=0;i<arr.length;i++){
//             //find the maximum item in the remaining arr and swap with its index
//             int last=arr.length-i-1;
//             int maxIndex=getMax(arr,0, last);
//             swap(arr,maxIndex,last);

//         }
//     }
//      static int getMax(int[]arr,int start,int end){
//         int max=start;
//         for (int i = start; i <= end; i++) {
//             if(arr[max]<arr[i]){
//                 max=i;
//             }
            
//         }
//         return max;
//      }
//      static void swap(int[]arr,int first,int second){
//         int temp=arr[first];
//         arr[first]=arr[second];
//         arr[second]=temp;
//      }
// }
