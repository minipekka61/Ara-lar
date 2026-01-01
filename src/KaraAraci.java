public class KaraAraci extends Arac {
    protected int tekerlekSayisi;
    protected YakitTuru yakitTuru;

    public KaraAraci(String marka, String model, int yil, int tekerlekSayisi, YakitTuru yakitTuru) {
        super(marka, model, yil);
        this.tekerlekSayisi = tekerlekSayisi;
        this.yakitTuru = yakitTuru;
    }

    public void bilgiYazdir() {
        super.bilgiYazdir();
        System.out.println("Tekerlek Sayısı : " + tekerlekSayisi);
        System.out.println("Yakıt Türü : " + yakitTuru);
    }
}