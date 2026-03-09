package dto;

public class WasteType {

    private int id;
    private String nom;
    private int pointsPerKilo;

    public WasteType(){}

    public WasteType(int id, String nom, int pointsPerKilo) {
        this.id = id;
        this.nom = nom;
        this.pointsPerKilo = pointsPerKilo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public int getPointsPerKilo() {
        return pointsPerKilo;
    }

    @Override
    public String toString() {
        return "WasteType [id=" + id + ", nom=" + nom + ", pointsPerKilo=" + pointsPerKilo + "]";
    }

    

    
    
    
}
