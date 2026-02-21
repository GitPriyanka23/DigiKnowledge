package OOPS_Inheritance;

public class Myself extends Father{

public static void stocks(){
    System.out.println("Stocks earned by me");
}

public static void crypto(){
    System.out.println("Crypto owned by me");
}


public static void main(String[] args){
    crypto();
    stocks();

    Land();
    //Audi();  ......not accessible as it is private

    Diamond();
    Gold();
    //BMW   ......not accessible as it is private


}

}
