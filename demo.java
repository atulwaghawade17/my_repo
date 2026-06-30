abstract class a{           //abstract class it cannot be intitanted ,absract class have both abstract method and concrete method
    abstract void show();      // abstarct method implmentaton is in child classs 
    void show1(){
        System.out.println("hello");
    }
}
abstract class b extends a{
    void show(){
        System.out.println("print");
    }
   abstract void fun();
}
class c extends b{
    void fun(){
        System.out.println("class c is fun");
    }
}
interface Innerdemo {
int add(int i,int j);
    
}
class xyz{
    int a;
    xyz(int a){
        this.a=a;
        System.out.println(a);
    }
    void sh(){
        System.out.println("in xyz class");
    }
}
class abc extends xyz{

    abc(int A){
        super(A); //defining constructor of parent class constructor in child class
        //TODO Auto-generated constructor stub
    }
    @Overrid
    void sh(){
        // calling parent class method in child class
        System.out.println("in abc class");
        super.sh();
    }
}

class demo {

    public static void main(String[] args) {
        a b1=new c();
        b c2=new c();
        xyz a1=new abc(2);
        b1.show1();
        b1.show1();
         c2.fun();
        Innerdemo id=(i,j)->i+j;//lambda expressions only used when interface having single abstract method(funtional interface)
        a1.sh();
       System.out.println(  id.add(3, 4));


        
    }
}