package pkgPojetBunker;

public class Administrateurs extends Gestionnaire{
    protected String projetAffecter;
    protected String titre;
    public Administrateurs(int matricule,String nom, String prenom, String sexe, int year, int month, int day, String alive,
            int nbrEmployer, String nomSecteur, String projetAffecter, String titre) {
        super(matricule,nom, prenom, sexe, year, month, day, alive, nbrEmployer, nomSecteur);
        this.projetAffecter = projetAffecter;
        this.titre = titre;
    }
    public Administrateurs() {
        super();
        this.projetAffecter = "aucun";
        this.titre = "non-existant";
    }

    
    public String getProjetAffecter() {
        return projetAffecter;
    }
    public void setProjetAffecter(String projetAffecter) {
        if (projetAffecter.trim().equals(""))
            throw new IllegalArgumentException("Le nom du projet affecter ne peut être vide.");
        else
        this.projetAffecter = projetAffecter;
    }
    public String getTitre() {
        return titre;
    }
    public void setTitre(String titre) {
        if (titre.trim().equals(""))
            throw new IllegalArgumentException("Le titre de l'administrateur ne peut être vide.");
        else
        this.titre = titre;
    }
    
    

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((projetAffecter == null) ? 0 : projetAffecter.hashCode());
        result = prime * result + ((titre == null) ? 0 : titre.hashCode());
        return result;
    }

    
    public boolean equals(Administrateurs administrateurs) {

        return super.equals(administrateurs) &&  administrateurs.projetAffecter.equals(this.projetAffecter) && administrateurs.titre.equals(this.titre);
    }

    @Override
    public String toString() {
        return super.toString() + ".\n Le nom du projet affecte est : " + projetAffecter + ", son titre est : " + titre + ".";
    }

    

    
}
