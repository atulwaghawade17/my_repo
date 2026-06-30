import java.util.Scanner;
public class practice {
 public static void rev(int[] array,int l,int r){
   //int[] arr={};
   while(l<r){
    int temp=array[l];
    array[l]=array[r];
    array[r]=temp; 
    l++;    
    r--;

   }

  
 }/* */
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int count=0;
        int[] a=new int[n];
        for(int  i=0;i<n;i++){
            a[i]=s.nextInt();
    }
    int k=s.nextInt();
    rev(a, 0, k-1);
    rev(a,k,a.length-1);
    rev(a,0,a.length-1);

   for(int i=0;i<n;i++){
    System.out.print(a[i]+" ");
   }
}
}
