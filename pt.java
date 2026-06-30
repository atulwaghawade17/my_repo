import java.util.*;
public class pt 
{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n,i,j;
        n =s.nextInt();
        for(i=0;i<2*n;i++){
            int col=i>n?2*n-i:i;
            int space=n-col;
            for(int k=0;k<space;k++){
                System.out.print(" ");
            }
            for(j=0;j<col;j++){
                System.out.print("* ");
               // System.out.print(j+" "+i);

            }
            System.out.println();
        }
    }
    
}
