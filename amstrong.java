package com.codegnan.conditionalstatements;

import java.util.Scanner;

public class amstrong {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int og = n;
        
        int count = 0;
        int temp = n;
        
        // Count digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int sum = 0;
        temp = n;  // reset to original number

        // Calculate sum of digits^count
        while (temp > 0) {
            int digit = temp % 10;
            int power = 1;
            for (int i = 0; i < count; i++) {
                power *= digit;
            }
            sum += power;
            temp = temp / 10;
        }


        // Check Armstrong condition
        if (sum == og) {
            System.out.println(og + " is an Armstrong number");
        } else {
            System.out.println(og + " is not an Armstrong number");
        }

        sc.close();
    }
}
