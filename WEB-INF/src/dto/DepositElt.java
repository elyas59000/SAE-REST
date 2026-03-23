package dto;

public class DepositElt {
    private String nomDechet;
    private String adresse;

    public DepositElt(){}

    public DepositElt(String nomDechet, String adresse) {
        this.nomDechet = nomDechet;
        this.adresse = adresse;
    }

    public String getNomDechet() {
        return nomDechet;
    }

    public String getAdresse() {
        return adresse;
    }

    
}
