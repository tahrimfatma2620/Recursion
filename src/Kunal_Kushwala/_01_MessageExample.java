package Kunal_Kushwala;

//Print hello world 5 times

public class _01_MessageExample {
    static void message(int n){
        if(n==0){
            return;
        }
        System.out.println("Hello World");
        message(n-1);
    }
    static void main() {
        message(5);
    }
}
