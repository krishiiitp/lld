// YAGNI: You Aren't Gonna Need It (its closely related to KISS)

// Again there is a very thin line between 'Not Thinking About Future' V/S 'Thinking Too Much About Future'

// Goal: PaymentProcessor class that supports only debit & credit card payments

// Bad Code
class PaymentProcessor {
    private String paymentMethod;

    public PaymentProcessor(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void processPayment(double amount) {
        if (paymentMethod.equalsIgnoreCase("CreditCard")) {

        } else if (paymentMethod.equalsIgnoreCase("DebitCard")) {

        } else if (paymentMethod.equalsIgnoreCase("PayPal")) {

        } else if (paymentMethod.equalsIgnoreCase("Crypto")) {

        } else {
            System.out.println("Payment Method not Supported!")
        }
    }
}

public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor("CreditCard");
        processor.processPayment(100);
        PaymentProcessor invalidProcessor = new PaymentProcessor("PayPal");
        invalidProcessor.processPayment(50);
    }
}




// Good Code