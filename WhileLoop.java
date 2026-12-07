package javaDemo;
import java.text.DecimalFormat;
import java.util.Scanner;

public class WhileLoop {
	public static void main(String[] args) {
	
		int count = 0; 
		while (count < 3) { // count is the loop control variable, because it controls when the loop stops
		    System.out.println(count);
		    count = count + 1; // update the loop control variable to prevent infinite loops (logical error)
		    // click the Terminate button in case of infinite loops
		}
		System.out.println("final value of count: " + count);
		System.out.println("\n----------------------\n");
		
		
		// Tip: don't use floating-point values for equality in the loop condition
	    /*
		double value = 0.0;
        while (value != 1.0) { // floating-point calculations are approximate, so the condition won't be true
            value += 0.1;
            System.out.println(value);
        }
        */
		
		// A good approach to print 0.1, 0.2, ... 1.0
		DecimalFormat fmt = new DecimalFormat("0.0");
        int int_value = 0;
        while (int_value < 10) {
        	int_value += 1;
        	// System.out.println(int_value * 0.1);
        	System.out.println(fmt.format(int_value * 0.1));
        }
        System.out.println("\n----------------------\n");
        
        Scanner scanner = new Scanner(System.in);
        int students;
        System.out.print("Enter number of students (0 - 38): ");
        students = scanner.nextInt();

        while (students < 0 || students > 38) {
            System.out.println("Invalid number! Capacity is 38 seats.");
            System.out.print("Enter number of students (0 - 38): ");
            students = scanner.nextInt();
        }
        System.out.println("Valid number of students in this course: " + students);

	}
}
