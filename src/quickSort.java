import java.util.Arrays;

public class quickSort {
    static void qSort(int[] arr,int start,int end){
        if(start ==end-1){
            return;
        }
        int pivot = arr[arr.length-1];
        int pivotIndex = -1;
        System.out.println("start = "+start+"end = "+end);
        while(start<end){
            while(arr[start]<pivot){
                start++;
            }
            while ((arr[end]>pivot)){
                end--;
                System.out.println("end ="+end);
            }
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            pivotIndex++;
        }
        System.out.println(pivotIndex+" "+start+" "+end);
        qSort(arr,start,pivotIndex);
        qSort(arr,pivotIndex+1,end);
    }
    public static void main(String[] args) {
        int[] arr = {4,6,3,2,9,7};
        qSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
