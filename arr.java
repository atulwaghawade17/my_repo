
public class arr {
    public static void main(String[] args) {
       /*ArrayList<Integer> arr=new ArrayList<Integer>();
        int [] a={12,21,34,14,75,67};
        for(int i=0;i<a.length;i++){
            arr.add(a[i]);
            }*/
          /*  String s1="NEAR",s2="";
           for(int i=0;i<s1.length();i++){
            s2=s1.charAt(i)+s2;
           } 
           System.out.println(s2);*/
           int[] arr={12,12,12,1,2,1,3,1,3,3};
           int res=0;
           for(int i=0;i<arr.length;i++){
            if(arr[i]!=arr[i+1]){
                res=arr[i];
            }
           
           }
            System.out.println(res);
           }
        }
    

