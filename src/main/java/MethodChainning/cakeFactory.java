package MethodChainning;

public class cakeFactory {


    // cakeFactory is a return type for all the method
    public cakeFactory getABread(){
        System.out.println("Get a bread for a cake");
        return this;
    }


    public cakeFactory makeaCake(){
        System.out.println("making a cake");
        return this;

    }


    public cakeFactory addtoppings(){
            System.out.println("added toppings");
            return this;
    }



    public cakeFactory cakeISReady(){
        System.out.println("cake is ready");
        return this;
    }
}
