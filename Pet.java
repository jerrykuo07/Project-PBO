public class Pet {
    protected String nama;
    protected int gold;
    protected int tingkatKenyang;
    protected int tingkatEnergi;
    protected int tingkatKebahagiaan;
    protected int umur;

    public Pet(String nama) {
        this.nama = nama;
        this.gold = 100;
        this.tingkatKenyang = 100;
        this.tingkatEnergi = 100;
        this.tingkatKebahagiaan = 100;
        this.umur = 0;
    }

    public String getTipe() {
        return "Pet";
    }

    public void bersuara() {
        System.out.println(nama + " bersuara.");
    }

    public void makan(String namaMakanan, int nilaiKenyang) {
        this.tingkatKenyang = Math.min(100, this.tingkatKenyang + nilaiKenyang);
        System.out.printf("%s memakan %s (+%d Kenyang).\n", nama, namaMakanan, nilaiKenyang);
    }

    public void kurangiEnergiBermain(int energiDasar) {
        this.tingkatEnergi = Math.max(0, this.tingkatEnergi - energiDasar);
    }

    public void istirahat(int tambahEnergi, int kurangKenyang, int tambahHari) {
        this.tingkatEnergi = Math.min(100, this.tingkatEnergi + tambahEnergi);
        this.tingkatKenyang = Math.max(0, this.tingkatKenyang - kurangKenyang);
        this.umur += tambahHari;
    }

    public String getNama() { return nama; }
    public int getGold() { return gold; }
    public void setGold(int gold) { this.gold = gold; }
    public int getTingkatKenyang() { return tingkatKenyang; }
    public void setTingkatKenyang(int tingkatKenyang) { this.tingkatKenyang = tingkatKenyang; }
    public int getTingkatEnergi() { return tingkatEnergi; }
    public void setTingkatEnergi(int tingkatEnergi) { this.tingkatEnergi = tingkatEnergi; }
    public int getTingkatKebahagiaan() { return tingkatKebahagiaan; }
    public void setTingkatKebahagiaan(int tingkatKebahagiaan) { this.tingkatKebahagiaan = tingkatKebahagiaan; }
    public int getUmur() { return umur; }
    public void setUmur(int umur) { this.umur = umur; }
}

class Kucing extends Pet {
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

class Anjing extends Pet {
    public Anjing(String nama) {
        super(nama);
    }

    @Override
    public String getTipe() {
        return "Anjing";
    }

    @Override
    public void bersuara() {
        System.out.println(nama + ": Thank You, Guk!");
    }

    @Override
    public void makan(String namaMakanan, int nilaiKenyang) {
        int kenyangAktual = (int) Math.max(1, Math.round(nilaiKenyang * 0.6));
        System.out.printf("(Sifat Anjing: Butuh porsi besar, efek kenyang berkurang dari %d menjadi %d)\n", nilaiKenyang, kenyangAktual);
        super.makan(namaMakanan, kenyangAktual);
    }

    @Override
    public void kurangiEnergiBermain(int energiDasar) {
        int energiAktual = (int) Math.max(1, energiDasar / 2);
        this.tingkatEnergi = Math.max(0, this.tingkatEnergi - energiAktual);
        System.out.printf("(Sifat Anjing: Stamina tinggi, energi hanya berkurang %d)\n", energiAktual);
    }
}