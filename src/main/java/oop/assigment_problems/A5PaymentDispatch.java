package oop.assigment_problems;

class Payment {
    public void pay(double amount) {
        System.out.println("Paid (cash): Rs " + amount);
    }
}

class CardPayment extends Payment {
    public double payWithProcessingFee(double amount) {
        double totalCharged = amount * 1.02;
        System.out.println("Charged (card, incl. fee): Rs " + totalCharged);
        return totalCharged;
    }
}

public class A5PaymentDispatch {
    public static double processTransaction(Payment payment, double amount) {
        if (payment instanceof CardPayment) {
            return ((CardPayment) payment).payWithProcessingFee(amount);
        }
        payment.pay(amount);
        return amount;
    }

    public static void main(String[] args) {
        Payment[] payments = {
            new CardPayment(), new Payment(), new CardPayment(), new Payment(), new CardPayment()
        };
        double[] amounts = {100, 50, 200, 75, 120};
        double totalCollected = 0;

        for (int i = 0; i < payments.length; i++) {
            totalCollected += processTransaction(payments[i], amounts[i]);
        }

        System.out.println("Total Collected: Rs " + totalCollected);
    }
}
