package Model;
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