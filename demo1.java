import java.util.HashMap;
import java.util.stream.Stream;
public class demo1 {
    public static void main(String[] args) {

        // String a=" abcfhghdbkjmlkxmcnhn";
        // int i=0;
        // int j=a.length()-1;
        // a.trim();

        // char[] s=a.toCharArray();
        // while(i<j){
        //     char c=s[i];
        //     s[i]=s[j];
        //     s[j]=c;
        //     i++;
        //     j--;
        // }
        // System.out.println(a);
        // String rev=a.chars().mapToObj(n->String.valueOf((char)n)).reduce("",(c,e)->e+c).toString();
        // System.out.println(rev);

        int[] arr={10,20,10,22,10,30,40,30,40,50}; // count of each number
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i : arr){
            if(map.containsKey(i)){
                map.put(i, map.get(i)+1);
            }
            else{
                map.put(i, 1);
            }
        }
        System.out.println(map);

        int[] a={1,0,3,2,0,5,0,3,0,3,7,5,6,2}; // move all zeros at the end 
        int j=0;
        
        for(int i=0;i<a.length;i++){
            if(a[i]!=0){
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
                 j++;
                 }
                
                }
            for(int k : a){
                System.out.println(k);

            }

        }
    }

