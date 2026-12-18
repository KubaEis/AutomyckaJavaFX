package com.example.demo;

public class Automobil {
    private String spz;
    private String program;
    private boolean vosk;

    public Automobil(String spz, String program, boolean vosk) {
        this.spz = spz;
        this.program = program;
        this.vosk = vosk;
    }

    public static int cenaProgramu(String program) {
        if (program == null) return 0;
        switch (program) {
            case "Základní": return 100;
            case "Standard": return 200;
            case "Premium":  return 300;
            default:         return 0;
        }
    }

    public int getCelkovaCena() {
        return cenaProgramu(program) + (vosk ? 50 : 0);
    }

    public String getSpz() { return spz; }
    public String getProgram() { return program; }
    public boolean isVosk() { return vosk; }

    @Override
    public String toString() {
        return spz + " – " + program + (vosk ? " + vosk" : "") + " (" + getCelkovaCena() + " Kč)";
    }
}
