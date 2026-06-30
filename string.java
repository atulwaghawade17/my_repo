public class string {
   static double squre(int n){
        double l=0;
        double h=n;
        double mid=0;
        while(l<=h){
            mid=(l+(h-l))/2;
           if(mid*mid==n){
            return mid;
           }
           if(mid*mid<n){
            l=mid+1;
           }
           else{
            h=mid-1;
           }
        }
        return mid;
    }
    public static void main(String[] args) {
        System.out.println(squre(16));
    }
}