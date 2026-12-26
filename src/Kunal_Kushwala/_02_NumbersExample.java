package Kunal_Kushwala;
//take a number n
//print number from 1 to n

import java.util.Scanner;

public class _02_NumbersExample {
    static void main() {
        Scanner sc = new Scanner(System.in);
        series(sc.nextInt());
    }
    static void series(int n){
        if(n==0){
            return ;
        }
        series(n-1);
        System.out.println(n);
    }
}
