package Main;
import java.util.Scanner;

import Model.Pet;
import Model.Kucing;
import Model.Anjing;
import Util.Function;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pet myPet = null;

        while (myPet == null) {
            Function.printTipeHewan();
            System.out.print("Masukan Tipe Hewan Anda: ");
            int tipe = input.nextInt();
            input.nextLine();

            if (tipe == 1 || tipe == 2) {
                System.out.print("Masukan Nama Hewan Peliharaan: ");
                String nama = input.nextLine();
                myPet = (tipe == 1) ? new Kucing(nama) : new Anjing(nama);
            } else {
                System.out.println("Pilih Tipe Hewan Yang Valid!\n");
            }
        }

        boolean isHidup = true;

        while (isHidup) {
            Function.printMenu();
            int masukan = input.nextInt();
            System.out.println();

            switch (masukan) {
                case 0:
                    System.out.println("Program Selesai!");
                    myPet.bersuara();
                    isHidup = false;
                    break;

                case 1:
                    System.out.printf(Function.printTab() + ": %s\n", "Nama Hewan anda", myPet.getNama());
                    System.out.printf(Function.printTab() + ": %s\n", "Tipe Hewan Anda", myPet.getTipe());
                    Function.hitungMakan(myPet);
                    Function.hitungEnergi(myPet);
                    Function.hitungKebahagiaan(myPet);
                    Function.printGold(myPet);
                    Function.hitungUmur(myPet);
                    break;

                case 2:
                    System.out.println("Menu Makanan");
                    Function.menuMakanan(input, myPet);
                    break;

                case 3:
                    Function.menuBermain(input, myPet);
                    break;

                case 4:
                    Function.menuIstirahat(input, myPet);
                    break;
            
                default:
                    System.out.println("Menu yang dipilih tidak ada!");
                    break;
            }
        }
        input.close();
    }
}