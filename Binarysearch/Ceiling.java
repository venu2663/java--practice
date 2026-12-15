// package Binarysearch;

// public class Ceiling {
//     public static void main(String[] args) {
//         int []arr={2,4,8,13,15,17,21,27,31,35};
//         int target=7;
//         int ans =ceiling(arr,target,0,arr.length-1);
//         System.out.println(ans);
//     }
//     static int ceiling(int[]arr,int target,int start,int end){
        
//         while (start<=end) {
//             //find the middle element
//             int mid=start+(end-start)/2;
//             if (target<arr[mid]) {
//                 end=mid-1;
//              }else if (target>arr[mid]) {
//                 start=mid+1;
//              }else{
//                 return mid;
//              }

           
            
//         }
//         return arr[start];
//     }
// }
