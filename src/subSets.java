import java.util.*;

public class subSets {
    static ArrayList<String> SubSet(String str1,String str2){
        if(str2.isEmpty()){
            ArrayList<String> ar = new ArrayList<>();
            ar.add(str1);
            return ar;
        }
        ArrayList<String> ar1 = SubSet(str1+(str2.charAt(0)),str2.substring(1));
        ArrayList<String> ar2 = SubSet(str1,str2.substring(1));
        ar1.addAll(ar2);
        return ar1;
    }
    static List<List<Integer>> SubSetIter(int[] arr){
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num: arr){
            int n = outer.size();
            for (int i = 0;i<n;i++){
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }
        return outer;
    }
    public static void main(String[] args) {
        ArrayList<String> ar12 = SubSet("","abcd");
        //arl.stream().filter(n -> !n.isEmpty()).sorted((i,j) -> (i.length()>j.length())?1:-1).sorted((n,m) -> (n.charAt(0)>m.charAt(0))?1:-1).forEach(n -> System.out.print(n+" "));
        System.out.println(ar12.toString());
    }
}
