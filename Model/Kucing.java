package Model;

public class Kucing extends Pet {
    public Kucing(String nama) {
        super(nama);
    }

    @Override
    public String getTipe() {
        return "Kucing";
    }

    @Override
    public void bersuara() {
        System.out.println(nama + ": Thank You, Nyaw!");
    }

    @Override
    public void makan(String namaMakanan, int nilaiKenyang) {
        if (namaMakanan.equalsIgnoreCase("Susu")) {
            nilaiKenyang += 10;
            this.tingkatKebahagiaan = Math.min(100, this.tingkatKebahagiaan + 10);
            System.out.println("Bonus Kucing! Sangat suka susu (+10 Kenyang & +10 Bahagia).");
        }
        super.makan(namaMakanan, nilaiKenyang);
    }

    @Override
    public void kurangiEnergiBermain(int energiDasar) {
        int energiAktual = (int) Math.ceil(energiDasar * 1.5);
        this.tingkatEnergi = Math.max(0, this.tingkatEnergi - energiAktual);
        System.out.printf("(Sifat Kucing: Mudah lelah, energi berkurang %d)\n", energiAktual);
    }

    @Override
    public void istirahat(int tambahEnergi, int kurangKenyang, int tambahHari) {
        int energiPulih = (int) (tambahEnergi * 1.5);
        super.istirahat(energiPulih, kurangKenyang, tambahHari);
        System.out.printf("(Sifat Kucing: Tidur nyenyak, energi pulih +%d)\n", energiPulih);
    }
}
