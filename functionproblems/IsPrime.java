// package functionproblems;

// import java.util.Scanner;

// public class IsPrime {
//     public static void main(String[] args) {
//         Scanner in =  new Scanner(System.in);
//         int n=in.nextInt();
//         boolean ans = isPrime(n);
//         System.out.println(ans);
//     }
//     static boolean isPrime(int n) {
//         if (n<=1){
//             return false;
//         }
//         int c =2;
//         while (c*c<=n) {
//             if (n%c==0) {
//                 return false;
                
//             }c++;
            
//         }
//         if (c*c>n) {
//             return true;
            
//         }return false;
        
//     }

// }
//  package functionproblems;

// public class IsPrime {

//     public static void main(String[] args) {
//         int n=40;
//         boolean[]primes=new boolean[n+1];
//         seive(n, primes);
        
//     }
//     static void seive(int n,boolean[] primes){
//         for(int i=2;i*i<=n;i++){
//             if(!primes[i]){
//                 for(int j=i*2;j<=n;j+=i){
//                     primes[j]=true;
//                 }
//             }
//         }
//         for(int i=0;i<=n;i++){
//             if (!primes[i]) {
//                 System.out.print(i+" ");
//             }
//         }
//     }
// }
