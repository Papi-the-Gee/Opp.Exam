package babyfeedingschedule.babyfeedingschedule;
public class BabyFeedingSchedule {
    public static void main(String[] args) {
        

        double porridgeLeft = 2.0; 
        double milkLeft = 2.0; 
        

        double cupSize = 0.5; 
        
        
        double halfCup = cupSize / 2; 
        double fullCup = cupSize; 
        
        
        int porridgeInterval = 45; 
        int milkInterval = 30; 
        
        
        int totalTime = 0;
        
        
        while(porridgeLeft > 0 || milkLeft > 0) {
            
            
            if(porridgeLeft > 0) {
                if(porridgeLeft >= halfCup) {
                    porridgeLeft = porridgeLeft - halfCup;
                    totalTime = totalTime + porridgeInterval;
                    System.out.println("Fed " + halfCup + "L porridge. Time: " + totalTime + " minutes. Porridge left: " + porridgeLeft + "L");
                }
                else {
                    
                    System.out.println("Fed remaining " + porridgeLeft + "L porridge.");
                    porridgeLeft = 0;
                    totalTime = totalTime + porridgeInterval;
                }
            }

            if(milkLeft > 0) {
                if(milkLeft >= fullCup) {
                    milkLeft = milkLeft - fullCup;
                    totalTime = totalTime + milkInterval;
                    System.out.println("Fed " + fullCup + "L milk. Time: " + totalTime + " minutes. Milk left: " + milkLeft + "L");
                }
                else {
                    
                    System.out.println("Fed remaining " + milkLeft + "L milk.");
                    milkLeft = 0;
                    totalTime = totalTime + milkInterval;
                }
            }
        }

        System.out.println("\n========== RESULT ==========");
        System.out.println("Total time to finish both porridge and milk: " + totalTime + " minutes");
        System.out.println("Which is " + (totalTime / 60) + " hours and " + (totalTime % 60) + " minutes");
    }
}
