public class Oda {
    private int odaNo;
    private String odaTipi;
    private double gecelikUcret;
    private int kapasite;
    private boolean musaitMi;

    public Oda(int odaNo, String odaTipi, double gecelikUcret, int kapasite) {
        if (odaNo <= 0) {
            throw new IllegalArgumentException("Oda numarasi 0'dan buyuk olmalidir.");
        }
        if (odaTipi == null || odaTipi.isBlank()) {
            throw new IllegalArgumentException("Oda tipi bos veya sadece bosluk olamaz.");
        }
        setGecelikUcret(gecelikUcret);
        setKapasite(kapasite);

        this.odaNo = odaNo;
        this.odaTipi = odaTipi.trim();
        this.musaitMi = true;
    }

    public int getOdaNo() {
        return odaNo;
    }

    public String getOdaTipi() {
        return odaTipi;
    }

    public double getGecelikUcret() {
        return gecelikUcret;
    }

    public void setGecelikUcret(double gecelikUcret) {
        if (gecelikUcret <= 0) {
            throw new IllegalArgumentException("Gecelik ucret 0'dan buyuk olmalidir.");
        }
        this.gecelikUcret = gecelikUcret;
    }

    public int getKapasite() {
        return kapasite;
    }

    public void setKapasite(int kapasite) {
        if (kapasite <= 0) {
            throw new IllegalArgumentException("Oda kapasitesi en az 1 olmalidir.");
        }
        this.kapasite = kapasite;
    }

    public boolean isMusaitMi() {
        return musaitMi;
    }

    public void setMusaitMi(boolean musaitMi) {
        this.musaitMi = musaitMi;
    }

    public void odayiDoldur() {
        if (!musaitMi) {
            throw new IllegalStateException("Bu oda su anda zaten dolu.");
        }
        this.musaitMi = false;
    }

    public void odayiBosalt() {
        this.musaitMi = true;
    }
}