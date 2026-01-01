public class Otomobil extends KaraAraci {
    protected int kapiSayisi;

    public Otomobil(String marka, String model, int yil, int tekerlekSayisi, YakitTuru yakitTuru, int kapiSayisi) {
        super(marka, model, yil, tekerlekSayisi, yakitTuru);
        this.kapiSayisi = kapiSayisi;
    }

    public void klimaAc() {
        System.out.println(marka + " " + model + " aracının kliması açılıyor.");
    }

    public void bilgiYazdir() {
        super.bilgiYazdir();
        System.out.println("Kapı Sayısı : " + kapiSayisi);
    }
}