package Model;

public class Anjing extends Pet {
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
