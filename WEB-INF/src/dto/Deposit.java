package dto;

import java.sql.Date;

public class Deposit {
    private int id;
    private int userId;
    private int pointId;
    private int wasteTypeId;
    private int poids;
    private Date datedepot;
    private Boolean collecte;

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

    public void merge(Deposit existingDeposit){
        if(this.id == 0){
            this.id = existingDeposit.getId();

        }
        if (this.userId == 0) {
            this.userId = existingDeposit.getUserId();
        }
        if (this.pointId == 0) {
            this.pointId = existingDeposit.getPointId();
        }
        if (this.wasteTypeId == 0) {
            this.wasteTypeId = existingDeposit.getWasteTypeId();
        }
        if(this.poids == 0){
            this.poids = existingDeposit.getPoids();
        }

        if(this.datedepot == null){
        this.datedepot = existingDeposit.getDatedepot();
        }

        if(this.collecte == null){
            this.collecte = existingDeposit.isCollecte();

        }

    }

    
    
}
