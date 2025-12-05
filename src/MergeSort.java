import java.util.Arrays;

public class MergeSort {
    static int[] mSort(int[] arr){
        if(arr.length == 1){
            return arr;
        }
        int mid = (arr.length)/2;
        int[] left = mSort(Arrays.copyOfRange(arr,0,mid));
        int[] right = mSort(Arrays.copyOfRange(arr,mid,arr.length));
        return merge(left,right);
    }
    static int[] merge(int[] arr1,int[] arr2){
        int[] mix = new int[arr1.length+arr2.length];
        int left = 0;
        int right = 0;
        int pos = 0;
        while(left < arr1.length && right < arr2.length){
            mix[pos++]  = (arr1[left]<arr2[right])?arr1[left++]:arr2[right++];
        }

        while(left < arr1.length){
            mix[pos++] = arr1[left++];
        }
        while(right < arr2.length) {
            mix[pos++] = arr2[right++];
        }
        return mix;
    }

    public static void main(String[] args) {
        int[] arr = {6,3,7,8,3,8,2};
        System.out.println(Arrays.toString(mSort(arr)));
    }
}
