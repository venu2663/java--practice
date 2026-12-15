// public class Mountain {
//     public static void main(String[]args){
//         int []arr={0,1,2,3,5,1};
//         int peak=peakIndexInMountainArr(arr);
//         System.out.println((peak));

//     }
//     static int peakIndexInMountainArr(int []arr){
//         int start=0;
//         int end=arr.length-1;

//         while (start<end) {
//             int mid = start+(end-start)/2;
//             if (arr[mid]>arr[mid+1]) {
//                 //you are in decresing part of an array this may be the answer but look at left
//                 end =mid;
                
//             }
//             else{
//                 //you are in incresing part of an araay
//                 start=mid+1;
//             }
//         }
//         //in the end, start==end pointing to the largest element in arr
//         return start;
//     }
// }
