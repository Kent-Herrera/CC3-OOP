public class MainApp {

    public static void main(String[] args) {

        FoodItem food = new FoodItem(150.00);
        Order order = new Order(101, food);
        Customer customer = new Customer("Ayesha");

        customer.placeOrder(order);

        System.out.println(
            customer.identify() + "\n" +
            order.identify() + "\n" +
            food.identify() + "\n" +
            "Total Order Price: " + order.calculateTotal()
        );
    }
}
