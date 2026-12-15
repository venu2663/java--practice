package functionproblems;

import java.util.Scanner;

public class HcfandLcm {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the first number");
        int a =input.nextInt();
        System.out.println("enter the seecond number");
        int b =input.nextInt();
        int hcf=caculatehcf(a,b);
        int lcm=(a*b)/hcf;

        System.out.println("hcf is :"+hcf);
        System.out.println("lcm is :"+lcm);

    }
    static int caculatehcf(int num1,int num2){
        while (num2!=0) {
            int temp=num2;
            num2 = num1%num2;
            num1=temp;
        }
        return num1;
    }
}
