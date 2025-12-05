import java.util.Arrays;

public class BinarySearch {
    static int binarySearch(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start+((start+end)/2);
            if(target<arr[mid]){
                end = mid-1;
            }
            else if(target>arr[mid]){
                start = mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
    static int reccursiveBinarySearch(int[] arr, int low, int high, int key) {
        if(low>high){
            return -1;
        }
        int mid = (low+high)/2;
        if(arr[mid] == key){
            return mid;
        }
        else if(arr[mid]>key){
            return reccursiveBinarySearch(arr,low,mid-1,key);
        }
        else if (arr[mid]<key) {
            return reccursiveBinarySearch(arr,mid+1,high,key);
        }
        return -1;
    }
     public static void main(String[] args) {
        int[] arr = {2,3,4,5,6,7,8,9};
        int r;
        System.out.println(reccursiveBinarySearch(arr,0,arr.length-1,7));
     }
}