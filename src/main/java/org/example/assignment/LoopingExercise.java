package org.example.assignment;

public class LoopingExercise {

    public static void main(String[] args) {
        forLoopNumbers();
        forLoopEvenNumbers();
        forLoopMultiplication();
        whileLoopCountdown();
        whileLoopSavingsTarget();
        whileLoopElevatorCapacity();
        doWhileLoopOddNumbers();
        doWhileLoopMultiplesOfFive();
        forEachLoopMovieList();
        forEachLoopProgrammingLanguages();
    }

    public static void forLoopNumbers() {
        System.out.println("\nMenampilkan Angka 1-10");

        for (int i = 1; i <= 10; i++) {
            System.out.println("Angka : " + i);
        }
    }

    public static void forLoopEvenNumbers() {
        System.out.println("\nMenampilkan Angka Genap");

        for (int i = 2; i <= 20; i += 2) {
            System.out.println("Angka : " + i);
        }
    }

    public static void forLoopMultiplication() {
        int angka = 5;

        System.out.println("\nTabel Perkalian " + angka);

        for (int i = 1; i <= 10; i++) {
            System.out.println(angka + " x " + i + " = " + (angka * i));
        }
    }

    public static void whileLoopCountdown() {
        int hitung = 5;

        System.out.println("\nCountdown");

        while (hitung > 0) {
            System.out.println("Sisa Hitungan : " + hitung);
            hitung--;
        }

        System.out.println("Countdown Selesai!");
    }

    public static void whileLoopSavingsTarget() {
        int tabungan = 0;
        int target = 100000;
        int setoran = 20000;

        System.out.println("\nMencapai Target Tabungan");

        while (tabungan < target) {
            tabungan += setoran;
            System.out.println("Total Tabungan : Rp" + tabungan);
        }

        System.out.println("Target Tabungan Tercapai!");
    }

    public static void whileLoopElevatorCapacity() {
        int penumpang = 0;
        int kapasitas = 5;

        System.out.println("\nCek Kapasitas Lift");

        while (penumpang < kapasitas) {
            penumpang++;
            System.out.println("Jumlah Penumpang : " + penumpang);
        }

        System.out.println("Kapasitas Lift Penuh!");
    }

    public static void doWhileLoopOddNumbers() {
        int angka = 1;

        System.out.println("\nMenampilkan Angka Ganjil");

        do {
            System.out.println("Angka : " + angka);
            angka += 2;
        } while (angka <= 10);
    }

    public static void doWhileLoopMultiplesOfFive() {
        int angka = 5;

        System.out.println("\nMenampilkan Kelipatan 5");

        do {
            System.out.println("Angka : " + angka);
            angka += 5;
        } while (angka <= 50);
    }

    public static void forEachLoopMovieList() {
        String[] daftarFilm = {
                "Interstellar",
                "Titanic",
                "The Conjuring",
                "Inside Out",
                "Avengers Endgame"
        };

        System.out.println("\nDaftar Film");

        for (String film : daftarFilm) {
            System.out.println("Judul Film : " + film);
        }
    }

    public static void forEachLoopProgrammingLanguages() {
        String[] daftarBahasa = {"Java", "Python", "JavaScript", "PHP"};

        System.out.println("\nDaftar Bahasa Pemrograman");

        for (String bahasa : daftarBahasa) {
            System.out.println("Bahasa : " + bahasa);
        }
    }
}
