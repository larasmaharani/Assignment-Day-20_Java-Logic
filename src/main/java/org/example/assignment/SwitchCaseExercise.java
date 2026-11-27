package org.example.assignment;

public class SwitchCaseExercise {

    public static void main(String[] args) {
        switchCaseDay();
        switchCaseFoodMenu();
        switchCaseResponseStatus();
        switchGroupingPekerjaan();
        switchGroupingRating();
        switchStringRecommendationFilm();
        switchCharClothingSize();
    }

    //    Switch Case (Nama Hari)
    public static void switchCaseDay() {
        int hari = 5;

        System.out.println("\nCek Nama Hari");
        System.out.println("Hari ke : " + hari);

        switch (hari) {
            case 1:
                System.out.println("Senin");
                break;
            case 2:
                System.out.println("Selasa");
                break;
            case 3:
                System.out.println("Rabu");
                break;
            case 4:
                System.out.println("Kamis");
                break;
            case 5:
                System.out.println("Jumat");
                break;
            case 6:
                System.out.println("Sabtu");
                break;
            case 7:
                System.out.println("Minggu");
                break;
            default:
                System.out.println("Hari Tidak Valid");
                break;
        }
    }

    //    Switch Case (Menu Makanan)
    public static void switchCaseFoodMenu() {
        int menu = 4;

        System.out.println("\nCek Menu Makanan");
        System.out.println("Pilihan Menu : " + menu);

        switch (menu) {
            case 1:
                System.out.println("Nasi Goreng");
                break;
            case 2:
                System.out.println("Bubur Ayam");
                break;
            case 3:
                System.out.println("Gado-gado");
                break;
            case 4:
                System.out.println("Mie Ayam");
                break;
            case 5:
                System.out.println("Bakso");
                break;
            case 6:
                System.out.println("Ayam Geprek");
                break;
            default:
                System.out.println("Menu TIdak Tersedia");
                break;
        }
    }

    //    Switch Case (HTTP Response Status)
    public static void switchCaseResponseStatus() {
        int statusCode = 404;

        System.out.println("\nCek HTTP Response Status");
        System.out.println("Status Code : " + statusCode);

        switch (statusCode) {
            case 200:
                System.out.println("OK");
                break;
            case 201:
                System.out.println("Created");
                break;
            case 400:
                System.out.println("Bad Request");
                break;
            case 401:
                System.out.println("Unauthorized");
                break;
            case 403:
                System.out.println("Forbidden");
                break;
            case 404:
                System.out.println("Not Found");
                break;
            case 500:
                System.out.println("Internal Server Error");
                break;
            default:
                System.out.println("Status Code Tidak Dikenali");
                break;
        }
    }

    //    Switch String Grouping (Kategori Pekerjaan)
    public static void switchGroupingPekerjaan() {
        String pekerjaan = "Quality Assurance";

        System.out.println("\nCek Kategori Pekerjaan");
        System.out.println("Pekerjaan : " + pekerjaan);

        switch (pekerjaan) {
            case "Software Developer":
            case "Quality Assurance":
            case "System Analyst":
                System.out.println("Bidang IT");
                break;
            case "Dokter":
            case "Perawat":
            case "Apoteker":
                System.out.println("Bidang Kesehatan");
                break;
            case "Guru":
            case "Dosen":
            case "Tutor":
                System.out.println("Bidang Pendidikan");
                break;
            default:
                System.out.println("Pekerjaan Tidak Valid");
                break;
        }
    }

    //    Switch String Grouping (Rating Kepuasan)
    public static void switchGroupingRating() {
        int rating = 4;
        String keterangan;

        System.out.println("\nCek Rating Kepuasan");

        switch (rating) {
            case 1:
            case 2:
                keterangan = "Tidak Puas";
                break;
            case 3:
                keterangan = "Cukup Puas";
                break;
            case 4:
            case 5:
                keterangan = "Puas";
                break;
            default:
                keterangan = "Rating Tidak Valid";
                break;
        }

        System.out.println("Rating : " + rating);
        System.out.println("Keterangan : " + keterangan);
    }

    //    Switch String (Rekomendasi Film)
    public static void switchStringRecommendationFilm(){
        String genre = "Horror";

        System.out.println("\nCek Rekomendasi Film");
        System.out.println("Genre : " + genre);

        switch (genre) {
            case "Action":
                System.out.println("Rekomendasi : Avengers Endgame");
                break;
            case "Horror":
                System.out.println("Rekomendasi : The Conjuring");
                break;
            case "Romance":
                System.out.println("Rekomendasi : Titanic");
                break;
            case "Animation":
                System.out.println("Rekomendasi : Inside Out");
                break;
            case "Science Fiction":
                System.out.println("Rekomendasi : Interstellar");
                break;
            default:
                System.out.println("Rekomendasi Film Tidak Tersedia");
                break;
        }
    }

    //    Switch Char (Ukuran Pakaian)
    public static void switchCharClothingSize() {
        char ukuran = 'M';

        System.out.println("\nCek Ukuran Pakaian");
        System.out.println("Ukuran : " + ukuran);

        switch (ukuran) {
            case 'S':
                System.out.println("Small");
                break;
            case 'M':
                System.out.println("Medium");
                break;
            case 'L':
                System.out.println("Large");
                break;
            default:
                System.out.println("Ukuran Tidak Tersedia");
                break;
        }
    }
}
