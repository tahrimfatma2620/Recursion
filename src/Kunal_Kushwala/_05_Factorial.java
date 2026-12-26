package Kunal_Kushwala;

public class _05_Factorial {
    static void main() {
        System.out.println(factorial(20));
    }
    static long factorial(int n){
        if(n<0)     return -1;
        if(n<=1)    return 1 ;
        return n * factorial(n-1) ;
    }
}
