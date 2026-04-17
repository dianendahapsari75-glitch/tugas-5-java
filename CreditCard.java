public class CreditCard extends Payment {
    private String nomorKartuKredit;
    private String namaBank;
    
    public CreditCard(String idPayment, double jumlah,
                     String nomorKartuKredit, String namaBank) {
        super(idPayment, jumlah);
        this.nomorKartuKredit = nomorKartuKredit;
        this.namaBank = namaBank;
    }
    
    @Override
    public void process(int amount) {
        System.out.println("\n--- PROSES PAYMENT KARTU KREDIT ---");
        System.out.println("Bank: " + namaBank);
        System.out.println("Nomor Kartu: " + maskingNomorKartu());
        System.out.println("Memproses payment: Rp " + amount);
        System.out.println("✓ Transaksi Kartu Kredit Sukses!");
    }
    
    public void process(int amount, String cvv) {
        System.out.println("\n--- PROSES PAYMENT KARTU KREDIT ---");
        System.out.println("Bank: " + namaBank);
        System.out.println("Nomor Kartu: " + maskingNomorKartu());
        System.out.println("CVV: " + cvv);
        System.out.println("Memproses payment: Rp " + amount);
        System.out.println("✓ Transaksi Kartu Kredit Sukses!");
    }
    
    private String maskingNomorKartu() {
        return nomorKartuKredit.substring(0,4) + "-*-*-" +
               nomorKartuKredit.substring(12);
    }
    
    public String getNamaBank() {
        return namaBank;
    }
    
    public String getNomorKartuKredit() {
        return nomorKartuKredit;
    }
    
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Tipe Payment: Kartu Kredit");
        System.out.println("Bank: " + namaBank);
    }
}