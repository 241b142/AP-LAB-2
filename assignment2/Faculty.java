public class Faculty extends Person {

    public Faculty(String name, double balance) {
        super(name, balance);
    }

    @Override
    public void purchase(FoodItem item, int quantity)
            throws InsufficientBalanceException,
                   InvalidQuantityException,
                   InvalidFoodItemException {

        if (item == null || item.getPrice() <= 0) {
            throw new InvalidFoodItemException(
                "Invalid food item."
            );
        }

        if (quantity <= 0) {
            throw new InvalidQuantityException(
                "Quantity must be greater than zero."
            );
        }

        double normalTotal = item.getPrice() * quantity;
        double discount = normalTotal * 0.10;
        double finalTotal = normalTotal - discount;

        if (balance < finalTotal) {
            throw new InsufficientBalanceException(
                "Faculty " + name
                + " has insufficient balance."
            );
        }

        balance -= finalTotal;

        System.out.println("\n--- Faculty Purchase ---");
        System.out.println("Faculty: " + name);
        System.out.println("Food Item: " + item.getName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Normal Bill: ₹" + normalTotal);
        System.out.println("Discount (10%): ₹" + discount);
        System.out.println("Final Bill: ₹" + finalTotal);
        System.out.println("Remaining Balance: ₹" + balance);
    }
}