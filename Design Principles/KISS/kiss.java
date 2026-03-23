// Keep it Simple, Stupid (KISS) Principle

// Importance of Simplicity in Design & Implementation

// Its hard to draw a line between scalable/maintainable code V/S over-complicated code

// Bad Code

public class FactorialCalculator {
    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        }

        int fact = 1;
        for (int i = 1; i <= n; i ++) {
            int temp = 1;
            for (int j = 1; j <= i; j ++) {
                temp *= j;
            }

            fact = temp;
        }
        return fact;
    }
}

// KISS-Compliant Code: simple, clear & efficient

public class FactorialCalculator {
    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        }

        int fact = 1;
        for (int i = 1; i <= n; i ++) {
            fact *= i;
        }
        return fact;
    }
}




// Bad Code
public class OrderProcessor {
    public static double processOrder(Item[] order, double taxRate) {
        doube total = 0;
        for (Item item: order) {
            total += (item.price * item.quantity);
        }
        total += (total * taxRate);
        return total;
    }
}



// KISS-Compliant Code: Breaking down the logic into reusable methods
class Item {
    double price;
    int quantity;
    Item (double price, int quantity) {
        this.price = price;
        this.quantity = quantity;
    }
}

public class OrderProcessor {
    public static double calculateSubTotal(Item[] order) {
        double subTotal = 0;
        for (Item item : order) {
            subTotal += (item.price * item.quantity);
        }
        return subTotal;
    }

    public static double calculateTotal(double subTotal, double taxRate) {
        return subTotal + subTotal * taxRate;
    }

    public static void main(String[] args) {
        Item[] order = {
            new Item(100, 2),
            new Item(50, 3)
        };

        double taxRate = 0.1 // 10% tax
        double subTotal = calculateSubTotal(order);
        double total = calculateTotal(subTotal, taxRate);
    }
}