package layanan;

import model.Pemain;
import peta.*;

public class LayananGerak {

    private LayananTabrakan tabrakan;

    public LayananGerak(LayananTabrakan tabrakan) {
        this.tabrakan = tabrakan;
    }

    public void gerak(Pemain p, PetaGame map, int dx, int dy) {

        int newX = p.getX() + dx;
        int newY = p.getY() + dy;

        // batas map
        if (newX < 0 || newY < 0 || newX >= map.getWidth() || newY >= map.getHeight())
            return;

        TipeTile tile = map.get(newX, newY);

        if (!tabrakan.bisaLewat(tile)) return;

        // 💎 ambil diamond
        if (tile == TipeTile.DIAMOND) {
            p.tambahSkor(10);
            map.set(newX, newY, TipeTile.KOSONG);
        }

        // ❤️ ambil nyawa
        if (tile == TipeTile.NYAWA) {
            p.heal();
            map.set(newX, newY, TipeTile.KOSONG);
        }

        // 💀 kena batu
        if (tile == TipeTile.BATU) {
            p.kenaDamage();
            System.out.println("Kena batu!");
        }

        p.setPosisi(newX, newY);
    }
}