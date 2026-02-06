import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        //Declare Variables
        Scanner input = new Scanner(System.in);
        //Ask Item Price
        System.out.println("Enter the price of the item: $");
        double itemPrice = input.nextDouble();
        double shippingTax = 0.02;
        double shippingCost;

        //if statements

        if (itemPrice >= 100)
        {
            shippingCost = 0;
        } else {
            shippingCost = itemPrice *0.02;
        }

        double totalPrice = shippingCost + itemPrice;

        System.out.println("Shipping Cost: $" + shippingCost);
        System.out.println("Total Price: $" + totalPrice);
    }
}
