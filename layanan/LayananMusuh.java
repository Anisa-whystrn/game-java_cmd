package layanan;

import model.*;

public class LayananMusuh {

    public void gerakMusuh(Musuh musuh, Pemain pemain) {
        int dx = Integer.compare(pemain.getX(), musuh.getX());
        int dy = Integer.compare(pemain.getY(), musuh.getY());

        musuh.setPosisi(musuh.getX() + dx, musuh.getY() + dy);
    }

    public boolean kenaPemain(Musuh musuh, Pemain pemain) {
        return musuh.getX() == pemain.getX() &&
               musuh.getY() == pemain.getY();
    }
}