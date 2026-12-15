// import java.util.ArrayList;
// import java.util.List;

// public class FindDuplicates {
//     public static void main(String[] args) {
//         int []arr={4,3,2,2,3,4,6,1};
//         allDuplicates(arr);
//         System.out.println(allDuplicates(arr));
//        //find duplicates bwn 1-n so wee take correct as arr[i]-1
        
//     }
//     static List<Integer> allDuplicates(int[]arr){
//         int i=0;
//         while (i<arr.length) {
//             int correct=arr[i]-1;
//             if (arr[i]!=arr[correct]) {
//                 swap(arr, i, correct);
//             }else{
//                 i++;
//             }
//         }

//             List<Integer>ans=new ArrayList<>();
//             for(int index=0;index<arr.length;index++){
//                 if (arr[index]!=index+1) {
//                     ans.add(arr[index]);
//                 }
//             }
        
//        return ans;
//     }
        //this is only for one duplicate
//     static int duplicates(int[]arr){
//          int i=0;
//         while (i<arr.length) {
//             if (arr[i]!=i+1) {
//                 int correct=arr[i]-1;
//                 if (arr[i]!=arr[correct]) {
//                   swap(arr,i,correct);
//                 }else{
//                   return arr[i];
//                 }
            
//             }else{
//                 i++;
//             }
    
//         }
//         return-1;
//    }

//     static void swap(int[]arr,int first,int second){
//         int temp=arr[first];
//         arr[first]=arr[second];
//         arr[second]=temp;
//      }

// }
