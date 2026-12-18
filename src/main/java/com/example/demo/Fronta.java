package com.example.demo;

public class Fronta {
    private final int kapacita = 5;
    private Automobil[] pole = new Automobil[kapacita];
    private int front = 0;
    private int size = 0;

    public void vloz(Automobil a) {
        if (jePlna()) throw new FrontaSizeException("Fronta je plná");
        pole[(front + size) % kapacita] = a;
        size++;
    }

    public Automobil odeber() {
        if (jePrazdna()) throw new FrontaSizeException("Fronta je prázdná");
        Automobil a = pole[front];
        pole[front] = null;
        front = (front + 1) % kapacita;
        size--;
        return a;
    }

    public Automobil prvni() {
        if (jePrazdna()) throw new FrontaSizeException("Fronta je prázdná");
        return pole[front];
    }

    public boolean jePrazdna() { return size == 0; }

    public boolean jePlna() { return size == kapacita; }

    public int velikost() { return size; }

    public void vymaz() {
        pole = new Automobil[kapacita];
        front = 0;
        size = 0;
    }
}
