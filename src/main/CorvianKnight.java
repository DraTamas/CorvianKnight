package main;

public class CorvianKnight {
    
    private int eletEro;
    private int kitartas;
    private int fegyverSebzes;
    private int sebesseg;

    public CorvianKnight(int eletEro, int kitartas, int fegyverSebzes, int sebesseg) {
        this.eletEro = eletEro > 0 ? eletEro : 1;
        this.kitartas = kitartas > 0 ? kitartas : 1;
        this.fegyverSebzes = fegyverSebzes > 0 ? fegyverSebzes : 1;
        this.sebesseg = sebesseg > 0 ? sebesseg : 1;
    }

    public int getEletEro() { return eletEro; }
    public int getKitartas() { return kitartas; }
    public int getFegyverSebzes() { return fegyverSebzes; }
    public int getSebesseg() { return sebesseg; }

    public void vedekezik() { kitartas += 2; }
    public void mozog() { sebesseg += 1; }

    public void sebzestKap(int sebzes) {
        int csokkentettSebzes = sebzes - (kitartas / 2);
        if (csokkentettSebzes < 1) csokkentettSebzes = 1;
        eletEro -= csokkentettSebzes;
        if (eletEro < 0) eletEro = 0;
    }

    public boolean egyforma(CorvianKnight masik) {
        return this.eletEro == masik.eletEro &&
               this.kitartas == masik.kitartas &&
               this.fegyverSebzes == masik.fegyverSebzes &&
               this.sebesseg == masik.sebesseg;
    }

    public String allapot() {
        return "Életerő: " + eletEro + ", Kitartás: " + kitartas + ", Fegyver sebzés: " + fegyverSebzes + ", Sebesség: " + sebesseg;
    }
}