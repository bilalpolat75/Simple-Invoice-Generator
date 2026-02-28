package com.bilalpolat.javalearning;

import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        // Değişken tanımlamaları
        double kdv_orani = 0.18; // %18 KDV için 0.18 ile çarpmak daha kolaydır
        double kdv_tutari, toplam_tutar, urun_fiyati;
        String urun_adi;
        int urun_adedi;


        Scanner klavye = new Scanner(System.in);

        System.out.print("Ürünün adını girer misiniz: ");
        urun_adi = klavye.nextLine();

        System.out.print("Ürün adedi girer misiniz: ");
        // int olduğu için nextInt() kullanıldı
        urun_adedi = klavye.nextInt();

        System.out.print("Ürün birim fiyatını girer misiniz: ");
        urun_fiyati = klavye.nextDouble();

        // Hesaplamalar
        double ara_toplam = urun_fiyati * urun_adedi;
        kdv_tutari = ara_toplam * kdv_orani;
        toplam_tutar = ara_toplam + kdv_tutari;

        // Çıktı ekranı
        System.out.println("\n--- Fatura Özeti ---");
        System.out.println("Ürün: " + urun_adi);
        System.out.println("Adet: " + urun_adedi);
        System.out.println("Ara Toplam: " + ara_toplam + " TL");
        System.out.println("KDV Tutarı (%18): " + kdv_tutari + " TL");
        System.out.println("Genel Toplam: " + toplam_tutar + " TL");

        klavye.close();
    }
}