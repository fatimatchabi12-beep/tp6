package tp6;

public class Livre {
    String isbn;
    String titre;
    String auteur;
    int annee;

    public Livre(String isbn, String titre, String auteur, int annee) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitre() {
        return titre;
    }

    @Override
    public String toString() {
        return isbn + " - " + titre + " - " + auteur + " - " + annee;
    }
}
