package peta;

public enum TipeTile {
    KOSONG('*'),
    TEMBOK('#'),
    DIAMOND('D'),
    BATU('O'),
    NYAWA('H');

    private char simbol;

    TipeTile(char simbol) {
        this.simbol = simbol;
    }

    public char getSimbol() {
        return simbol;
    }
}