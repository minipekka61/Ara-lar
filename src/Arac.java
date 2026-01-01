public class Arac {
    protected String marka;
    protected String model;
    protected int yil;

    public Arac(String marka, String model, int yil) {
        this.marka = marka;
        this.model = model;
        this.yil = yil;
    }

    public void calistir() {
        System.out.println(marka + " " + model + " çalıştırılıyor.");
    }

    public void durdur() {
        System.out.println(marka + " " + model + " durduruldu.");
    }

    public void bilgiYazdir() {
        System.out.println("Markası : " + marka);
        System.out.println("Model : " + model);
        System.out.println("Yılı : " + yil);
    }
}