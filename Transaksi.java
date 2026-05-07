import java.util.ArrayList;

public class Transaksi {
    private ArrayList<DetailTransaksi> daftar = new ArrayList<>();

    public void tambahBuku(Buku buku, int jumlah) {
        daftar.add(new DetailTransaksi(buku, jumlah));
    }

    public void tampilkanTransaksi() {
        for (DetailTransaksi dt : daftar) {
            dt.tampilkan();
        }
    }

    public double hitungSubtotal() {
        double total = 0;
        for (DetailTransaksi dt : daftar) {
            total += dt.getSubtotal();
        }
        return total;
    }


    public double hitungTotal() {
        return hitungSubtotal();
    }
}