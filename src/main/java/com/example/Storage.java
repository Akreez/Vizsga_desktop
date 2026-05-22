package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
    public List<Koltseg> readKoltsegek() {
        try {
            return tryReadKoltsegek();
        } catch (FileNotFoundException e) {
           System.err.println("Hiba a fájl olvasásakor: " + e.getMessage());
           return new ArrayList<>();
        }
    }

    private List<Koltseg> tryReadKoltsegek() throws FileNotFoundException {
        List<Koltseg> koltsegek = new ArrayList<>();
        File file = new File("chef_koltsegek_2025.csv");
        Scanner sc = new Scanner(file);

        sc.nextLine();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] parts = line.split(";");
            
            int id = Integer.parseInt(parts[0]);
            String chefname = parts[1];
            String datumStr = parts[2];
            String kategoria = parts[3];
            double osszeg = Double.parseDouble(parts[4]);
            String megjegyzes = parts[5];

            Koltseg koltseg = new Koltseg(id, chefname, LocalDate.parse(datumStr), kategoria, osszeg, megjegyzes);
            koltsegek.add(koltseg);
        }
        sc.close();
        return koltsegek;
    }
}
