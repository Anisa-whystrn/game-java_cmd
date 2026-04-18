package model;

public class Pemain extends Entitas {
    private int skor = 0;
    private int nyawa = 3;
    private int maxNyawa = 3;
    private String nama;



    public int getSkor() { return skor; }
    public int getNyawa() { return nyawa; }

    public void tambahSkor(int v) { skor += v; }
    public void kenaDamage() { nyawa--; }

    public void heal() {
        if (nyawa < maxNyawa) nyawa++;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void tambahMaxNyawa() {
        maxNyawa++;
        nyawa = maxNyawa;
    }

    public void resetNyawa() {
        nyawa = maxNyawa;
    }
}