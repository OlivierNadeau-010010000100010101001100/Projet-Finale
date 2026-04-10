package pkgPojetBunker;

import java.util.Arrays;

public class Scientifiques extends Gestionnaire{
    protected int nbrProjets;
    protected String[] listeProjet;


    public Scientifiques(int matricule,String nom, String prenom, String sexe, int year, int month, int day, String alive,
            int nbrEmployer, String secteur, int nbrProjets, String[] listeProjet) {
        super(matricule,nom, prenom, sexe, year, month, day, alive, nbrEmployer, secteur);
        this.nbrProjets = nbrProjets;
        this.listeProjet = listeProjet;
    }

    public Scientifiques() {
        super();
        this.nbrProjets = 0;
        this.listeProjet = new String [3];
    }

    
    public int getNbrProjets() {
        return nbrProjets;
    }
    public void setNbrProjets(int nbrProjets) {
        if (nbrProjets < 0) {
            nbrProjets = 0;
        }
        this.nbrProjets = nbrProjets;
    }
    public String[] getListeProjet() {
        return listeProjet;
    }
    public void setListeProjet(String[] listeProjet) {

        // s'il reçois un tableau plus grand que ce qui lui est demander (3), il ne fait que prendre les 3 premiers résultats
        if (listeProjet.length > 3) {
            System.out.print("ERREUR - le tableau est trop long, il ne peut acceuillir que 3 nom de projets");
            listeProjet = Arrays.copyOf(listeProjet, 3);
        }

        this.listeProjet = listeProjet;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + nbrProjets;
        result = prime * result + Arrays.hashCode(listeProjet);
        return result;
    }

    public boolean equals(Scientifiques scientifiques) {
        return super.equals(scientifiques) && this.nbrProjets == scientifiques.getNbrProjets() && Arrays.equals(this.listeProjet, scientifiques.listeProjet);
    }

    @Override
    public String toString() {
        return super.toString() + ".\n Il a un total de " + nbrProjets + " projets lui etant attitre par les administrateurs, voici le nom des projets en cours : " + Arrays.toString(listeProjet) + ".";
    }

    

    
}
