package ApplicationUfc;

public class Combattant {

    private String identifiant;
    private String nom;
    private String prenom;
    private String nomCombattant;
    private double poids;
    private String[] titres;

    public Combattant(String identifiant, String nom, String prenom, String nomCombattant, double poids, String[] titres) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.prenom = prenom;
        this.nomCombattant = nomCombattant;
        this.poids = poids;
        this.titres = titres;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNomCombattant() {
        return nomCombattant;
    }

    public double getPoids() {
        return poids;
    }

    public String[] getTitres() {
        return titres;
    }
}
