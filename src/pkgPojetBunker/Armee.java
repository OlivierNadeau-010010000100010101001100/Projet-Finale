package pkgPojetBunker;

import java.util.Arrays;

public class Armee extends ForceSecurite {
    protected int nbrSortie;
    protected int nbrVictimes;
    protected int[] matriculeSousOrdres;

    
    // contructeur
    public Armee(int matricule,String nom, String prenom, String sexe, int year, int month, int day, String alive,
            String grade, String arme, String poste, int anneeService, int nbrSortie, int nbrVictimes,
            int[] matriculeSousOrdres) {
        super(matricule,nom, prenom, sexe, year, month, day, alive, grade, arme, poste, anneeService);
        this.nbrSortie = nbrSortie;
        this.nbrVictimes = nbrVictimes;
        this.matriculeSousOrdres = matriculeSousOrdres;
    }
    public Armee() {
        super();
        this.nbrSortie = 0;
        this.nbrVictimes = 0;
        this.matriculeSousOrdres = new int [5];
    }

    
    public int getNbrSortie() {
        return nbrSortie;
    }
    public void setNbrSortie(int nbrSortie) {
        if (nbrSortie < 0) {
            nbrSortie = 0;
        }
        this.nbrSortie = nbrSortie;
    }
    public int getNbrVictimes() {
        return nbrVictimes;
    }
    public void setNbrVictimes(int nbrVictimes) {
        if (nbrVictimes < 0) {
            nbrVictimes = 0;
        }
        this.nbrVictimes = nbrVictimes;
    }
    public int[] getMatriculeSousOrdres() {
        return matriculeSousOrdres;
    }
    public void setMatriculeSousOrdres(int[] matriculeSousOrdres) {
        this.matriculeSousOrdres = matriculeSousOrdres;
    }


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + nbrSortie;
        result = prime * result + nbrVictimes;
        result = prime * result + Arrays.hashCode(matriculeSousOrdres);
        return result;
    }
    

    public boolean equals(Armee armee) {
        return super.equals(armee) && this.nbrSortie == armee.getNbrSortie() && this.nbrVictimes == armee.getNbrVictimes() && Arrays.equals(this.matriculeSousOrdres, armee.getMatriculeSousOrdres());
    }
    
    @Override
    public String toString() {
        return super.toString() + ".\n Il a fait un total de : " + nbrSortie + "sorties , son nombre de victimes est : " + nbrVictimes + ", les matricule suivants sont sous ses ordres : "
                + Arrays.toString(matriculeSousOrdres) + ".";
    } 

    
}
