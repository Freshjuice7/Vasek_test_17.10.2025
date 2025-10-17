public class CloudStorage implements ICloudService {
    private String nazev;
    private double cenaZaGB;
    private int pocetSpusteni;
    private double celkem;


    CloudStorage(String nazev, double cenaZaGB) {
        this.nazev = nazev;
        this.cenaZaGB = cenaZaGB;

    }

    @Override
    public void spustSluzbu() {
        System.out.println("Uložiště bylo spuštěno");
        System.out.println("--------------------");
        pocetSpusteni += 1;

    }

    @Override
    public void zastavSluzbu() {
        System.out.println("Uložište bylo Zastaveno");
        System.out.println("--------------------");

    }

    @Override
    public int vypocitejNaklady(int pocetGB) {
        if (pocetGB > 100) {
            double celkem = pocetGB * cenaZaGB * 2;
        } else if (pocetGB < 5) {
            double celkem = (pocetGB * cenaZaGB) - 10;
        }


        return (int) celkem;
    }

    public String getNazev() {
        return nazev;
    }


    public int getCenaZaGB() {
        return (int) cenaZaGB;
    }


    public int getPocetSpusteni() {
        return pocetSpusteni;
    }


}
