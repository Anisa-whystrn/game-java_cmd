package ui;

import model.*;
import peta.*;

import java.util.List;

public class Renderer {

    public void render(PetaGame map, Pemain p, List<Musuh> musuhList, int level) {

        System.out.println("LEVEL: " + level);
        System.out.println("NYAWA: " + " <3".repeat(p.getNyawa()) +
                           " | SKOR: " + p.getSkor());

        System.out.println("===================================");
        System.out.println("Nama Pemain: " + p.getNama());
        System.out.println("P: Pemain, M: Musuh, O: Batu, D: Diamond, H: Nyawa, #: pagar, *: tanah" );
        System.out.println("SISA DIAMOND: " + map.count(TipeTile.DIAMOND));
        System.out.println("===================================");

        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {

                boolean adaMusuh = false;
                for (Musuh m : musuhList) {
                    if (m.getX() == x && m.getY() == y) {
                        System.out.print("M ");
                        adaMusuh = true;
                        break;
                    }
                }

                if (adaMusuh) continue;

                if (p.getX() == x && p.getY() == y) {
                    System.out.print("P ");
                } else {
                    System.out.print(map.get(x, y).getSimbol() + " ");
                }
            }
            System.out.println();
        }

        System.out.println("\n[W] atas [A] kiri [S] bawah [D] kanan | [Q] Keluar");
    }
}