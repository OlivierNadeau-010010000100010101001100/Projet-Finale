package pkgPojetBunker;

import java.util.*;
import java.io.*;
import java.text.*;

public abstract class PersonnelBunker implements Serializable{
    protected static int matriculePrecedent;
    protected int matricule;
    protected String nom;
    protected String prenom;
    protected String sexe;
    protected GregorianCalendar dateNaissance;
    protected String alive;

    static{
        matriculePrecedent = 1;
    }
    // constructeurs
    public PersonnelBunker(int matricule,String nom, String prenom, String sexe, int year, int month, int day, String alive) {
        this.matricule = matricule; 
        matriculePrecedent = matricule;   
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.dateNaissance = new GregorianCalendar(year,month,day);
        this.alive = alive;
    }
    
    public PersonnelBunker() {
        this.matricule = matriculePrecedent++;
        this.nom = "none";
        this.prenom = "none";
        this.sexe = "Unknown";
        this.dateNaissance = new GregorianCalendar();
        this.alive = "Oui";
    }




    // set et get
    public int getMatricule() {
        return matricule;
    }
    public void setMatricule(int matricule) {
        this.matricule = matricule;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        if (nom.trim().equals(""))
            throw new IllegalArgumentException("Le nom ne peut être vide.");
        else
        this.nom = nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public void setPrenom(String prenom) {
        if (prenom.trim().equals(""))
            throw new IllegalArgumentException("Le prenom ne peut être vide.");
        else
        this.prenom = prenom;
    }
    public String getSexe() {
        return sexe;
    }
    public void setSexe(String sexe) {
        if (sexe.trim().equals(""))
            throw new IllegalArgumentException("Le sexe ne peut être vide.");
        else
        this.sexe = sexe;
    }

    public GregorianCalendar getDateNaissance() {
        return dateNaissance;
    }
    public void setDateNaissance(int annee, int mois, int jour) {
        if (jour > 31) {
            jour = 31;
        } else if (jour < 1){
            jour = 1;
        }

        if (mois > 12) {
            mois = 12;
        } else if (mois < 1) {
            mois = 1;
        }

        if (annee < 1) {
            annee = 1;
        }

        this.dateNaissance = new GregorianCalendar(annee,mois,jour);
    }
    public String isAlive() {
        return alive;
    }
    public void setAlive(String alive) {
        if (alive.trim().equals(""))
            throw new IllegalArgumentException("Champ vivant non-sélectionné.");
        else 
        this.alive = alive;
    }

    

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + matricule;
        result = prime * result + ((nom == null) ? 0 : nom.hashCode());
        result = prime * result + ((prenom == null) ? 0 : prenom.hashCode());
        result = prime * result + ((sexe == null) ? 0 : sexe.hashCode());
        result = prime * result + ((dateNaissance == null) ? 0 : dateNaissance.hashCode());
        result = prime * result + ((alive == null) ? 0 : alive.hashCode());
        return result;
    }

    public boolean equals(PersonnelBunker personnelBunker) {
        return this.matricule == personnelBunker.getMatricule() && personnelBunker.nom.equals(this.nom) && personnelBunker.prenom.equals(this.prenom) && personnelBunker.sexe.equals(this.sexe) && personnelBunker.dateNaissance.equals(this.dateNaissance) && this.alive == personnelBunker.isAlive();
    }

    
    public String toString() {
        // Source : https://stackoverflow.com/questions/28616835/how-to-format-date-using-simpledateformat
        SimpleDateFormat retourGregorian = new SimpleDateFormat("yyyy-MM-dd");
        String dateString = retourGregorian.format(dateNaissance.getTime());
        return  "Le matricule de la personne est : " + matricule + ", son nom est : " + nom + ", son prenom est : " + prenom + ", il est de sexe : " + sexe
                + ", sa date de naissance est : " + dateString + ", est-ce-que cette personne est vivante ? : " + alive;
    }
}

