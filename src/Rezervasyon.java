public class Rezervasyon {
    private Misafir misafir;
    private Oda oda;
    private int kisiSayisi;
    private int geceSayisi;

    public Rezervasyon(Misafir misafir, Oda oda, int kisiSayisi, int geceSayisi) {
        if (misafir == null) {
            throw new IllegalArgumentException("Misafir bilgisi null olamaz.");
        }
        if (oda == null) {
            throw new IllegalArgumentException("Oda bilgisi null olamaz.");
        }
        if (kisiSayisi < 1 || kisiSayisi > oda.getKapasite()) {
            throw new IllegalArgumentException("Kisi sayisi 1 ile oda kapasitesi (" + oda.getKapasite() + ") arasinda olmalidir.");
        }
        if (geceSayisi < 1 || geceSayisi > 30) {
            throw new IllegalArgumentException("Gece sayisi 1 ile 30 arasinda olmalidir.");
        }

        this.misafir = misafir;
        this.oda = oda;
        this.kisiSayisi = kisiSayisi;
        this.geceSayisi = geceSayisi;
    }

    public Misafir getMisafir() {
        return misafir;
    }

    public Oda getOda() {
        return oda;
    }

    public int getKisiSayisi() {
        return kisiSayisi;
    }

    public int getGeceSayisi() {
        return geceSayisi;
    }

    public double toplamUcret() {
        double tutar = oda.getGeceFiyati() * geceSayisi;
        if (geceSayisi >= 7) {
            tutar = tutar * 0.90;
        }
        return tutar;
    }

    public void ozetYazdir() {
        System.out.println("Misafir: " + misafir.tamAd()
                + " | Oda No: " + oda.getOdaNumarasi()
                + " | Gece Sayisi: " + geceSayisi
                + " | Toplam Ucret: " + toplamUcret() + " TL");
    }
}