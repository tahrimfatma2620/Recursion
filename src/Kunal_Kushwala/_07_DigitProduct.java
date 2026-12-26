package Kunal_Kushwala;

public class _07_DigitProduct {
    static void main() {
        System.out.println(digitProduct(1234));
    }
    static int digitProduct(int n){
        if(n==0)    return 1;
        return (n%10) * digitProduct(n/10);
    }
}
