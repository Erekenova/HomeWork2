package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double m = 0;
        double n = 0;
        int a = 0;
        int b = 0;
        System.out.println( "Введите a:");
        a = in.nextInt();
        System.out.println( "Введите b:");
        b = in.nextInt();

        if ( a >= b ) {
            n = Math.cbrt(a-b);
        }
        if ( a < b ) {
            n =  Math.pow(a,2) + ((a - b) / Math.sin(Math.toRadians(a - b)));
        }
        if (n < b) {
            m = ((n + a) / -b ) + Math.sqrt(Math.pow(Math.sin(Math.toRadians(a)),2) -Math.cos(Math.toRadians(n)));
        }
        if (n == b) {
            m = Math.pow(b,2) - Math.tan(Math.toRadians(n * a));
        }
        if (n > b) {
            m = Math.pow(b,3) + n * Math.pow(a,2);
        }
        System.out.println( "m = " + m);
        System.out.println( "n = " + n);
    }
}

