package investmentcalculator.investmentcalculator;

import java.util.Scanner;

public class InvestmentCalculatorWhile {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double interestRate = 0.05;
            
            System.out.print("How many teachers are in the SACCO? ");
            int numberOfTeachers = input.nextInt();
            
            int i = 1; 
            

            while (i <= numberOfTeachers) {
                System.out.println("\n--- Teacher " + i + " ---");
                System.out.print("Enter principal amount (money deposited): ");
                double principal = input.nextDouble();
                
                System.out.print("Enter time period (in years): ");
                int time = input.nextInt();
                
               
                double amount = principal * Math.pow((1 + interestRate), time);
                
                System.out.println("After " + time + " years, your investment will be: UGX " + amount);
                
                i++;
            }
        } 
    }
}
