package Kunal_Kushwala;

public class _07_DigitProduct {
    static void main() {
        System.out.println(digitProduct(0));
    }
    static int digitProduct(int n){
        if(n%10 ==n)    return n;
        return (n%10) * digitProduct(n/10);
    }
}