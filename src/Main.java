public class Main {
    public static void main(String[] args) {

        Arac arac = new Arac("Boeing", "747", 1969);
        arac.calistir();
        arac.bilgiYazdir();
        arac.durdur();
        System.out.println("\n" + "=".repeat(40) + "\n");

        KaraAraci kamyon = new KaraAraci("Tesla", "Semi", 2023, 10, YakitTuru.ELEKTRİK);
        kamyon.calistir();
        kamyon.bilgiYazdir();
        kamyon.durdur();
        System.out.println("\n" + "=".repeat(40) + "\n");

        Otomobil otomobil = new Otomobil("Ford", "Focus", 2020, 4, YakitTuru.BENZİN, 4);
        otomobil.calistir();
        otomobil.bilgiYazdir();
        otomobil.klimaAc();
        otomobil.durdur();

        System.out.println("\n### Test Tamamlandı ###");
    }
}