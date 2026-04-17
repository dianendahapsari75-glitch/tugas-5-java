import java.util.ArrayList;

public class MainGateway {
    public static void main(String[] args) {

        ArrayList<Payment> daftarPayment = new ArrayList<>();

        EWallet ewallet = new EWallet("P001", 150000, "081234567890", 1234);
        CreditCard creditCard = new CreditCard("P002", 250000,
                "1234567890123456", "BCA");

        daftarPayment.add(ewallet);
        daftarPayment.add(creditCard);

        for (int i = 0; i < daftarPayment.size(); i++) {
            Payment payment = daftarPayment.get(i);

            payment.tampilkanInfo();
            payment.process(100000);
        }
    }
}