package org.example.model;

public class EmissionFactor {
    private String id;
    private double ttw; // Tank-to-Wheel
    private double wtt; // Well-to-Tank
    private double wtw; // Well-to-Wheel (Total)

    public EmissionFactor(String id, double ttw, double wtt) {
        if (ttw < 0 || wtt < 0) {
            throw new IllegalArgumentException("Emission values cannot be negative.");
        }
        this.id = id;
        this.ttw = ttw;
        this.wtt = wtt;
        // Calculation of WTW automatically
        this.wtw = this.ttw + this.wtt;
    }

    public String getId() { return id; }
    public double getTtw() { return ttw; }
    public double getWtt() { return wtt; }
    public double getWtw() { return wtw; }
}