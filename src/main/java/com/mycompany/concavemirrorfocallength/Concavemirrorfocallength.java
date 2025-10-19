/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.concavemirrorfocallength;

/**
 *
 * @author mmuka
 */
    import java.util.Scanner;

public class ConcaveMirrorFocalLength {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Accept object distance u and image distance v from the user
        System.out.print("Enter the object distance u (in cm): ");
        double u = scanner.nextDouble();
        u = -Math.abs(u); // Ensure u is negative for concave mirror

        System.out.print("Enter the image distance v (in cm): ");
        double v = scanner.nextDouble(); // v is positive for real images

        // Calculate focal length using mirror formula: 1/f = 1/v + 1/u
        double reciprocalF = (1.0 / v) + (1.0 / u);
        double f = 1.0 / reciprocalF;

        // Display the focal length
        System.out.printf("Calculated focal length: %.2f cm%n", f);

        // Check if focal length is within acceptable range
        if (f >= 21.0 && f <= 25.0) {
            System.out.println("The mirror is acceptable.");
        } else {
            System.out.println("The mirror is NOT acceptable.");
        }

        scanner.close();
    }
}


    
       
    

