package gradingsystem.gradingsystem;

import java.util.Scanner;

public class GradingSystemMultiple {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int[] gradeCount = new int[10];
            
            int studentNumber = 1;
            
            while(studentNumber <= 5) {
                System.out.println("\n--- Student " + studentNumber + " ---");
                System.out.print("Enter score out of 100: ");
                int score = input.nextInt();
                
                int grade;
                String remark;
                
                
                if(score >= 80 && score <= 100) {
                    grade = 1;
                    remark = "Distinction";
                }
                else if(score >= 75 && score <= 79) {
                    grade = 2;
                    remark = "Distinction";
                }
                else if(score >= 66 && score <= 74) {
                    grade = 3;
                    remark = "Credit";
                }
                else if(score >= 60 && score <= 65) {
                    grade = 4;
                    remark = "Credit";
                }
                else if(score >= 50 && score <= 59) {
                    grade = 5;
                    remark = "Credit";
                }
                else if(score >= 45 && score <= 49) {
                    grade = 6;
                    remark = "Credit";
                }
                else if(score >= 35 && score <= 44) {
                    grade = 7;
                    remark = "Pass";
                }
                else if(score >= 30 && score <= 34) {
                    grade = 8;
                    remark = "Pass";
                }
                else if(score >= 0 && score <= 29) {
                    grade = 9;
                    remark = "Fail";
                }
                else {
                    System.out.println("Invalid score! Please enter a score between 0 and 100.");
                    continue; // Skip to next iteration without incrementing
                }
                
                System.out.println("Score: " + score + " | Grade: " + grade + " | Remark: " + remark);
                
                
                gradeCount[grade]++;
                
                studentNumber++;
            }
            
            
            System.out.println("\n========== SUMMARY ==========");
            System.out.println("Grade Distribution for 5 Students:");
            System.out.println("----------------------------------");
            
            for(int i = 1; i <= 9; i++) {
                System.out.println("Grade " + i + ": " + gradeCount[i] + " student(s)");
            }
        }
    }
}
