package Kunal_Kushwala;
//take a number and print it
//print number from 1 to 5

import java.util.Scanner;

public class _02_NumbersExample {
    static void main() {
        Scanner sc = new Scanner(System.in);
        numbers(sc.nextInt());
    }
    static void numbers(int n){
        System.out.println(n);
        series(5);
    }
    static void series(int n){
        if(n==0){
            return ;
        }
        series(n-1);
        System.out.println(n);
    }
}
