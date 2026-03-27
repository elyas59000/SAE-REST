package dto;

import java.sql.Date;

public class Deposit {
    private int id;
    private int userId;
    private int pointId;
    private int wasteTypeId;
    private int poids;
    private Date datedepot;
    private boolean collecte;

    public Deposit(){}

    public Deposit(int id, int userId, int pointId, int wasteTypeId, int poids, Date datedepot, boolean collecte) {
        this.id = id;
        this.userId = userId;
        this.pointId = pointId;
        this.wasteTypeId = wasteTypeId;
        this.poids = poids;
        this.datedepot = datedepot;
        this.collecte = collecte;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public int getPointId() {
        return pointId;
    }

    public int getWasteTypeId() {
        return wasteTypeId;
    }

    public int getPoids() {
        return poids;
    }

    public Date getDatedepot() {
        return datedepot;
    }

    public boolean isCollecte() {
        return collecte;
    }

    public void setId(int id){
        this.id = id;
    }

    
    
}
