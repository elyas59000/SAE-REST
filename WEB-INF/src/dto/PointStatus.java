package dto;

public class PointStatus {

    private int id;
    private String adresse;
    private double remplissage;
    private boolean full;

    public PointStatus(){}

    public PointStatus(int id, String adresse, double remplissage, boolean full) {
        this.id = id;
        this.adresse = adresse;
        this.remplissage = remplissage;
        this.full = full;
    }

    public int getId() {
        return id;
    }

    public String getAdresse() {
        return adresse;
    }

    public double getRemplissage() {
        return remplissage;
    }

    public boolean isFull() {
        return full;
    }
    
    
}
