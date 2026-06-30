import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class knew {
    public static void main(String[] args){
        Map<String,Integer> mp=new HashMap<>();
        int[] a={1,2,3,4,5,6};
        int k=Arrays.binarySearch(a, 6);
        System.out.println("element present at imdex "+k);
        int[] b={10,2,4,1,45,90};
        Arrays.sort(b);
        for (int i : b) {
            System.out.print(i+" ");
        }
        mp.put("one", 1);
        mp.put("two", 2);
        mp.put("three", 3);
        mp.put("four", 4);
       // System.out.println(mp);
    //    System.out.println(mp.keySet());
    //    System.out.println(mp.values());
    mp.remove("four");
  
   
        for(Map.Entry<String,Integer> e :mp.entrySet()){
            System.out.println(e);
            // System.out.println(e.getKey());
            // System.out.println(e.getValue());

        }
    }
}
