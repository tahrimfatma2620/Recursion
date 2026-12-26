package Kunal_Kushwala;

public class _08_Reverse {
    static void main() {
        System.out.println(reverse(1234 , 1));
    }
    static int reverse(int n , int a){
        if(n%10==n)    return n;
        return reverse(n/10 , ++a) + n%10*(a*10);
    }
}
