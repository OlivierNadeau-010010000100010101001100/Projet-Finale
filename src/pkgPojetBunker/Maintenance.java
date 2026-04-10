package pkgPojetBunker;

import java.util.Objects;

public abstract class Maintenance extends PersonnelBunker implements Secteur {
    protected String nomSecteur;

    public Maintenance(int matricule,String nom, String prenom, String sexe, int year, int month, int day, String alive,
                       String nomSecteur) {
        super(matricule,nom, prenom, sexe, year, month, day, alive);
        this.nomSecteur = nomSecteur;
    }

    public Maintenance() {
        super();
        this.nomSecteur = null;
    }

    public String getNomSecteur() {
        return nomSecteur;
    }

    public void setNomSecteur(String nomSecteur) {
        if (nomSecteur.trim().equals(""))
            throw new IllegalArgumentException("Le nom du secteur ne peut être vide.");
        else
        this.nomSecteur = nomSecteur;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((nomSecteur == null) ? 0 : nomSecteur.hashCode());
        return result;
    }

    
    public boolean equals(Maintenance maintenance) {
        return super.equals(maintenance) && Objects.equals(this.nomSecteur, maintenance.nomSecteur);
    }

    @Override
    public String toString() {
        return super.toString() + ".\n Il est attitrer au secteur : " + nomSecteur;
    }
}