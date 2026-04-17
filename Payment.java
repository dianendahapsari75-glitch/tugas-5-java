public class Payment {
    protected String idPayment;
    protected double jumlah;
    
    // Constructor
    public Payment(String idPayment, double jumlah) {
        this.idPayment = idPayment;
        this.jumlah = jumlah;
    }
    
    // Method biasa (akan di-Override)
    public void process(int amount) {
        System.out.println("Memproses payment umum: Rp " + amount);
    }
    
    // Method Overloading
    public void process(int amount, String promoCode) {
        System.out.println("Memproses payment: Rp " + amount +
                          " dengan diskon kode [" + promoCode + "]");
    }
    
    public String getIdPayment() {
        return idPayment;
    }
    
    public double getJumlah() {
        return jumlah;
    }
    
    public void tampilkanInfo() {
        System.out.println("ID Payment: " + idPayment);
        System.out.println("Jumlah: Rp " + jumlah);
    }
}
