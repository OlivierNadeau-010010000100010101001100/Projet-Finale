package pkgPojetBunker;
public abstract class ForceSecurite extends PersonnelBunker{
    
    protected String grade;
    protected String arme;
    protected String poste;
    protected int anneeService;

    
    // constructeurs
    public ForceSecurite(int matricule,String nom, String prenom, String sexe, int year, int month, int day,
            String alive, String grade, String arme, String poste, int anneeService) {
        super(matricule,nom, prenom, sexe, year, month, day, alive);
        this.grade = grade;
        this.arme = arme;
        this.poste = poste;
        this.anneeService = anneeService;
    }
    public ForceSecurite() {
        super();
        this.grade = "Private";
        this.arme = "poings";
        this.poste = "Agent de sécurité";
        this.anneeService = 0;
    }

    // set et gets
    public String getGrade() {
        return grade;
    }
    public void setGrade(String grade) {
        if (grade.trim().equals(""))
            throw new IllegalArgumentException("Le grade de ne peut être vide.");
        else
        this.grade = grade;
    }

    public String getArme() {
        return arme;
    }
    public void setArme(String arme) {
        if (arme.trim().equals(""))
            throw new IllegalArgumentException("La section de l'arme ne peut être vide.");
        else
        this.arme = arme;
    }

    public String getPoste() {
        
        return poste;
    }
    public void setPoste(String poste) {
        if (poste.trim().equals(""))
            throw new IllegalArgumentException("Le titre de l'administrateur ne peut être vide.");
        else
        this.poste = poste;
    }
    
    public int getAnneeService() {
        return anneeService;
    }
    public void setAnneeService(int anneeService) {
        if (anneeService < 0) {
            anneeService = 1;
        }
        this.anneeService = anneeService;
    }

    

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((grade == null) ? 0 : grade.hashCode());
        result = prime * result + ((arme == null) ? 0 : arme.hashCode());
        result = prime * result + ((poste == null) ? 0 : poste.hashCode());
        result = prime * result + anneeService;
        return result;
    }
    

    public boolean equals(ForceSecurite forceSecurite) {
        return super.equals(forceSecurite) && forceSecurite.grade.equals(this.grade) && forceSecurite.arme.equals(this.arme) && forceSecurite.poste.equals(this.poste) && this.anneeService == forceSecurite.getAnneeService();
    }


    @Override
    public String toString() {
        return super.toString() + ".\n Le grade de ce survivant est : " + grade + ", son arme est : " + arme + ", son poste est : " + poste + ", il a servis : "
                + anneeService + " annee dans les forces de securite";
    }

    
    
}
