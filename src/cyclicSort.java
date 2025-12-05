import java.util.Arrays;

public class cyclicSort {
    static void cSort(int[] arr){
        for(int i = 0;i<arr.length  ;i++){
            while(arr[i] != i+1){
                int temp = arr[arr[i]-1];
                arr[arr[i]-1] = arr[i];
                arr[i] = temp;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int[] arr = {3,5,2,1,4,9,6,8,7};
        cSort(arr);
    }
}