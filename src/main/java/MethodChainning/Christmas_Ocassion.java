package MethodChainning;

public class Christmas_Ocassion {

    public static void main (String[] args){

        cakeFactory cake = new cakeFactory();

        cake.getABread().makeaCake().addtoppings().makeaCake().cakeISReady();


    }
}
