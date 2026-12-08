package Util;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

import Model.Pet;

public class Function {

    public static void hitungMakan(Pet pet) {
        String lapar = "";
        if (pet.getTingkatKenyang() > 80) lapar = "Sangat Kenyang";
        else if (pet.getTingkatKenyang() > 60) lapar = "Kenyang";
        else if (pet.getTingkatKenyang() > 40) lapar = "Mulai Lapar";
        else if (pet.getTingkatKenyang() > 20) lapar = "Lapar";
        else if (pet.getTingkatKenyang() > 0) lapar = "Sangat Lapar";
        else lapar = "Kelaparan Kritis";

        System.out.printf(printTab() + ": %d (%s)\n", "Tingkat Kelaparan", pet.getTingkatKenyang(), lapar);
    }

    public static void hitungEnergi(Pet pet) {
        String energi = "";
        if (pet.getTingkatEnergi() > 80) energi = "Sangat Bertenaga";
        else if (pet.getTingkatEnergi() > 60) energi = "Bertenaga";
        else if (pet.getTingkatEnergi() > 40) energi = "Cukup";
        else if (pet.getTingkatEnergi() > 20) energi = "Lelah";
        else if (pet.getTingkatEnergi() > 0) energi = "Sangat Lelah";
        else energi = "Tidak Bersemangat";

        System.out.printf(printTab() + ": %d (%s)\n", "Tingkat Energi", pet.getTingkatEnergi(), energi);
    }

    public static void hitungKebahagiaan(Pet pet) {
        String bahagia = "";
        if (pet.getTingkatKebahagiaan() > 80) bahagia = "Sangat Bahagia";
        else if (pet.getTingkatKebahagiaan() > 60) bahagia = "Bahagia";
        else if (pet.getTingkatKebahagiaan() > 40) bahagia = "Biasa";
        else if (pet.getTingkatKebahagiaan() > 20) bahagia = "Sedih";
        else if (pet.getTingkatKebahagiaan() > 0) bahagia = "Sangat Sedih";
        else bahagia = "Depresi Berat";

        System.out.printf(printTab() + ": %d (%s)\n", "Tingkat Kebahagiaan", pet.getTingkatKebahagiaan(), bahagia);
    }

    public static void hitungUmur(Pet pet) {
        String kategoriUmur = "";
        if (pet.getUmur() > 50) kategoriUmur = "Sangat Tua";
        else if (pet.getUmur() > 30) kategoriUmur = "Lansia";
        else if (pet.getUmur() > 14) kategoriUmur = "Dewasa";
        else if (pet.getUmur() > 7) kategoriUmur = "Remaja";
        else if (pet.getUmur() > 2) kategoriUmur = "Anak-anak";
        else kategoriUmur = "Bayi";

        System.out.printf(printTab() + ": %d hari (%s)\n", "Kategori Umur", pet.getUmur(), kategoriUmur);
    }

    public static void menuBermain(Scanner input, Pet pet) {
        Random rand = new Random();
        boolean inMenuBermain = true;

        while (inMenuBermain) {
            try {
                System.out.println("\n=== MENU BERMAIN ===");
                System.out.printf("Status Saat Ini -> Energi: %d/100 | Kenyang: %d/100\n", pet.getTingkatEnergi(), pet.getTingkatKenyang());
                System.out.println("1. Tebak Angka (Energi Dasar -10 | Kenyang -10)");
                System.out.println("2. Batu Gunting Kertas (Energi Dasar -15 | Kenyang -15)");
                System.out.println("3. Kuis Matematika (Energi Dasar -20 | Kenyang -20)");
                System.out.println("0. Kembali ke Menu Utama");
                System.out.print("Pilih Game: ");
                int pilihan = input.nextInt();

                if (pilihan == 0) {
                    inMenuBermain = false;
                    break;
                }

                if (pilihan < 1 || pilihan > 3) {
                    throw new Exception("Pilihan game tidak ada.");
                }

                int butuhEnergi = (pilihan == 1) ? 10 : (pilihan == 2) ? 15 : 20;
                int butuhKenyang = (pilihan == 1) ? 10 : (pilihan == 2) ? 15 : 20;

                if (pet.getTingkatEnergi() < butuhEnergi || pet.getTingkatKenyang() < butuhKenyang) {
                    System.out.println("\nHewan terlalu lelah atau lapar untuk bermain! Beri makan atau istirahatkan dulu.");
                    continue;
                }

                switch (pilihan) {
                    case 1:
                        int angkaRahasia = rand.nextInt(5) + 1;
                        System.out.print("\nTebak angka dadu (1-5): ");
                        int tebakan = input.nextInt();

                        if (tebakan < 1 || tebakan > 5) {
                            throw new Exception("Harap Pilih Input yang valid!");
                        }

                        pet.kurangiEnergiBermain(butuhEnergi);
                        pet.setTingkatKenyang(Math.max(0, pet.getTingkatKenyang() - butuhKenyang));

                        if (tebakan == angkaRahasia) {
                            pet.setGold(pet.getGold() + 20);
                            pet.setTingkatKebahagiaan(Math.min(100, pet.getTingkatKebahagiaan() + 15));
                            System.out.println("Tebakan BENAR! Angkanya: " + angkaRahasia);
                            System.out.println("Mendapatkan +20 Gold & +15 Kebahagiaan!");
                        } else {
                            pet.setGold(pet.getGold() + 5);
                            System.out.println("Tebakan SALAH! Angka yang benar adalah: " + angkaRahasia);
                            System.out.println("Tetap dapat hiburan +5 Gold!");
                        }
                        break;

                    case 2:
                        String[] opsi = {"Batu", "Gunting", "Kertas"};
                        System.out.println("\nPilih: 1. Batu | 2. Gunting | 3. Kertas");
                        System.out.print("Pilihanmu: ");
                        int pPemain = input.nextInt() - 1;

                        if (pPemain < 0 || pPemain > 2) {
                            throw new Exception("Pilihan tidak valid!");
                        }

                        int pBot = rand.nextInt(3);
                        pet.kurangiEnergiBermain(butuhEnergi);
                        pet.setTingkatKenyang(Math.max(0, pet.getTingkatKenyang() - butuhKenyang));

                        System.out.printf("Kamu: %s vs Pet: %s\n", opsi[pPemain], opsi[pBot]);

                        if (pPemain == pBot) {
                            pet.setGold(pet.getGold() + 10);
                            System.out.println("Hasil Seri! Mendapatkan +10 Gold.");
                        } else if ((pPemain == 0 && pBot == 1) || (pPemain == 1 && pBot == 2) || (pPemain == 2 && pBot == 0)) {
                            pet.setGold(pet.getGold() + 30);
                            pet.setTingkatKebahagiaan(Math.min(100, pet.getTingkatKebahagiaan() + 20));
                            System.out.println("Kamu MENANG! Mendapatkan +30 Gold & +20 Kebahagiaan!");
                        } else {
                            System.out.println("Kamu KALAH! Tidak dapat gold.");
                        }
                        break;

                    case 3:
                        int a = rand.nextInt(15) + 1;
                        int b = rand.nextInt(15) + 1;
                        int jawabanBener = a + b;

                        System.out.printf("\nBerapa hasil dari %d + %d? ", a, b);
                        int jawabPemain = input.nextInt();

                        pet.kurangiEnergiBermain(butuhEnergi);
                        pet.setTingkatKenyang(Math.max(0, pet.getTingkatKenyang() - butuhKenyang));

                        if (jawabPemain == jawabanBener) {
                            pet.setGold(pet.getGold() + 50);
                            pet.setTingkatKebahagiaan(Math.min(100, pet.getTingkatKebahagiaan() + 25));
                            System.out.println("Jawaban TEPAT! Mendapatkan +50 Gold & +25 Kebahagiaan!");
                        } else {
                            System.out.println("Jawaban SALAH! Hasil yang benar adalah " + jawabanBener);
                        }
                        break;
                }

                System.out.printf("Status Sekarang -> Gold: %d | Energi: %d | Kenyang: %d | Bahagia: %d\n",
                    pet.getGold(), pet.getTingkatEnergi(), pet.getTingkatKenyang(), pet.getTingkatKebahagiaan());

                while (true) {
                    try {
                        System.out.print("\nMau bermain lagi? (1. Ya / 0. Kembali ke Menu Utama): ");
                        int lagi = input.nextInt();
                        if (lagi == 0) {
                            inMenuBermain = false;
                            break;
                        } else if (lagi == 1) {
                            break;
                        } else {
                            throw new Exception("Pilihan hanya 1 (Ya) atau 0 (Tidak)!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Input Salah! Harap masukan angka.");
                        input.nextLine();
                    } catch (Exception e) {
                        System.out.println("Input Salah! " + e.getMessage());
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Input Salah! Harap masukan angka.");
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Input Salah! " + e.getMessage());
            }
        }
    }

    public static void menuIstirahat(Scanner input, Pet pet) {
        boolean inMenuIstirahat = true;

        while (inMenuIstirahat) {
            try {
                System.out.println("\n=== MENU ISTIRAHAT / TIDUR ===");
                System.out.printf("Status Saat Ini -> Energi: %d/100 | Kenyang: %d/100\n", pet.getTingkatEnergi(), pet.getTingkatKenyang());
                System.out.println("----------------------------------------------");
                System.out.println("1. Tidur 1 Hari  (Energi Dasar +20 | -15 Kenyang | +1 Hari Umur)");
                System.out.println("2. Tidur 3 Hari  (Energi Dasar +50 | -35 Kenyang | +3 Hari Umur)");
                System.out.println("3. Tidur 5 Hari  (Energi Dasar +100 | -60 Kenyang | +5 Hari Umur)");
                System.out.println("0. Kembali ke Menu Utama");
                System.out.print("Pilih Durasi Istirahat: ");
                int pilihan = input.nextInt();

                if (pilihan == 0) {
                    inMenuIstirahat = false;
                    break;
                }

                int tambahEnergi = 0;
                int kurangKenyang = 0;
                int tambahHari = 0;

                switch (pilihan) {
                    case 1:
                        tambahEnergi = 20;
                        kurangKenyang = 15;
                        tambahHari = 1;
                        break;
                    case 2:
                        tambahEnergi = 50;
                        kurangKenyang = 35;
                        tambahHari = 3;
                        break;
                    case 3:
                        tambahEnergi = 100;
                        kurangKenyang = 60;
                        tambahHari = 5;
                        break;
                    default:
                        throw new Exception("Pilihan durasi tidak valid!");
                }

                System.out.printf("\n%s telah beristirahat selama %d hari!\n", pet.getNama(), tambahHari);
                pet.istirahat(tambahEnergi, kurangKenyang, tambahHari);

                System.out.printf("Status Terbaru -> Energi: %d/100 | Kenyang: %d/100 | Umur: %d hari\n", pet.getTingkatEnergi(), pet.getTingkatKenyang(), pet.getUmur());

                if (pet.getTingkatKenyang() == 0) {
                    System.out.println("PERINGATAN: " + pet.getNama() + " bangun dalam kondisi Kelaparan Kritis! Segera beri makan!");
                }

                while (true) {
                    try {
                        System.out.print("\nMau istirahat lagi? (1. Ya / 0. Kembali ke Menu Utama): ");
                        int lagi = input.nextInt();
                        if (lagi == 0) {
                            inMenuIstirahat = false;
                            break;
                        } else if (lagi == 1) {
                            break;
                        } else {
                            throw new Exception("Pilihan hanya 1 (Ya) atau 0 (Tidak)!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Input Salah! Harap masukan angka.");
                        input.nextLine();
                    } catch (Exception e) {
                        System.out.println("Input Salah! " + e.getMessage());
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Input Salah! Harap masukan angka.");
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Input Salah! " + e.getMessage());
            }
        }
    }

    public static void menuMakanan(Scanner input, Pet pet) {
        String[] kategoriMakanan = {"Makanan Utama", "Camilan"};
        int[][] penambahKenyang = {{15, 30, 50}, {10, 5, 20}};
        int[][] harga = {{10, 15, 20}, {5, 3, 15}};
        String[][] listMakanan = {
            {"Biskuit Hewan", "Roti", "Nasi"},
            {"Buah", "Permen", "Susu"}
        };

        boolean inMenuMakanan = true;

        while (inMenuMakanan) {
            try {
                System.out.println("\n=== KATEGORI MAKANAN ===");
                for (int i = 0; i < kategoriMakanan.length; i++) {
                    System.out.printf("%d. %s\n", (i + 1), kategoriMakanan[i]);
                }
                System.out.println("0. Kembali ke Menu Utama");
                System.out.print("Pilih Kategori: ");
                int katInput = input.nextInt();

                if (katInput == 0) {
                    inMenuMakanan = false;
                    break;
                }

                int katIdx = katInput - 1;
                if (katIdx < 0 || katIdx >= kategoriMakanan.length) {
                    throw new Exception("Kategori tidak valid!");
                }

                boolean inSubMenu = true;
                while (inSubMenu) {
                    try {
                        System.out.printf("\n=== MENU %s ===\n", kategoriMakanan[katIdx].toUpperCase());
                        System.out.printf("Status Saat Ini -> Kenyang: %d/100 | Gold: %d\n", pet.getTingkatKenyang(), pet.getGold());
                        for (int j = 0; j < listMakanan[katIdx].length; j++) {
                            System.out.printf("%d. %-15s | Harga: %-2d gold | +%d Kenyang Dasar\n",
                                (j + 1), listMakanan[katIdx][j], harga[katIdx][j], penambahKenyang[katIdx][j]);
                        }
                        System.out.println("0. Kembali ke Pilihan Kategori");
                        System.out.print("Pilih Makanan: ");
                        int itemInput = input.nextInt();

                        if (itemInput == 0) {
                            inSubMenu = false;
                            break;
                        }

                        int itemIdx = itemInput - 1;
                        if (itemIdx < 0 || itemIdx >= listMakanan[katIdx].length) {
                            throw new Exception("Pilihan makanan tidak valid!");
                        }

                        String nama = listMakanan[katIdx][itemIdx];
                        int hrg = harga[katIdx][itemIdx];
                        int kenyang = penambahKenyang[katIdx][itemIdx];

                        if (pet.getTingkatKenyang() >= 100) {
                            System.out.println("\nHewan peliharaanmu sudah sangat kenyang!");
                        } else if (pet.getGold() < hrg) {
                            System.out.println("\nGold tidak cukup untuk membeli " + nama + "!");
                        } else {
                            pet.setGold(pet.getGold() - hrg);
                            System.out.println();
                            pet.makan(nama, kenyang);
                            System.out.printf("Sisa Gold: %d | Tingkat Kenyang: %d/100\n", pet.getGold(), pet.getTingkatKenyang());
                        }

                        while (true) {
                            try {
                                System.out.print("\nMau beri makan lagi? (1. Ya / 0. Tidak/Kembali): ");
                                int lanjut = input.nextInt();
                                if (lanjut == 0) {
                                    inSubMenu = false;
                                    break;
                                } else if (lanjut == 1) {
                                    break;
                                } else {
                                    throw new Exception("Pilihan hanya 1 (Ya) atau 0 (Tidak)!");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Input Salah! Harap masukan angka.");
                                input.nextLine();
                            } catch (Exception e) {
                                System.out.println("Input Salah! " + e.getMessage());
                            }
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Input Salah! Harap masukan angka.");
                        input.nextLine();
                    } catch (Exception e) {
                        System.out.println("Input Salah! " + e.getMessage());
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Input Salah! Harap masukan angka.");
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Input Salah! " + e.getMessage());
            }
        }
    }

    public static void printGold(Pet pet) {
        System.out.printf(printTab() + ": %d gold\n", "Total Gold", pet.getGold());
    }

    public static String printTab() {
        int lebar = 30;
        return "%-" + lebar + "s";
    }

    public static void printMenu() {
        String[] menu = {
            "Biodata",
            "Pemberian Makanan",
            "Bermain",
            "Istirahat"
        };
        System.out.println("\nSelamat Datang di Tamagochi!");
        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%d. %-25s |\n", i + 1, menu[i]);
        }
        System.out.println("0. Keluar");
        System.out.print("Masukan Inputan: ");
    }

    public static void printTipeHewan() {
        String[] tipe = {
            "Kucing",
            "Anjing"
        };

        for (int i = 0; i < tipe.length; i++) {
            System.out.printf("%d. %s\n", i + 1, tipe[i]);
        }
    }
}