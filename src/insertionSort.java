import java.util.Arrays;

public class insertionSort {
    static void iSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    static void reccurInsertion(int[] arr,int pos){
        int temp = pos;
        if(pos <=0){
            reccurInsertion(arr,pos+1);
        }
        if(pos == arr.length){
            return;
        }
        while(arr[temp]<arr[temp--]){
            System.out.println("hello");
            int temp1 = arr[temp-1];
            arr[temp1-1] = arr[temp1];
            arr[temp1] = temp1;
        }
        reccurInsertion(arr,pos+1);
    }
    public static void main(String[] args) {
        int[] arr = {3,2,6,4,2,5,6,1};
        reccurInsertion(arr,1);
        System.out.println("Sorted array = "+Arrays.toString(arr));
    }
}