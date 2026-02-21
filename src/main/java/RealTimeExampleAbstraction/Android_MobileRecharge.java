package RealTimeExampleAbstraction;

public class Android_MobileRecharge implements MobileRechargeInterface {

    public void openAmazon() {
        System.out.println("Opening Amazon app on Android");
    }

    @Override
    public void clickOnAmazonPay() {
        System.out.println("click on Amazon pay on Android");
    }

    @Override
    public void clickonMobilerecharge() {
        System.out.println("clciking on mobile recharge on Android");
    }

    @Override
    public void verifyTitle() {
        System.out.println("Verifying title on Android for mobile recharge");
    }


}
