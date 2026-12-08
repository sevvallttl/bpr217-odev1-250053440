public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 1 | Şevval Tutal | 250053440");
        System.out.println("--------------------------------------------------");

        // En az 3 oda ve 2 misafir olusturma
        Oda oda101 = new Oda(101, "Tek", 1, 1200.0);
        Oda oda205 = new Oda(205, "Çift", 2, 2000.0);
        Oda oda310 = new Oda(310, "Aile", 4, 3500.0);

        Misafir misafir1 = new Misafir("Şevval", "Tutal", "05551112233");
        Misafir misafir2 = new Misafir("Yelda", "Yılmaz", "05554445566");

        System.out.println("--- Oda Bilgileri ---");
        oda101.bilgiYazdir();
        oda205.bilgiYazdir();
        oda310.bilgiYazdir();

        // En az 3 rezervasyon (iki farkli rezervasyon ayni oda205 nesnesini kullaniyor, biri >= 7 gece)
        Rezervasyon rez1 = new Rezervasyon(misafir1, oda205, 2, 3);
        Rezervasyon rez2 = new Rezervasyon(misafir2, oda205, 2, 8);
        Rezervasyon rez3 = new Rezervasyon(misafir1, oda310, 4, 5);

        System.out.println("\n--- Rezervasyon Ozetleri (Fiyat Guncellemesi Oncesi) ---");
        rez1.ozetYazdir();
        rez2.ozetYazdir();
        rez3.ozetYazdir();

        // Ortak kullanilan oda205 fiyatina %10 zam yapilmasi
        System.out.println("\n--- Oda 205 Fiyatina %10 Zam Uygulanıyor ---");
        oda205.fiyatGuncelle(10);
        oda205.bilgiYazdir();

        System.out.println("\n--- Ayni Odayi Kullanan Iki Rezervasyonun Yeni Ucretleri ---");
        System.out.println("Rezervasyon 1 (3 gece) yeni toplam ucret: " + rez1.toplamUcret() + " TL");
        System.out.println("Rezervasyon 2 (8 gece, %10 indirimli) yeni toplam ucret: " + rez2.toplamUcret() + " TL");

        // Gecersiz degerle nesne olusturma denemeleri (Rapor ekran goruntusu icin tek tek acilip kapatilacak)
        //Misafir hataliMisafir = new Misafir("Ali", "Kaya", "055512345678");
        // Rezervasyon hataliRezervasyon = new Rezervasyon(misafir2, oda101, 3, 2);
    }
}