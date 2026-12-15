public class Sortedarr {
    public static void main(String[] args) {
        int []nums={1,2,3,5,6,7,8};
        System.out.println(sorted(nums, 0));
        
    }
    static boolean sorted(int []arr,int index){
        if(index==arr.length-1){
            return true;
        }
        else{
            return arr[index]<arr[index+1] && sorted(arr, index+1);
        }
    }
}
