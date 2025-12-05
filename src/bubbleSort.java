public class bubbleSort {

    static void bsort(int[] arr){
        for(int j = 0;j<arr.length-1;j++){
            boolean b = false;
            for(int i = 0;i<arr.length-1-j;i++){
                if(arr[i]>arr[i+1]){
                b = true;
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
                }
            }
            if(!b){
            return;
            }
        }
    }
    static void recurrBubble(int[] arr,int end){
        if(end==0){
            return;
        }
        for(int i = 0;i<end-1;i++){
            if(arr[i]>arr[i+1]){
                int temp = arr[i+1];
                arr[i+1] = arr[i];
                arr[i] = temp;
            }
        }
        recurrBubble(arr,end-1);
    }
    public static void main(String[] args) {
        int[] arr = {1,5,3,2,4};
        recurrBubble(arr,arr.length);
        for(int i:arr){
            System.out.println(i);
        }
    }
}