package pkgPojetBunker;

public class Ouvrier extends Maintenance{
    protected String typeTravail;
    protected int nbrSecteurActif;
    protected String quartDeTravailAssigner;


    public Ouvrier(int matricule,String nom, String prenom, String sexe, int year, int month, int day, String alive,
            String nomSecteur, String typeTravail, int nbrSecteurActif, String quartDeTravailAssigner) {
        super(matricule,nom, prenom, sexe, year, month, day, alive, nomSecteur);
        this.typeTravail = typeTravail;
        this.nbrSecteurActif = nbrSecteurActif;
        this.quartDeTravailAssigner = quartDeTravailAssigner;
    }
    public Ouvrier() {
        super();
        this.typeTravail = "";
        this.nbrSecteurActif = 0 ;
        this.quartDeTravailAssigner = "non-assigner";
    }



    public String getTypeTravail() {
        return typeTravail;
    }
    public void setTypeTravail(String typeTravail) {
        if (typeTravail.trim().equals(""))
            throw new IllegalArgumentException("Le type de travail ne peut être vide.");
        else
        this.typeTravail = typeTravail;
    }
    public int getNbrSecteurActif() {
        return nbrSecteurActif;
    }
    public void setNbrSecteurActif(int nbrSecteurActif) {
        if (nbrSecteurActif < 1) {
            nbrSecteurActif = 1;
        }
        this.nbrSecteurActif = nbrSecteurActif;
    }
    public String getQuartDeTravailAssigner() {
        return quartDeTravailAssigner;
    }
    public void setQuartDeTravailAssigner(String quartDeTravailAssigner) {
        if (quartDeTravailAssigner.trim().equals(""))
            throw new IllegalArgumentException("Le quart de travail ne peut être vide.");
        else if (quartDeTravailAssigner == "minuit-8") {
            quartDeTravailAssigner = "minuit-8";
        } else if (quartDeTravailAssigner == "8-4") {
            quartDeTravailAssigner = "8-4";
        } else if (quartDeTravailAssigner == "4-minuit"){
            quartDeTravailAssigner = "4-minuit";
        } else {
            quartDeTravailAssigner = "non-assigner";
        }
        this.quartDeTravailAssigner = quartDeTravailAssigner;
    }



    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((typeTravail == null) ? 0 : typeTravail.hashCode());
        result = prime * result + nbrSecteurActif;
        result = prime * result + ((quartDeTravailAssigner == null) ? 0 : quartDeTravailAssigner.hashCode());
        return result;
    }
    
    public boolean equals(Ouvrier ouvrier) {
        return super.equals(ouvrier) && ouvrier.typeTravail.equals(this.typeTravail) && this.nbrSecteurActif == ouvrier.getNbrSecteurActif() &&ouvrier.quartDeTravailAssigner.equals(this.quartDeTravailAssigner);
    }
    @Override
    public String toString() {
        return super.toString() + ".\n Voici son type de travail : " + typeTravail + ", ceci le nombre de secteur d'ont il est actif : " + nbrSecteurActif
                + ", voici le quart de travail lui etant attire" + quartDeTravailAssigner + ".";
    }

    
    
    
}
