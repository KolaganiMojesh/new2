import java.util.Arrays;

public class selectionSort {
    static void sSort(int[] arr,int end){
        int max = arr[0];
        int maxpos = 0;
        for(int i = 0;i<end;i++){
            if(arr[i] > max){
                max = arr[i];
                maxpos = i;
            }
        }
        int temp = arr[end-1];
        arr[end-1] = arr[maxpos];
        arr[maxpos] = temp;
        end--;
        if(end>0){
            sSort(arr, end);
        }
    }
    public static void main(String[] args) {
        int[] arr = {7,3,6,72,5,6,4};
        sSort(arr,arr.length);
        System.out.println(Arrays.toString(arr));
    }    
}
