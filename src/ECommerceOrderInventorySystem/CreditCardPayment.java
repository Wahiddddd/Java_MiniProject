package ECommerceOrderInventorySystem;

public class CreditCardPayment implements PaymentMethod {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Membayar dengan kartu kredit (" + cardNumber + "): " + amount);
    }
}