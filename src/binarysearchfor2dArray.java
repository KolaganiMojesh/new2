public class binarysearchfor2dArray {
     static int[] search(int[][] arr, int target){
        int rows = arr.length;
        int columns = arr[rows-1].length;
        int newrow = 0;
        int newcloumn = columns-1;
        int[] a = new int[2];
        while (newrow<rows && newcloumn>=0){
            if(arr[newrow][newcloumn] == target){
                    a[0] = newrow;
                    a[1] = newcloumn;
                    return a;
                }
                else if(arr[newrow][newcloumn]>target){
                    newcloumn--;

                }
                else if(arr[newrow][newcloumn]<target){
                    newrow++;
                }
        }
        a[0] = -1;
        a[1] = -1;
        return a;
    }
    public static void main(String[] args) {
        int[][] arr = {{10,20,30,40},{15,25,35,45},{28,29,37,49},{33,34,38,50}};
        int[] a = search(arr, 0);
        if(a[0] == -1){
            System.out.println("Element not found");
        }
        else{
            System.out.println("Row = "+a[0]+" Column = "+a[1]);
        }
    }
}
