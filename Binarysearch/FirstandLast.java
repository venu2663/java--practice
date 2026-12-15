// package Binarysearch;

// public class FirstandLast {
//     public static void main(String[] args) {
//         int []arr={5,7,7,8,8,9};
//         int target=7;
        
        
//     }
//     public int[]searchRange(int[]nums,int target){
//         int[]ans={-1,-1};
//         int start=search(nums, target, true);
//         int end=search(nums, target, false);

//         ans[0]=start;
//         ans[1]=end;
//         return ans;
//         // int start =0;
//         // int end =nums.length-1;

//         // while (start<=end) {
//         //     //find the middle element
//         //     int mid=start+(end-start)/2;
//         //     if (target<nums[mid]) {
//         //         end=mid-1;
//         //      }else if (target>nums[mid]) {
//         //         start=mid+1;
//         //      }else{
//         //         return mid;
//         //      }

            
//         // }
        
//     }
//     int search(int[]nums,int target,boolean findstartindex){
//         int ans=-1;
//         int start =0;
//         int end =nums.length-1;

//         while (start<=end) {
//             //find the middle element
//             int mid=start+(end-start)/2;
//             if (target<nums[mid]) {
//                 end=mid-1;
//              }else if (target>nums[mid]) {
//                 start=mid+1;
//              }else{
//                 ans=mid;
//                 if (findstartindex) {
//                     end=mid-1;
                    
//                 }else{
//                     start=mid+1;
//                 }
//              }
//         }
//         return ans;
//     }
// }