import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rezervasyon {
    private int rezervasyonId;
    private Misafir misafir;
    private Oda oda;
    private LocalDate girisTarihi;
    private LocalDate cikisTarihi;
    private int kisiSayisi;
    private boolean aktifMi;

    public Rezervasyon(int rezervasyonId, Misafir misafir, Oda oda, LocalDate girisTarihi, LocalDate cikisTarihi, int kisiSayisi) {
        if (rezervasyonId <= 0) {
            throw new IllegalArgumentException("Rezervasyon ID 0'dan buyuk olmalidir.");
        }
        if (misafir == null) {
            throw new IllegalArgumentException("Misafir bilgisi bos olamaz.");
        }
        if (oda == null) {
            throw new IllegalArgumentException("Oda bilgisi bos olamaz.");
        }
        if (!oda.isMusaitMi()) {
            throw new IllegalStateException("Secilen oda su anda musait degil.");
        }
        if (girisTarihi == null || cikisTarihi == null) {
            throw new IllegalArgumentException("Giris ve cikis tarihleri bos olamaz.");
        }
        if (!cikisTarihi.isAfter(girisTarihi)) {
            throw new IllegalArgumentException("Cikis tarihi giris tarihinden sonra olmalidir.");
        }
        if (kisiSayisi <= 0 || kisiSayisi > oda.getKapasite()) {
            throw new IllegalArgumentException("Kisi sayisi 1 ile oda kapasitesi (" + oda.getKapasite() + ") arasinda olmalidir.");
        }

        this.rezervasyonId = rezervasyonId;
        this.misafir = misafir;
        this.oda = oda;
        this.girisTarihi = girisTarihi;
        this.cikisTarihi = cikisTarihi;
        this.kisiSayisi = kisiSayisi;
        this.aktifMi = true;

        this.oda.odayiDoldur();
    }

    public int getRezervasyonId() {
        return rezervasyonId;
    }

    public Misafir getMisafir() {
        return misafir;
    }

    public Oda getOda() {
        return oda;
    }

    public LocalDate getGirisTarihi() {
        return girisTarihi;
    }

    public LocalDate getCikisTarihi() {
        return cikisTarihi;
    }

    public int getKisiSayisi() {
        return kisiSayisi;
    }

    public boolean isAktifMi() {
        return aktifMi;
    }

    public long geceSayisiHesapla() {
        return ChronoUnit.DAYS.between(girisTarihi, cikisTarihi);
    }

    public double toplamTutarHesapla() {
        return geceSayisiHesapla() * oda.getGecelikUcret();
    }

    public void rezervasyonuIptalEt() {
        if (!aktifMi) {
            throw new IllegalStateException("Bu rezervasyon zaten iptal edilmis.");
        }
        this.aktifMi = false;
        this.oda.odayiBosalt();
    }
}