package LinearSearch;

public class EvenDigits {
    //count no of digiits are even or not 
    public static void main(String[] args) {
        int[]nums={12,345,26,6,7896};
        System.out.println(findNumbers(nums));
    }
    static int findNumbers(int[]nums){
        int count=0;
        for(int num :nums){
            if (even(num)) {
                count++;
            }
        }
        return count;
    }
  //function to check whether a number contains even digits or not
    static boolean even(int num){
        int noofdigits =digits(num);
        if (noofdigits%2==0){
            return true;
        }
        return false;
    }
    // count no of digits in a num
    static int digits(int num){
        int count=0;
        while (num>0) {
            count++;
            num=num/10;
        }
        return count;
    }
}
