// package Binarysearch;

// public class floor {
//     public static void main(String[] args) {
//         int[]arr={2,4,8,13,15,17,21,27,31,35};
//         int target=23;
//        int ans= findfloor(arr,target,0,arr.length-1);
//         System.out.println(ans);
        
//     }
//     static int findfloor(int[]arr,int target,int start,int end){
//         while (start<=end) {
//             int mid=start+(end-start)/2;
            
//             if (target==arr[mid]) {
//                 return mid;
                
//             }else if (target>arr[mid]) {
//                 start=mid+1;
//             }else {
//                 end=mid-1;
//             }
//         }
//         return arr[end];
//     }
// }
