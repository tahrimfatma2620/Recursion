package Kunal_Kushwala;

public class _08_Reverse {
    static void main() {
        System.out.println(reverse(123 , 0));
    }
    static int reverse(int n , int ans) {
        if (n % 10 == 0) return ans;
        return reverse(n/10 , ans*10 + n%10);
    }
}
