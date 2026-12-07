package javaDemo;
public class WhileScope {
	public static void main(String[] args) {
		int orderNumber = 1;
		double discount = 0;
		// double discount;
		
        while (orderNumber <= 5) {
            // double discount = 0.2 - (orderNumber-1) * 0.02;
            discount = 0.2 - (orderNumber-1) * 0.02;
            System.out.println("Processing Order #: " + orderNumber);
            System.out.println("Discount: $" + discount);
            orderNumber++;
        }

        System.out.println("Last Discount: " + discount); 
        // if discount is declared outside of { } but initialized inside, it isn't guaranteed to be initialized before it is used
        // if discount is declared inside { }, it only exists inside those braces and cannot be used outside
        // discount should be declared and initialized outside of { } before the while loop
               
	}
}
