package util;

import java.util.Scanner;

public class Input {
    private static Scanner sc = new Scanner(System.in);

    public static String input() {
        System.out.print("Gerak: ");
        return sc.nextLine().toUpperCase();
    }
}