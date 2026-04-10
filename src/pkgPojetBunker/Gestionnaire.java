package pkgPojetBunker;

import java.util.Objects;

public abstract class Gestionnaire extends PersonnelBunker implements Secteur {
    protected int nbrEmployer;
    protected String nomSecteur;

    public Gestionnaire(int matricule,String nom, String prenom, String sexe, int year, int month, int day, String alive,
                        int nbrEmployer, String nomSecteur) {
        super(matricule,nom, prenom, sexe, year, month, day, alive);
        this.nbrEmployer = nbrEmployer;
        this.nomSecteur = nomSecteur;
    }

    public Gestionnaire() {
        super();
        this.nbrEmployer = 0;
        this.nomSecteur = null;
    }

    public int getNbrEmployer() {
        return nbrEmployer;
    }

    public void setNbrEmployer(int nbrEmployer) {
        if (nbrEmployer < 0) {
            nbrEmployer = 0;
        }
        this.nbrEmployer = nbrEmployer;
    }

    @Override
    public String getNomSecteur() {
        return nomSecteur;
    }
    
    // Implémentation de la méthode setNomSecteur
    @Override
    public void setNomSecteur(String nomSecteur) {
        this.nomSecteur = nomSecteur;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + nbrEmployer;
        result = prime * result + ((nomSecteur == null) ? 0 : nomSecteur.hashCode());
        return result;
    }

    
    public boolean equals(Gestionnaire gestionnaire) {
        return super.equals(gestionnaire) && this.nbrEmployer == gestionnaire.getNbrEmployer() && Objects.equals(this.nomSecteur, gestionnaire.nomSecteur);
    }

    @Override
    public String toString() {
        return super.toString()+ ".\n Le nombre d'employe attitrer est de : " + nbrEmployer + ", celui-ci travaille dans le secteur : " + nomSecteur;
    }

    
    
}
