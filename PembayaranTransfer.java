public class PembayaranTransfer extends Pembayaran {
    @Override
    public void bayar(double total) {
        double uang = 500.000; // contoh uang dibayar

        System.out.println("Total bayar: " + total);
        System.out.println("Uang bayar: " + uang);

        if (uang >= total) {
            System.out.println("Kembalian: " + (uang - total));
            System.out.println("Pembayaran berhasil!");
        } else {
            System.out.println("Uang tidak cukup!");
        }
    }
}