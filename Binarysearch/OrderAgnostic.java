// package Binarysearch;

// import javax.swing.plaf.basic.BasicSliderUI.ActionScroller;

// public class OrderAgnostic {
//     public static void main(String[] args) {
//         //int []arr={-18,-12,-4,0,2,3,4,15,16,18,22,45,85,98};
//         int[]arr={98,88,58,45,37,24,19,13,10,5,3};
//         int target=37;
//         int ans=orderAgnostic(arr, target);
//         System.out.println(ans);
//     }
//     static int orderAgnostic(int[]arr,int target){
//         int start=0;
//         int end=arr.length-1;

//         boolean isAsc;
//         if (arr[start]<arr[end]) {
//             isAsc=true;
//         }else{
//             isAsc=false;
//         }
//         while (start<=end) {
//             //find the middle element
//             int mid=start+(end-start)/2;
//             if (arr[mid]==target) {
//                 return mid;
                
//             }
//             if (isAsc) {
//                 if (target<arr[mid]) {
//                     end=mid-1;
//                  }else if (target>arr[mid]) {
//                     start=mid+1;
//                  }
//             }else{
//                 if (target>arr[mid]) {
//                     end=mid-1;
//                  }else if (target<arr[mid]) {
//                     start=mid+1;
//                  }
    
//             }

            
//         }
//         return-1;
//     }
// }
