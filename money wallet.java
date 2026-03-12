class DompetSederhana {
    private String pemilik;
    private int saldo;

    public DompetSederhana(String nama, int setoranAwal) {
        this.pemilik = nama;

        if (setoranAwal < 0) {
            this.saldo = 0;
            System.out.println("Peringatan: Saldo awal tidak boleh negatif. Diset menjadi 0.");
        } else {
            this.saldo = setoranAwal;
        }
    }

    public String lihatSaldo() {
        return "IDR " + String.format("%,d", saldo).replace(',', '.');
    }

    public boolean setor(int jumlah) {
        if (jumlah > 0) {
            saldo += jumlah;
            return true;
        }
        return false;
    }

    public boolean tarik(int jumlah) {
        if (jumlah > 0 && jumlah <= saldo) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        DompetSederhana dompetSaya = new DompetSederhana("Silfina", 100000);

        System.out.println("Saldo Awal: " + dompetSaya.lihatSaldo());

        dompetSaya.setor(20000);
        System.out.println("Setelah setor : " + dompetSaya.lihatSaldo());

        if (!dompetSaya.tarik(150000)) {
            System.out.println("Transaksi Gagal: Saldo tidak mencukupi!");
        }
    }
}