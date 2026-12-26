package Kunal_Kushwala;

public class _04_BinarySearch {
    static void main() {
        int n= 7;
        int[] arr = { 1, 2 ,3 , 4 , 55 ,66 ,78};
        int target= 78 ;
        System.out.println(BinarySearch(arr , target , 0 , n-1));
    }
    static int BinarySearch(int[] arr , int k , int low , int high){
        if(low>high) return -1;

        int mid = (low + high)/2;

        if(arr[mid] == k)    return mid;
        if(arr[mid]>k) high = mid - 1 ;
        else low = mid + 1 ;

        return BinarySearch(arr , k , low , high);
    }
}
