public class Student extends Person {

    public Student(String name, double balance) {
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

        double total = item.getPrice() * quantity;

        if (balance < total) {
            throw new InsufficientBalanceException(
                "Student " + name
                + " has insufficient balance."
            );
        }

        balance -= total;

        System.out.println("\n--- Student Purchase ---");
        System.out.println("Student: " + name);
        System.out.println("Food Item: " + item.getName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: ₹" + total);
        System.out.println("Remaining Balance: ₹" + balance);
    }
}