// Strategy Design Pattern
// different strategy for same problem
// eg) Payments -> Credit Card, PayPal, Crypto, etc.

// Bad Code (violates Open/Closed Principle)
public class PaymentProcessor {
    public void processPayment(String paymentMethod) {
        if (paymentMethod.equals("CreditCard")) {
            System.out.println("Processing credit card payment...");
        } else if (paymentMethod.equals("PayPal")) {
            System.out.println("Processing Paypal payment...");
        } else if (paymentMethod.equals("Crypto")) {
            System.out.println("Processing crypto payment...");
        } else if (paymentMethod.equals("Stripe")) {
            System.out.println("Processing Stripe payment...");
        } else {
            System.out.println("Payment Method not Supported!");
        } 
    }
}

// Slightly Better Code (using Interface)
// issue -> still checking payment method using if-else block
public interface PaymentMethod {
    void processPayment();
}

public class CreditCardPayment implements PaymentMethod {
    public void processPayment() {
        System.out.println("Processing credit card payment...");
    }
}

public class PaypalPayment implements PaymentMethod {
    public void processPayment() {
        System.out.println("Processing Paypal payment...");
    }
}

public class CryptoPayment implements PaymentMethod {
    public void processPayment() {
        System.out.println("Processing crypto payment...");
    }
}

public class StripePayment implements PaymentMethod {
    public void processPayment() {
        System.out.println("Processing Stripe payment...");
    }
}

public class PaymentProcessor {
    public void processPayment(String paymentMethod) {
        if (paymentMethod.equals("CreditCard")) {
            CreditCardPayment creditCard = new CreditCardPayment();
            creditCard.processPayment();
        } else if (paymentMethod.equals("PayPal")) {
            PaypalPayment paypal = new CreditCardPayment();
            paypal.processPayment();
        } else if (paymentMethod.equals("Crypto")) {
            CryptoPayment crypto = new CreditCardPayment();
            crypto.processPayment();
        } else if (paymentMethod.equals("Stripe")) {
            StripePayment stripe = new CreditCardPayment();
            stripe.processPayment();
        } else {
            System.out.println("Payment Method not Supported!");
        } 
    }
}




// Good Code using Strategy Design Pattern
public interface PaymentStrategy {
    void processPayment();
}

public class CreditCardPayment implements PaymentStrategy {
    public void processPayment() {
        System.out.println("Processing credit card payment...");
    }
}

public class PaypalPayment implements PaymentStrategy {
    public void processPayment() {
        System.out.println("Processing Paypal payment...");
    }
}

public class CryptoPayment implements PaymentStrategy {
    public void processPayment() {
        System.out.println("Processing crypto payment...");
    }
}

public class StripePayment implements PaymentStrategy {
    public void processPayment() {
        System.out.println("Processing Stripe payment...");
    }
}

public class PaymentProcessor {
    private PaymentStrategy paymentStrategy;

    public PaymentProcessor(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void processPayment() {
        paymentStrategy.processPayment();
    }

    // Dynamically change payment strategy at runtime
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
}

public class Main {
    public static void main(String[] args) {
        PaymentStrategy creditCard = new CreditCardPayment();
        PaymentStrategy paypal = new PaypalPayment();
        PaymentStrategy crypto = new CryptoPayment();
        PaymentStrategy stripe = new StripePayment();

        PaymentProcessor processor = new PaymentProcessor(creditCard);
        processor.processPayment();

        processor.setPaymentStrategy(paypal);
        processor.processPayment();
    }
}
