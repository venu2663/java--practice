import java.util.Arrays;

public class Countsort {
    public static void main(String[] args) {
        int[] arr={6,3,10,9,2,4,9,23};
        countSort(arr);
        System.out.println(Arrays.toString(arr));

    }
    public static void countSort(int[]arr){
        if(arr== null || arr.length<=1){
            return;
        }
        int max = arr[0];
        for (int i : arr) {
            if(i>max){
                max = i;
            }
            
        }
        int [] countArr = new int[max+1];
        for(int num:arr){
            countArr[num]= countArr[num]+1;
        }
        int index =0;
        for(int i =0;i<max+1;i++){
            while(countArr[i]!= 0){
                arr[index] = i;
                index++;
                countArr[i] = countArr[i]-1;

            }
        }
        

    }
    
}
