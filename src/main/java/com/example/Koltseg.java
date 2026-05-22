package com.example;

import java.time.LocalDate;

public class Koltseg {
    private int id;
    private String chefname;
    private LocalDate datum;
    private String kategoria;
    private double osszeg;
    private String megjegyzes;

    public Koltseg(int id, String chefname, LocalDate datum, String kategoria, double osszeg, String megjegyzes) {
        this.id = id;
        this.chefname = chefname;
        this.datum = datum;
        this.kategoria = kategoria;
        this.osszeg = osszeg;
        this.megjegyzes = megjegyzes;
    }

    public Koltseg() {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getChefname() { return chefname; }
    public void setChefname(String chefname) { this.chefname = chefname; }

    public LocalDate getDatum() { return datum; }
    public void setDatum(LocalDate datum) { this.datum = datum; }

    public String getKategoria() { return kategoria; }
    public void setKategoria(String kategoria) { this.kategoria = kategoria; }

    public double getOsszeg() { return osszeg; }
    public void setOsszeg(double osszeg) { this.osszeg = osszeg; }

    public String getMegjegyzes() { return megjegyzes; }
    public void setMegjegyzes(String megjegyzes) { this.megjegyzes = megjegyzes; }
}

