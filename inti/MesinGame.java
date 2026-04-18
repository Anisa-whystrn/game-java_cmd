package inti;

import model.*;
import peta.*;
import layanan.*;
import ui.Renderer;
import util.Input;
import java.util.Scanner;

import java.util.*;

public class MesinGame {

    private Pemain pemain = new Pemain();
    private PetaGame map = new PetaGame();
    private Renderer renderer = new Renderer();
    private LayananMusuh musuhAI = new LayananMusuh();

    private List<Musuh> musuhList = new ArrayList<>();
    private int level = 1;
    
    public MesinGame() {
            Scanner sc = new Scanner(System.in);
            System.out.print("Masukkan nama pemain: ");
            String nama = sc.nextLine();

            pemain.setNama(nama); // 🔥 set nama player

        startLevel();
    }

    private void startLevel() {
        map.generate(level);
        pemain.setPosisi(0, 0);

        musuhList.clear();
        Random r = new Random();

        for (int i = 0; i < level; i++) {
            Musuh m = new Musuh();
            m.setPosisi(r.nextInt(10), r.nextInt(10));
            musuhList.add(m);
        }
    }

    public void mulai() {
        while (true) {
            clear();
            renderer.render(map, pemain, musuhList, level);

            String in = Input.input();

            switch (in) {
                case "W" -> pemain.setPosisi(pemain.getX(), pemain.getY() - 1);
                case "S" -> pemain.setPosisi(pemain.getX(), pemain.getY() + 1);
                case "A" -> pemain.setPosisi(pemain.getX() - 1, pemain.getY());
                case "D" -> pemain.setPosisi(pemain.getX() + 1, pemain.getY());
                case "Q" -> System.exit(0);
            }

            for (Musuh m : musuhList) {
                musuhAI.gerakMusuh(m, pemain);

                if (musuhAI.kenaPemain(m, pemain)) {
                    pemain.kenaDamage();
                }
            }

            if (pemain.getNyawa() <= 0) {
                System.out.println("KALAH! MAP BARU!");
                delay();
                pemain.resetNyawa();
                startLevel();
            }

            if (!map.masihAdaDiamond()) {
                level++;
                pemain.tambahMaxNyawa();
                startLevel();
            }
        }
    }

    private void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void delay() {
        try { Thread.sleep(800); } catch (Exception e) {}
    }
}