//import java.util.Scanner;
public class fact {
    public static void main(String args[]){
           //Scanner s=new Scanner(System.in);
           int[] nums={2,4,6};
           int k=2;
           int c=0;
              System.out.println(k+c);
           int left=0;
           int right =nums.length-1;
           while(left<right){
              int sub=Math.abs(nums[left]-nums[right]);
              if(sub==k){
                     c++;
                     left++;
                     right--;
                    
              }
               
           }
           System.out.println(c);
           }
        
    }
    

