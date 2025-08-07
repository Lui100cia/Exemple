package ApplicationUfc;

public class Ligue {

    private String nom;
    private String[] combatants;
    private String matches;

    public Ligue(String nom, String[] combatants, String matches) {
        this.nom = nom;
        this.combatants = combatants;
        this.matches = matches;
    }

    public String getNom() {
        return nom;
    }

    public String[] getCombatants() {
        return combatants;
    }

    public String getMatches() {
        return matches;
    }

}
