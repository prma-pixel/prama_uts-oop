public class DetailTransaksi {
    private Buku buku;
    private int jumlah;

    public DetailTransaksi(Buku buku, int jumlah) {
        this.buku = buku;
        this.jumlah = jumlah;
    }

    public double getSubtotal() {
        return buku.getHarga() * jumlah;
    }

    public void tampilkan() {
        System.out.println(buku.getNama() + " x" + jumlah +
                " = " + getSubtotal());
    }
}