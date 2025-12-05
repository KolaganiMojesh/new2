import java.util.ArrayList;
import java.util.List;

public class permutations {
    static List<List<Integer>> perm(int[] arr){
        List<List<Integer>> lis = new ArrayList<>();
        List<Integer> lisin = new ArrayList<>();
        for(int k = 0;k<arr.length;k++){
            lisin.add(arr[k]);
            for(int i = k;i<arr.length;i++){

            }
        }
        return lis;
    }
}
