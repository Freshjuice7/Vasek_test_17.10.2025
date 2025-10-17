import java.util.*;

public class CloudManager {
    Scanner sc = new Scanner(System.in);
    ArrayList<ICloudService> seznam = new ArrayList<ICloudService>();
    private double nakladyCelkem = 0;

    public void pridejSluzbu(ICloudService sluzba) {
        seznam.add(sluzba);
    }

    public void spustVsechnySluzby() {
        for (ICloudService s : seznam) {
            s.spustSluzbu();
        }
    }

    public void zastavVsechnySluzby() {
        for (ICloudService s : seznam) {
            s.zastavSluzbu();
        }
    }

    public void vypisNaklady(int hodiny) {  //Zadává se počet hodin tak asi beru v potaz to ze to plati jen pro CloudCompute
        for (ICloudService s : seznam) {
            if (s instanceof CloudCompute) {
                nakladyCelkem += s.vypocitejNaklady(hodiny);
            } else if (s instanceof CloudStorage storg) { // Jinak mě to nenapadlo, maximalně takhle jsem forgnotnul jak mam udelat ze si prendam gb uz minuly metody do aktualni, ale prijde mi to spatne protoze kdyz tam nebude nic tak jak budeme vedet kolik to cini GB Takhle to aspon funguje pro sluzby
                                                          // takhle z nějakého důvodu nefunguje vypocitejNaklady pro GB
                System.out.println("jaký je počet GB u služby: " + storg.getNazev());
                int neco = sc.nextInt();
                nakladyCelkem += s.vypocitejNaklady(neco);
            }
        }
        System.out.println("Náklady činí celkem: " + nakladyCelkem);
        System.out.println("      ");//prostě další řádek pro přehlednost -_-
    }

    public void vypisInformace() {
        for (ICloudService s : seznam) {
            if (s instanceof CloudCompute comp) {
                System.out.println("název služby je: " + comp.getNazev());
                System.out.println("Cena za hodinu je: " + comp.getCenaZaHodinu());
                System.out.println("****************************************************");

            } else if (s instanceof CloudStorage storg) {
                System.out.println("nazev sluzby je: " + storg.getNazev());
                System.out.println("Cena za GB je: " + storg.getCenaZaGB());
                System.out.println("A počet spuštění je: " + storg.getPocetSpusteni());
                System.out.println("****************************************************");

            }
        }
    }


}
