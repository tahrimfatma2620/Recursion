package Kunal_Kushwala;

public class _06_DigitSum {
    static void main() {
        System.out.println(digitSum(12345));
    }
    static int digitSum(int n){
        if(n==0)    return 0;
        return (n%10) + digitSum(n/10);
    }
}
