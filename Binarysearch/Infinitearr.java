// package Binarysearch;
// public class Infinitearr {
//     public static void main(String[]args){
//         int[]arr={1,3,4,6,9,23,24,29,54,76,81,92,99,101,137};
//         int target=101;
//         System.out.println(ans(arr, target));
//     }
//     static int ans(int[]arr,int target){
//         int start=0;
//         int end=1;
//         while (target>arr[end]) {
//             int temp=end+1;
//             end=end+(end-start+1)*2;
//             if (end>=arr.length) {
//                 end=arr.length-1;
//                 break;
                
//             }
//             start=temp;
            
//         }
//         return binarysearch(arr, target, start, end);
//     }
//     static int binarysearch(int[]arr,int target,int start,int end){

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
//         return-1;

//     }
// }
