package RealTimeExampleAbstraction;

public class Desktop_MobileRecharge implements MobileRechargeInterface{


    @Override
    public void openAmazon() {
        System.out.println("Opening Amazon app on Desktop");
    }

    @Override
    public void clickOnAmazonPay() {
        System.out.println("click on Amazon pay on Desktop");
    }

    @Override
    public void clickonMobilerecharge() {
        System.out.println("clciking on mobile recharge on Desktop");
    }

    @Override
    public void verifyTitle() {
        System.out.println("Verifying title on Desktop for mobile recharge");
    }
}
