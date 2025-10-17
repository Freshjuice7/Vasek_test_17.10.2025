public class Main {
    public static void main(String[] args) {


        CloudCompute compute1 = new CloudCompute("idos",10);
        CloudCompute compute2 = new CloudCompute("icanteen",100);
        CloudStorage cloud1 = new CloudStorage("Icloud",5);
        CloudStorage cloud2 = new CloudStorage("GoogleDrive",12);
        CloudManager cloudManager = new CloudManager();

        cloudManager.pridejSluzbu(compute1);
        cloudManager.pridejSluzbu(compute2);
        cloudManager.pridejSluzbu(cloud1);
        cloudManager.pridejSluzbu(cloud2);

        compute1.spustSluzbu();
        compute2.spustSluzbu();
        cloud1.spustSluzbu();
        cloud2.spustSluzbu();
        compute1.zastavSluzbu();
        compute2.zastavSluzbu();
        cloud1.zastavSluzbu();
        cloud2.zastavSluzbu();

        compute1.vypocitejNaklady(125);
        compute2.vypocitejNaklady(16);
        cloud1.vypocitejNaklady(160);
        cloud2.vypocitejNaklady(42);

        cloudManager.spustVsechnySluzby();
        cloudManager.zastavVsechnySluzby();
        cloudManager.vypisNaklady(25);
        cloudManager.vypisInformace();






        }
    }
