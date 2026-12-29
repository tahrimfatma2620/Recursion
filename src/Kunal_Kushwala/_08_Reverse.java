package Kunal_Kushwala;

//public class _08_Reverse {
//    static void main() {
//        System.out.println(reverse(123 , 0));
//    }
//    static int reverse(int n , int ans) {
//        if (n % 10 == 0) return ans;
//        return reverse(n/10 , ans*10 + n%10);
//    }
//}

//way 2
public class _08_Reverse {
    static void main() {
        reverse(12345);
        System.out.println(sum);
    }
    static int sum = 0;
    static void reverse(int n){
        if (n%10 == 0)  return;
        sum = sum*10 + n%10;
        reverse(n/10);
    }
}