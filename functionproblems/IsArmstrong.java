// package functionproblems;

// import java.util.Scanner;

// public class IsArmstrong {
//     public static void main(String[] args) {
//       //  Scanner input = new Scanner(System.in);
//        // System.out.println("please enter a number : ");
//        // int n=input.nextInt();
//        // boolean ans=isarmstrong(n);
//       //  System.out.println(ans);

//         for(int i=100;i<1000;i++){
//             if (isarmstrong(i)) {
//                 System.out.print(i + " ");
//             }
//         }
//     }
//     static boolean isarmstrong(int n){
//         int original =n;
//         int sum = 0;

//         while (n>0) {
//            int rem = n%10;
//             n=n/10;
//             sum=sum+rem*rem*rem;
//         }
//         if (sum==original) {
//             return true;
//         }
//         return false;
//     }
// }
