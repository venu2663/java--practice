package LinearSearch;

public class Main {
    //code for search in range
        public static void main(String[] args) {
        int[]nums={12,34,43,3,29,19,76,55,85};
        int target = 19;

        int ans = linearsearch(nums,target,1,6);
        System.out.println(ans);
    }
    static int linearsearch(int []arr,int target,int start,int end){
        if (arr.length ==0){
            return -1;
        }
        
      for(int index=start;index<end;index++){
        int element =arr[index];
        if (element ==target) {
            return index;
        }
      } 
      return -1; 

    }
}

    // //searching a strinng
    // public static void main(String[] args) {
    //     String name="venuanu";
    //      char target = 'a';
    //      System.out.println(search(name,target));

    // }
     
    // static boolean search(String str,char target){
    //     if (str.length()==0){
    //         return false;
    //     }

    //     for(int i=0;i<str.length();i++){
    //         if (target==str.charAt(i)) {
    //             return true;
                
    //         }
    //     }
    //     return false;
    // }  
        
 

    // //code for lineaSearch
    // public static void main(String[] args) {
    //     int[]nums={12,34,43,3,29,19,76,55,85};
    //     int target = 199;
    //     int ans = linearsearch(nums,target);
    //     System.out.println(ans);
    // }
    // static int linearsearch(int []arr,int target){
    //     if (arr.length ==0){
    //         return -1;
    //     }
        
    //   for(int index=0;index<arr.length;index++){
    //     int element =arr[index];
    //     if (element ==target) {
    //         return index;
    //     }
    //   } 
    //   return -1; 

    // }

