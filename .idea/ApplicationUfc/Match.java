package ApplicationUfc;

public class Match {

    private String identifiant;
    private String date;
    private String lieu;

    public Match(String identifiant, String date, String lieu) {
        this.identifiant = identifiant;
        this.date = date;
        this.lieu = lieu;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public String getDate() {
        return date;
    }

    public String getLieu() {
        return lieu;
    }

    private String type;

    public Match(String identifiant, String date, String lieu, String type) {
        this.identifiant = identifiant;
        this.date = date;
        this.lieu = lieu;
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type.equals("amical") || type.equals("officiel") || type.equals("titre")) {
            this.type = type;
        } else {
            throw new IllegalArgumentException("Type de match invalide. Utilisez 'amical', 'officiel' ou 'titre'.");
        }
    }

    public void terminer() {

    }

}
