 interface shape {
    void show();
default int getarea(int a,int b) {
    return a*b;
}

    
}
 interface angle {

    void show1();
}
class square implements shape,angle{
   public void show(){
        System.out.println("this is square");
    }
    public void show1(){
        System.out.println("angle of square is 90");
    }
}
class rectanagle implements shape{
    public void show(){
        System.out.println("this is a recatangle");
    }
}



public class inter {

    public static void main(String[] args) {
        square box=new square();
        shape box1=new rectanagle();
        box.show();
        box1.show();
        box.show1();
       System.out.println( box.getarea(3, 06)+
        box1.getarea(5,06));
    }
}