package pkgPojetBunker;

import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;

public class Ingenieur extends Maintenance{
    protected String specialiter;
    protected int annee;
    protected int mois;
    protected int jour;
    protected GregorianCalendar dateGraduation;
    protected String niveauEtude;


    public Ingenieur(int matricule,String nom, String prenom, String sexe, int year, int month, int day, String alive,
            String nomSecteur, String specialiter, int annee, int mois, int jour, String niveauEtude) {
        super(matricule,nom, prenom, sexe, year, month, day, alive, nomSecteur);
        this.specialiter = specialiter;
        this.dateGraduation = new GregorianCalendar(annee,mois,jour);
        this.niveauEtude = niveauEtude;
    }
    public Ingenieur() {
        super();
        this.specialiter = "non-spécialisé";
        this.dateGraduation = new GregorianCalendar();
        this.niveauEtude = "non-mentionné";
    }


    public String getSpecialiter() {
        return specialiter;
    }
    public void setSpecialiter(String specialiter) {
        if (specialiter.trim().equals(""))
            throw new IllegalArgumentException("Le nom du secteur actif ne peut être vide.");
        else
        this.specialiter = specialiter;
    }
    public int getAnnee() {
        return annee;
    }
    public void setAnnee(int annee) {
        if (annee < 1) {
            annee = 1;
        }
        this.annee = annee;
    }
    public int getMois() {
        return mois;
    }
    public void setMois(int mois) {
        if (mois < 1) {
            mois = 1;
        } else if (mois > 12) {
            mois = 12;
        }
        this.mois = mois;
    }
    public int getJour() {
        return jour;
    }
    public void setJour(int jour) {
        if (jour < 1) {
            jour = 1;
        } else if (jour > 31) {
            jour = 31;
        }
        this.jour = jour;
    }
    public GregorianCalendar getDateGraduation() {
        return dateGraduation;
    }
    public void setDateGraduation(GregorianCalendar dateGraduation) {
        this.dateGraduation = dateGraduation;
    }
    public String getNiveauEtude() {
        return niveauEtude;
    }
    public void setNiveauEtude(String niveauEtude) {
        niveauEtude = niveauEtude.trim();
        if (niveauEtude.equals("")) {
            throw new IllegalArgumentException("Le niveau d'etude ne peut être vide.");
        } else {
            // si tout correspond, alors on decend au niveau étude (switch case de ouf)
            switch (niveauEtude) {
                case "secondaire":
                case "cegep":
                case "universite":
                    this.niveauEtude = niveauEtude;
                    break;
                default:
                    this.niveauEtude = "autre institution";
                    break;
            }
        }
    }
    


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((specialiter == null) ? 0 : specialiter.hashCode());
        result = prime * result + annee;
        result = prime * result + mois;
        result = prime * result + jour;
        result = prime * result + ((dateGraduation == null) ? 0 : dateGraduation.hashCode());
        result = prime * result + ((niveauEtude == null) ? 0 : niveauEtude.hashCode());
        return result;
    }
    
    public boolean equals(Ingenieur ingenieur) {
        return super.equals(ingenieur) && ingenieur.specialiter.equals(this.specialiter) && ingenieur.dateGraduation.equals(this.dateGraduation) && ingenieur.niveauEtude.equals(this.niveauEtude);
    }
    @Override
    public String toString() {
        // Source : https://stackoverflow.com/questions/28616835/how-to-format-date-using-simpledateformat
        SimpleDateFormat retourGregorian = new SimpleDateFormat("yyyy-MM-dd");
        String dateGraduation = retourGregorian.format(dateNaissance.getTime());

        return super.toString() + ".\n Voici sa specialiter : " + specialiter
                + ", Il a graduer en : " + dateGraduation + ", voici son niveau d'etude : " + niveauEtude + ".";
    }
}
