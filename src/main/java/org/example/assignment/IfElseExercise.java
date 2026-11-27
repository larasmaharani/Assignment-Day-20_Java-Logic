package org.example.assignment;

public class IfElseExercise {

    public static void main(String[] args) {
        singleIfPassingGrade();
        singleIfStatusCode();
        ifElseHeightCheck();
        ifElseTestCaseStatus();
        elseIfBugSeverity();
        elseIfAgeCategory();
        nestedIfMemberDiscount();
        nestedIfProductAvail();
    }

    //    Single If (Cek Nilai Lulus)
    public static void singleIfPassingGrade() {
        int nilai = 80;
        System.out.println("\nCek Nilai Lulus");
        System.out.println("Nilai : " + nilai);

        if (nilai >= 70) {
            System.out.println("Selamat, kamu lulus!");
        }
    }

    //    Single If (Status Code)
    public static void singleIfStatusCode() {
        int statusCode = 200;
        System.out.println("\nCek Status Code");
        System.out.println("Status Code : " + statusCode);

        if (statusCode == 200) {
            System.out.println("API request successful");
        }
    }

    //    If-Else (Naik Wahana)
    public static void ifElseHeightCheck() {
        int tinggi = 140;
        System.out.println("\nCek Tinggi Naik Wahana");
        System.out.println("Tinggi : " + tinggi);

        if (tinggi >= 150) {
            System.out.println("Boleh naik wahana!");
        } else {
            System.out.println("Maaf, tidak boleh naik wahana");
        }
    }

    //    If-Else (Status Test Case)
    public static void ifElseTestCaseStatus() {
        boolean pass = false;
        System.out.println("\nTest Case Status");

        if (pass) {
            System.out.println("TC Status: PASSED");
        } else {
            System.out.println("TC Status : FAILED");
        }
    }

    //    Else-If (Bug Severity)
    public static void elseIfBugSeverity() {
        int severity = 2;
        System.out.println("\nCek Bug Severity");
        System.out.println("Severity : " + severity);

        if (severity == 1) {
            System.out.println("Bug Severity Critical");
        } else if (severity == 2) {
            System.out.println("Bug Severity : Major");
        } else {
            System.out.println("Bug Severity : Minor");
        }
    }

    //    Else-If (Age Category)
    public static void elseIfAgeCategory() {
        int usia = 65;
        System.out.println("\nCek Kategori Usia");
        System.out.println("Usia : " + usia);

        if (usia < 0 ) {
            System.out.println("Usia tidak valid.");
        } else if (usia <= 12) {
            System.out.println("Kategori Usia : Anak-anak");
        } else if (usia <= 17) {
            System.out.println("Kategori Usia : Remaja");
        } else if (usia <= 30) {
            System.out.println("Kategiru Usia : Dewasa");
        } else if (usia <= 65) {
            System.out.println("Kategori Usia : Lansia");
        } else {
            System.out.println("Kategori Usia : Manula");
        }
    }

    //    Nested If (Diskon Member)
    public static void nestedIfMemberDiscount() {
        boolean member = true;
        int totalBelanja = 20000;

        System.out.println("\nCek Diskon Member");
        System.out.println("Total Belanja : " + totalBelanja);

        if (member) {
            if (totalBelanja >= 30000) {
                System.out.println("Mendapatkan Diskon 10%");
            } else {
                System.out.println("Mendapatkan Diskon 5%");
            }
        } else {
            System.out.println("Tidak Mendapatkan Diskon.");
        }
    }

    //    Nested If (Ketersediaan Produk)
    public static void nestedIfProductAvail() {
        int stok = 10;
        int jumlahPembelian = 2;

        System.out.println("\nCek Ketersediaan Produk");
        System.out.println("Jumlah Stok      : " + stok);
        System.out.println("Jumlah Pembelian : " + jumlahPembelian);

        if (stok > 0) {
            if (jumlahPembelian > 0 && jumlahPembelian <= stok) {
                System.out.println("Pembelian Berhasil");
            } else {
                System.out.println("Jumlah Pembelian Tidak Valid");
            }
        } else {
            System.out.println("Stok Habis");
        }
    }
}
