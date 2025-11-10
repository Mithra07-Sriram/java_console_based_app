// AbstractionSimple.java

abstract class FoodOrder {
    abstract void deliver(); // abstract method

    void orderPlaced() {
        System.out.println("Order placed successfully!");
    }
}

class SwiggyOrder extends FoodOrder {
    void deliver() {
        System.out.println("Food delivered by Swiggy partner.");
    }
}

public class abstraction {
    public static void main(String[] args) {
        FoodOrder order = new SwiggyOrder();
        order.orderPlaced();
        order.deliver();
    }
}
