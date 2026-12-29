package Kunal_Kushwala;

public class _09_Palindrome {
    static void main() {
        System.out.println(palindrome(12321));
    }

    static boolean palindrome(int n){
        return n == rev(n, 0);
    }
    static int rev(int n , int ans){
        if(n%10 == 0)   return ans;
        return rev(n/10 , ans*10 + n%10);
    }
}
