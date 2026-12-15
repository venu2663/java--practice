// public class RotatedBS {
//     public static void main(String[] args) {
//         int[]arr={4,5,6,7,0,1,2};
//         System.out.println(findPivot(arr));
//          System.out.println(search(arr,6));
    
//     }
//     static int search(int[]arr,int target){
    //     int pivot=findPivot(arr);
    //     //if you don't find a pivot the arr is not rotated
    //     if (pivot==-1) {
    //         //just do normal binary search and find target
    //         return binarysearch(arr, target,0,arr.length-1);

    //     }
    //     if(pivot==target){
    //         //if pivot is found then you have two ascending sorted arrays
    //        return pivot;
    //     }
    //     if (arr[0]<target) {
    //         return binarysearch(arr, target,0, pivot-1);
    //     }else{
    //         return binarysearch(arr, target,pivot+1,arr.length-1);
    //     }
    // } 
    //     static int binarysearch(int[]arr,int target,int start,int end){

    //     while (start<=end) {
    //         //find the middle element
    //         int mid=start+(end-start)/2;
    //         if (target<arr[mid]) {
    //             end=mid-1;
    //          }else if (target>arr[mid]) {
    //             start=mid+1;
    //          }else{
    //             return mid;
    //          }

            
    //     }
    //     return-1;

    // }
    // static int findPivot(int[]arr){
    //     int start=0;
    //     int end =arr.length-1;
    //     while (start<=end) {
    //         int mid=start+(end-start)/2;
    //         //4 cases are over here 
    //         if (mid<end && arr[mid]>arr[mid+1]) {
    //             return mid;
    //         }
    //         if (mid>start && arr[mid]<arr[mid-1]) {
    //             return mid-1;
    //         }
    //         if (arr[mid]<=arr[start]) {
    //             end=mid-1;
    //         }else{
    //             start=mid+1;
    //         }
    //     }
    //     return-1;
    // }

//     static int findPivotwithDuuplicates(int[]arr){
//         int start=0;
//         int end =arr.length-1;
//         while (start<=end) {
//             int mid=start+(end-start)/2;
//             //4 cases are over here 
//             if (mid<end && arr[mid]>arr[mid+1]) {
//                 return mid;
//             }
//             if (mid>start && arr[mid]<arr[mid-1]) {
//                 return mid-1;
//             }
//            //if elements at middle ,start , end are equal then just skip the dupllicates
//            if (arr[mid]==arr[start] && arr[mid]==arr[end]) {
//               if (arr[start]>arr[start+1]) {
//                 return start;
                
//               }
//               start++;
//               if (arr[end]<arr[end-1]) {
//                 return end-1;
                
//               }end--;
//             }
//             //skip the duplicates

//            else if (arr[start]<arr[mid]||arr[start]==arr[mid]&& arr[mid]>arr[end]) {
//             start=mid+1;
            
//            } else{
//             end=mid-1;
//            }
           
//         }
//         return-1;
//     }


    
// }
// public class Rotatedcount {
//     public static void main(String[] args) {
//         int[]arr={4,5,6,7,0,1,2};
//         System.out.println(countRotations(arr));
//     }
//     static int countRotations(int[]arr){
//         int pivot=findPivot(arr);
//         return pivot+1;
  
//     }
//        static int findPivot(int[]arr){
//                 int start=0;
//                 int end =arr.length-1;
//                 while (start<=end) {
//                     int mid=start+(end-start)/2;
//                     //4 cases are over here 
//                     if (mid<end && arr[mid]>arr[mid+1]) {
//                         return mid;
//                     }
//                     if (mid<start && arr[mid]<arr[mid-1]) {
//                         return mid-1;
//                     }
//                     if (arr[mid]<=arr[start]) {
//                         end=mid-1;
//                     }else{
//                         start=mid+1;
//                     }
//                 }
//                 return-1;
//             }
//         }
    
    

    
