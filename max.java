import java.util.Arrays;
public class max {
    public static void main(String[] args) {
      
        int[] arr={0,0,1,0,2,0,5,5};
       
         Arrays.sort(arr);
        int ans=0;
    for(int i=arr.length-1;i>=0;i--){
            ans=ans*10+arr[i];
        }
    System.out.println(ans);
}
}
