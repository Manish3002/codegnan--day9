package com.codegnan.conditionalstatements;

import java.util.Scanner;

public class fibinocci {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int a = 0, b = 1;

        for (int i = 1; i <= n; i++) {
            System.out.println(a);  // print current Fibonacci number
            int next = a + b;
            a = b;
            b = next;
        }

        sc.close();
    }
}
