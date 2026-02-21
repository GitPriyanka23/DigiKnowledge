package OOPS_Inheritance;

public class Father extends Grandfather{

    public static void Land(){
        System.out.println("Land of Father");
    }


    private static void Audi(){
        System.out.println("Audi car of father");
    }

    public static void main(String[] args){
       Land();
       Audi();

       Diamond();
       Gold();
       //BMW - not accessible as it is private
    }

}
