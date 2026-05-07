//NAMA:PRAMA 
public class Main {
    public static void main(String[] args) {

       
        Buku b1 = new Buku("buku mapel", 30.000);
        Buku b2 = new Buku("Buku Komik", 50.000);
        Buku b3 = new Buku("Buku dongeng", 35.000);

        
        Transaksi transaksi = new Transaksi();
        transaksi.tambahBuku(b1, 1);
        transaksi.tambahBuku(b2, 2);
        transaksi.tambahBuku(b3, 3);

        
        System.out.println("TOTAL PEMBELIAN ");
        transaksi.tampilkanTransaksi();

       
        System.out.println("Subtotal : " + transaksi.hitungSubtotal());
      

        double total = transaksi.hitungTotal();
        System.out.println("Total    : " + total);

        

      
        Pembayaran bayar = new PembayaranTransfer();
        bayar.bayar(total);
    }
}