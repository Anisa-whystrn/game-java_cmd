package layanan;

import peta.TipeTile;

public class LayananTabrakan {

    public boolean bisaLewat(TipeTile tile) {
        return tile != TipeTile.TEMBOK;
    }
}