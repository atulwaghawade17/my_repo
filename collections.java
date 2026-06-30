import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class collections {
    public static void main(String[] args) {
        List<Integer> nums=Arrays.asList(22,53,14,55,8);
        //System.out.println(nums);
        List<String> words=Arrays.asList("work","shine","kingSize","notebook","mpbile");
        String s1="hello world";
       // nums.forEach(n->System.out.println(n));
        // int sum=nums.stream()
        //         .filter(n->n%2==0).map(n->n*n).reduce(0, (c,e)->c+e);  //filter is used for conditions filter the values return type is boolean                  
                                                                                    // map used for perform the opertion return type is void reduce is used for perform operation return type is int
            List<String> res=words.stream().filter(n->n.length()==2).map(n->n.toUpperCase()).toList();
            System.out.println(res);
            String rev=s1.chars().mapToObj(n->String.valueOf((char)n)).reduce("",(c,e)->e+c).toString();
            System.out.println(rev);
       List<Integer> result=nums.stream().sorted().toList();
       result.forEach(n->System.out.print(n));
       System.out.println(result);
    }   
}
