package pkgPojetBunker;

public class Milice extends ForceSecurite {
    
    protected int nbrPlaintes;

    public Milice(int matricule,String nom, String prenom, String sexe, int year, int month, int day, String alive,
            String grade, String arme, String poste, int anneeService, int nbrPlaintes) {
        super(matricule,nom, prenom, sexe, year, month, day, alive, grade, arme, poste, anneeService);
        this.nbrPlaintes = nbrPlaintes;
    }

    public Milice() {
        super();
        this.nbrPlaintes = 0;
    }

    public int getNbrPlaintes() {
        return nbrPlaintes;
    }

    public void setNbrPlaintes(int nbrPlaintes) {
        if (nbrPlaintes < 0) {
            nbrPlaintes = 0;
        }
        this.nbrPlaintes = nbrPlaintes;
    }

    

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + nbrPlaintes;
        return result;
    }

    
    public boolean equals(Milice milice) {
        return super.equals(milice) && this.nbrPlaintes == milice.getNbrPlaintes();
    }

    @Override
    public String toString() {
        return super.toString() + ".\n Il a recu un total de : " + nbrPlaintes + " plaintes.";
    }
}
