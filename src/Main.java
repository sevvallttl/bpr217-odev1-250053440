import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== OTEL REZERVASYON SISTEMI BASLATILIYOR ===\n");

        ArrayList<Misafir> misafirler = new ArrayList<>();
        ArrayList<Oda> odalar = new ArrayList<>();
        ArrayList<Rezervasyon> rezervasyonlar = new ArrayList<>();

        // 1. Gecerli Misafir ve Oda Nesneleri Olusturma
        Misafir m1 = new Misafir("Sevval", "Tutal", "05551112233");
        Misafir m2 = new Misafir("Yelda", "Yilmaz", "05554445566");
        misafirler.add(m1);
        misafirler.add(m2);

        Oda oda101 = new Oda(101, "Standart", 1500.0, 2);
        Oda oda202 = new Oda(202, "Suit", 3200.0, 4);
        odalar.add(oda101);
        odalar.add(oda202);

        System.out.println("Kayitli Misafir Sayisi: " + misafirler.size());
        System.out.println("Kayitli Oda Sayisi: " + odalar.size() + "\n");

        // 2. Gecerli Rezervasyon Olusturma ve Tutar Hesaplama
        Rezervasyon rez1 = new Rezervasyon(
                1,
                m1,
                oda101,
                LocalDate.of(2026, 12, 15),
                LocalDate.of(2026, 12, 18),
                2
        );
        rezervasyonlar.add(rez1);

        System.out.println("--- Rezervasyon #1 Olusturuldu ---");
        System.out.println("Misafir: " + rez1.getMisafir().tamAd() + " (" + rez1.getMisafir().getTelefon() + ")");
        System.out.println("Oda: " + rez1.getOda().getOdaNo() + " - " + rez1.getOda().getOdaTipi());
        System.out.println("Konaklama Suresi: " + rez1.geceSayisiHesapla() + " gece");
        System.out.println("Toplam Tutar: " + rez1.toplamTutarHesapla() + " TL");
        System.out.println("Oda 101 Musait Mi?: " + oda101.isMusaitMi() + "\n");

        // 3. Kapsulleme ve Dogrulama Testleri (try-catch)
        System.out.println("--- Dogrulama ve Hata Yakalama Testleri ---");

        try {
            new Misafir("", "Kaya", "05551234567");
        } catch (IllegalArgumentException e) {
            System.out.println("[Basarili Engel] Hatali misafir adi: " + e.getMessage());
        }

        try {
            oda202.setGecelikUcret(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("[Basarili Engel] Negatif oda ucreti: " + e.getMessage());
        }

        try {
            new Rezervasyon(2, m2, oda101, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 22), 1);
        } catch (IllegalStateException e) {
            System.out.println("[Basarili Engel] Dolu odaya rezervasyon: " + e.getMessage());
        }

        try {
            new Rezervasyon(3, m2, oda202, LocalDate.of(2026, 12, 25), LocalDate.of(2026, 12, 20), 2);
        } catch (IllegalArgumentException e) {
            System.out.println("[Basarili Engel] Hatali tarih araligi: " + e.getMessage());
        }

        try {
            new Rezervasyon(4, m2, oda202, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 23), 6);
        } catch (IllegalArgumentException e) {
            System.out.println("[Basarili Engel] Kapasite asimi: " + e.getMessage());
        }

        // 4. Rezervasyon Iptali ve Oda Musaitlik Guncellemesi
        System.out.println("\n--- Rezervasyon Iptal Testi ---");
        rez1.rezervasyonuIptalEt();
        System.out.println("Rezervasyon #1 Aktif Mi?: " + rez1.isAktifMi());
        System.out.println("Iptal Sonrasi Oda 101 Musait Mi?: " + oda101.isMusaitMi());
        System.out.println("Toplam Islem Goren Rezervasyon: " + rezervasyonlar.size());
    }
}