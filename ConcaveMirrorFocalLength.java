package concavemirrorfocallength.concavemirrorfocallength;

import java.util.Scanner;

public class ConcaveMirrorFocalLength {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("===== CONCAVE MIRROR FOCAL LENGTH CALCULATOR =====");
            System.out.println("For WAKISHA MOCK Exams - Physics Practical\n");

            System.out.print("Enter object distance u (in cm, positive value): ");
            double u_input = input.nextDouble();
            
            
            double u = -u_input;
            
            System.out.print("Enter image distance v (in cm, positive for real image): ");
            double v = input.nextDouble();
            
            System.out.println("\n--- Input Values ---");
            System.out.println("Object distance (u): " + u + " cm");
            System.out.println("Image distance (v): " + v + " cm");
            
           
            
            double focal_length = (v * u) / (v + u);
            
            System.out.println("\n--- Calculation ---");
            System.out.println("Using Mirror Formula: 1/f = 1/v + 1/u");
            System.out.println("Calculated Focal Length (f): " + String.format("%.2f", focal_length) + " cm");
            
           
            double minRange = 21.0;
            double maxRange = 25.0;
            
            
            double f_absolute = Math.abs(focal_length);
            
            System.out.println("\n--- Verification ---");
            System.out.println("Acceptable range: " + minRange + " cm to " + maxRange + " cm");
            
            if(f_absolute >= minRange && f_absolute <= maxRange) {
                System.out.println("\n*** RESULT: ACCEPTABLE ***");
                System.out.println("The mirror's focal length (" + String.format("%.2f", f_absolute) + " cm) falls within the acceptable range.");
                System.out.println("This mirror is suitable for the WAKISHA MOCK Exam.");
            }
            else {
                System.out.println("\n*** RESULT: NOT ACCEPTABLE ***");
                System.out.println("The mirror's focal length (" + String.format("%.2f", f_absolute) + " cm) is OUTSIDE the acceptable range.");
                System.out.println("This mirror is NOT suitable for the WAKISHA MOCK Exam.");
                
                if(f_absolute < minRange) {
                    System.out.println("Reason: Focal length is too short.");
                }
                else {
                    System.out.println("Reason: Focal length is too long.");
                }
            }
        }
    }
}

