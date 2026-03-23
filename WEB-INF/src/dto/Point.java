package dto;

import java.util.ArrayList;
import java.util.List;

public class Point {

    private int id;
    private String adresse;
    private int capaciteMax;
    private List<WasteType> acceptedTypes;

    public Point(){}


    public Point(int id, String adresse, int capaciteMax, List<WasteType> acceptedTypes ) {
        this.id = id;
        this.adresse = adresse;
        this.capaciteMax = capaciteMax;
        this.acceptedTypes = acceptedTypes;
    }

    public Point(int id, String adresse, int capaciteMax) {
        this(id,adresse,capaciteMax,new ArrayList<WasteType>());
    }


    public int getId() {
        return id;
    }

    public String getAdresse() {
        return adresse;
    }

    public int getCapaciteMax() {
        return capaciteMax;
    }

    public List<WasteType> getAcceptedTypes() {
        return acceptedTypes;

    }

    public void setId(int id){
        this.id = id;
    }

    

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }


    public void setCapaciteMax(int capaciteMax) {
        this.capaciteMax = capaciteMax;
    }


    public void setAcceptedTypes(List<WasteType> acceptedTypes) {
        this.acceptedTypes = acceptedTypes;
    }


    @Override
    public String toString() {
        return "CollectionPoint [id=" + id + ", adresse=" + adresse + ", capaciteMax=" + capaciteMax + "]";
    }
    

    
}
