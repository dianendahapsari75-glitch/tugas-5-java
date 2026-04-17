public class EWallet extends Payment {
    private String nomorHP;
    private int pinEWallet;
    
    public EWallet(String idPayment, double jumlah, String nomorHP, int pinEWallet) {
        super(idPayment, jumlah);
        this.nomorHP = nomorHP;
        this.pinEWallet = pinEWallet;
    }
    
    @Override
    public void process(int amount) {
        System.out.println("\n--- PROSES PAYMENT E-WALLET ---");
        System.out.println("Nomor HP: " + nomorHP);
        System.out.println("Memasukkan PIN E-Wallet...");
        System.out.println("Memproses payment: Rp " + amount);
        System.out.println("✓ Transaksi E-Wallet Sukses!");
    }
    
    public void inputPin(int pin) {
        if (pin == pinEWallet) {
            System.out.println("✓ PIN E-Wallet Benar!");
        } else {
            System.out.println("✗ PIN E-Wallet Salah!");
        }
    }
    
    public String getNomorHP() {
        return nomorHP;
    }
    
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Tipe Payment: E-Wallet");
        System.out.println("Nomor HP: " + nomorHP);
    }
}
