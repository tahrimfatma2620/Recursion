package Kunal_Kushwala;

//Find Nth Fibonacci

import java.util.Scanner;

public class _03_Fibonacci {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println(fibonacci(sc.nextInt()));
    }
    static int fibonacci(int n){
        if(n<2){
            return n;
        }
        return fibonacci(n-1) + fibonacci(n-2);
    }

}
