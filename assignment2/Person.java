public class Person {
    protected String name;
    protected double balance;

    public Person(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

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
                "Insufficient balance. Required: ₹" + total
                + ", Available: ₹" + balance
            );
        }

        balance -= total;

        System.out.println(name + " purchased "
                + quantity + " " + item.getName());

        System.out.println("Total Bill: ₹" + total);
        System.out.println("Remaining Balance: ₹" + balance);
    }
}