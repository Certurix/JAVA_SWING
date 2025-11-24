public class Livre {
    String code;
    String titre;
    String auteur;
    int nbTotal;
    int nbDispo;

    public Livre(String code, String titre, String auteur, int nbTotal, int nbDispo) {
        this.code = code;
        this.titre = titre;
        this.auteur = auteur;
        this.nbTotal = nbTotal;
        this.nbDispo = nbDispo;
    }

    @Override
    public String toString() {
        return titre;
    }
}
