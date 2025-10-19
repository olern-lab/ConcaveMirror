package vu.concave;

import java.util.Scanner;

public class Concave {

    public static void main(String[] args) {
        // --- i) Accept object distance u and image distance v ---
        try ( // Initialize Scanner for user input
                Scanner scanner = new Scanner(System.in)) {
            // --- i) Accept object distance u and image distance v ---
            System.out.println("--- Concave Mirror Focal Length Validator ---");
            System.out.println("Mirror Formula: 1/f = 1/v + 1/u");
            System.out.println("Acceptable Focal Length Range: 21.0cm to 25.0cm");
            System.out.println("---------------------------------------------");
            double u; // Object distance
            double v; // Image distance
            // Get Object Distance (u)
            System.out.print("Enter the object distance (u) in cm: ");
            u = scanner.nextDouble();
            // **CRITICAL STEP for Concave Mirror:** // Object distance (u) is always negative for real objects
            // in standard sign conventions (Cartesian Sign Convention).
            if (u > 0) {
                u = -u;
                System.out.printf("  (Note: u has been set to %.2f cm as it must be negative for a concave mirror in the formula.)\n", u);
            } else if (u == 0) {
                System.out.println("Error: Object distance cannot be zero. Exiting.");
                scanner.close();
                return;
            }   // Get Image Distance (v)
            System.out.print("Enter the image distance (v) in cm (positive for real image): ");
            v = scanner.nextDouble();
            if (v == 0) {
                System.out.println("Error: Image distance cannot be zero. Exiting.");
                scanner.close();
                return;
            }   // Check for denominator zero (u + v = 0) which implies 1/u + 1/v = 0.
            // This is only possible if u = -v, which is physically impossible
            // for real images/objects (u is negative, v is positive for real images).
            // However, we check for it just in case of unusual user input.
            if (u + v == 0) {
                System.out.println("Error: The sum of 1/v + 1/u is zero (u = -v), leading to infinite focal length. Cannot calculate.");
                scanner.close();
                return;
            }   // --- ii) Calculates the focal length f using the mirror formula ---
            
            // The mirror formula 1/f = 1/v + 1/u can be rearranged as:
            // 1/f = (u + v) / (u * v)
            // f = (u * v) / (u + v)
            
            double focalLength = (u * v) / (u + v);
            // Define the acceptable range boundaries
            final double MIN_FOCAL_LENGTH = 21.0;
            final double MAX_FOCAL_LENGTH = 25.0;
            // --- iii) Displays the focal length and verifies acceptability ---
            
            // Format the focal length output to two decimal places
            System.out.println("\n--- Calculation Results ---");
            System.out.printf("Object Distance (u): %.2f cm\n", u);
            System.out.printf("Image Distance (v): %.2f cm\n", v);
            System.out.printf("Calculated Focal Length (f): %.2f cm\n", focalLength);
            // Check if the focal length is within the acceptable range (21.0cm to 25.0cm inclusive)
            boolean isAcceptable = focalLength >= MIN_FOCAL_LENGTH && focalLength <= MAX_FOCAL_LENGTH;
            System.out.println("\n--- Verification ---");
            System.out.printf("Target Range: [%.1f cm, %.1f cm]\n", MIN_FOCAL_LENGTH, MAX_FOCAL_LENGTH);
            if (isAcceptable) {
                System.out.println("Result: The mirror is **ACCEPTABLE** for the WAKISHA MOCK Exams.");
            } else {
                System.out.println("Result: The mirror is **NOT ACCEPTABLE** for the WAKISHA MOCK Exams.");
            }   System.out.println("--------------------\n");
            // Close the scanner
        }
    }
}
