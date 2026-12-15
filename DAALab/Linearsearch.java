package DAALab;

import java.util.Scanner;

public class Linearsearch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.println("Enter the size of the array:");
        int n = in.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        System.out.println("Enter the number to search:");
        int target = in.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                System.out.println("Value found at index: " + i);
                found = true;
                break;  
            }
        }

        if (!found) {
            System.out.println("Value not found in the array.");
        }

        in.close();
    }
}

