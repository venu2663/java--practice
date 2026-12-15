// package recursion;
import java.util.Scanner;

public class revNums {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(rev(num,0));
        System.out.println("abcd");
        System.out.println(rev2(num));
        System.out.println(sum);

    }
    public static int sum =0;
    static int rev(int n,int ans){
        if(n%10 == n){
            return ans*10+n; 
        }
        int rem = n%10;
        return rev(n/10,ans*10+rem);
    }
    static int rev2(int n){
        if(n%10 == n){
            return sum*10+n; 
        }
        int rem = n%10;
        sum = sum*10+rem ;
        return rev2(n/10);
    }
}
