package Main;

import java.util.InputMismatchException;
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
            try {
                Function.printTipeHewan();
                System.out.print("Masukan Tipe Hewan Anda: ");
                int tipe = input.nextInt();
                input.nextLine();

                if (tipe != 1 && tipe != 2) {
                    throw new Exception("Pilih Tipe Hewan Yang Valid.");
                }

                while (true) {
                    try {
                        System.out.print("Masukan Nama Hewan Peliharaan: ");
                        String nama = input.nextLine().trim();

                        if (nama.isEmpty()) {
                            throw new Exception("Nama hewan tidak boleh kosong!");
                        }

                        myPet = (tipe == 1) ? new Kucing(nama) : new Anjing(nama);
                        break;
                    } catch (Exception e) {
                        System.out.println("Input Salah! " + e.getMessage() + "\n");
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Input Salah! Harap masukan angka.\n");
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Input Salah! " + e.getMessage() + "\n");
            }
        }

        boolean isHidup = true;

        while (isHidup) {
            try {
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
                        throw new Exception("Menu yang dipilih tidak ada!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input Salah! Harap masukan angka.");
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Input Salah! " + e.getMessage());
            }
        }

        input.close();
    }
}