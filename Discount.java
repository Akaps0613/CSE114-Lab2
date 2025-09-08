package Lab2;

import java.util.Scanner;

public class Discount {

	public static void main(String[] args) {
		int price0 = 100;
		int discount = 0;

		Scanner scanner = new Scanner(System.in);
		System.out.println("Fixed price: $100.00");
		System.out.print("Quantity: ");
		int quantity = scanner.nextInt();
		if (10 <= quantity && quantity < 20) {
			discount = 20;
		} else if (quantity < 50) {
			discount = 30;
		} else if (quantity < 100) {
			discount = 40;
		} else if (quantity >= 100) {
			discount = 50;
		}
		System.out.printf("Discount: %d%%\n", discount);
		System.out.printf("Discounted price: $%.2f", price0 - price0 * (discount / 100.0));
		System.out.printf("Discounted amount per unit: $%.2f\n", price0 * (discount / 100.0));
		System.out.printf("Total price: $%.2f * %d = $%.0f", price0 - price0 * (discount / 100.0), quantity,
				(price0 - price0 * (discount / 100.0)) * quantity);
	}

}
