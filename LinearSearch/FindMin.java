package LinearSearch;

public class FindMin {
    //finding in range
    public static void main(String[] args) {
        int[]nums={12,34,43,3,29,19,76,55,85};
      System.out.println(min(nums,1,5));

    }
    static int min(int[]arr,int start,int end){
        int ans =arr[0];
        for(int i=start;i<end;i++){
            if (arr[i]<ans) {
              ans = arr[i];
    
        }
    }
    return ans;
    }


    // public static void main(String[] args) {
    //     int[]nums={12,34,43,3,29,19,76,55,85};
    //     System.out.println(min(nums));
    // }
    // static int min(int[]arr){
    //     int ans=arr[0];
    //     for(int i=0;i<arr.length;i++){
    //         if (arr[i]<ans) {
    //             ans = arr[i];
    //         }
    //     }
    //     return ans;

    // }
}
    




