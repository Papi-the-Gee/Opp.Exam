package telecombilling.telecombilling;

public class TelecomBilling {
    public static void main(String[] args) {
        
        
        double airtimeLoaded = 10000; 
        
        
        double taxRate = 0.10;
        double taxCharge = airtimeLoaded * taxRate;
        
        
        double balanceAfterTax = airtimeLoaded - taxCharge;
        
        System.out.println("Airtime loaded: UGX " + airtimeLoaded);
        System.out.println("Tax (10%): UGX " + taxCharge);
        System.out.println("Balance after tax: UGX " + balanceAfterTax);
        
        
        int callDuration = 5; 
        int callDurationSeconds = callDuration * 60; 
        double chargePerSecond = 200; 
        
        
        double totalCallCost = callDurationSeconds * chargePerSecond;
        
        System.out.println("\nCall duration: " + callDuration + " minutes (" + callDurationSeconds + " seconds)");
        System.out.println("Charge per second: UGX " + chargePerSecond);
        System.out.println("Total call cost: UGX " + totalCallCost);
        
        
        double finalBalance = balanceAfterTax - totalCallCost;
        
        System.out.println("\n========== FINAL RESULT ==========");
        
        if(finalBalance >= 0) {
            System.out.println("Your remaining balance is: UGX " + finalBalance);
        }
        else {
            System.out.println("Insufficient balance! You need UGX " + Math.abs(finalBalance) + " more.");
            System.out.println("Your balance is: UGX 0");
        }
    }
}



