public class CloudCompute implements ICloudService {
    private String nazev;
    private double cenaZaHodinu;


    CloudCompute(String nazev, double cenaZaHodinu) {
        this.nazev = nazev;
        this.cenaZaHodinu = cenaZaHodinu;

    }

    @Override
    public void spustSluzbu() {
        System.out.println("Služba spuštěna");
        System.out.println("--------------------");

    }

    @Override
    public void zastavSluzbu() {
        System.out.println("Služba Zastavena");
        System.out.println("--------------------");

    }

    @Override
    public int vypocitejNaklady(int hodiny) {
        double celkem = hodiny * cenaZaHodinu;


        return (int) celkem;
    }

    public String getNazev() {
        return nazev;
    }


    public double getCenaZaHodinu() {
        return cenaZaHodinu;
    }


}
