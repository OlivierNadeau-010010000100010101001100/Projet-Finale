package pkgTestProjetBunker;
import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// import les packages
import pkgPojetBunker.*;


public class TestBunkerBkp {
    public static void main(String[] args) throws Exception{
        
        // Mettre le path dans une chaîne (réutilisation)
        String lib = "lib/";


        // *****************************************************************************************

        // Musique de background, Source : https://youtu.be/DkQFO6IMwi8?si=cLfuCQWlx2IzUCvn
        List<String> musicAJouer = new ArrayList<>();
        musicAJouer.add("etc/Music/Wanderer.wav");
        musicAJouer.add("etc/Music/CountryRoads.wav");
        musicAJouer.add("etc/Music/BigIron.wav");

        try {
            Thread essaimusic = new Thread(() -> {
                try {
                    for (String music : musicAJouer) {
                        System.out.println("Playing: " + music);
                        playMusic(music);
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            });
            essaimusic.start();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // *****************************************************************************************

        // Création des listes pour stocker
        List<Object> listeForceSecurite = new ArrayList<>();
        List<Object> listeGestion = new ArrayList<>();
        List<Object> listeMaintenance = new ArrayList<>();

        // Englober tout le monde dans une seule map
        Map<Integer, Object> tousLesSurvivant = deSerialisationMap(lib);
        if (tousLesSurvivant == null) {
            tousLesSurvivant = new HashMap<>();
        }


        // *******************************************************************************************************************************
        // Le frame principal
        JFrame leFrame = new JFrame("Fallout Shelter");
        leFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        leFrame.setSize(1100, 700);

        // Initialiser la barre de navigation
        JMenuBar menuNavBar = new JMenuBar();
        // Liste des menus déroulants du programme
        JMenu survivantDropdown = new JMenu("Actions Survivants");
        JMenu entrerDropdown = new JMenu("Entrer dans le bunker");
        JMenu saveAndExitDropdown = new JMenu("Save and exit");

        // Items des options dans les menus déroulants
        JMenuItem itemCreationSurvivant = new JMenuItem("Créer un nouveau survivant");
        JMenuItem itemModifierSurvivant = new JMenuItem("Modifier un survivant");
        JMenuItem itemAfficherSurvivant = new JMenuItem("Afficher les survivants");
        JMenuItem itemSupprimerSurvivant = new JMenuItem("Supprimer un survivant");
        JMenuItem itemSaveAndExit = new JMenuItem("Sauvegarder et quitter");
        JMenuItem itemQuickCreationSurvivant = new JMenuItem("Création survivant rapide");
        JMenuItem itemSave = new JMenuItem("Sauvegarder");

        // Ajout des éléments au menu déroulant : Actions Survivants
        survivantDropdown.add(itemCreationSurvivant);
        survivantDropdown.add(itemQuickCreationSurvivant);
        survivantDropdown.add(itemSupprimerSurvivant);
        survivantDropdown.add(itemModifierSurvivant);

        // Ajout des éléments au menu déroulant : Enter dans le bunker
        entrerDropdown.add(itemAfficherSurvivant);

        // Ajout des éléments aux dernier menu déroulant : Save and exit
        saveAndExitDropdown.add(itemSave);
        saveAndExitDropdown.add(itemSaveAndExit);

        // Ajout dropdowns au Menu
        menuNavBar.add(survivantDropdown);
        menuNavBar.add(entrerDropdown);
        menuNavBar.add(saveAndExitDropdown);
        leFrame.setJMenuBar(menuNavBar);
        
        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        leFrame.add(scrollPane); // Ajout du JScrollPane à la frame
        
        // Utilisation d'un chemin relatif pour l'image de fond
        ImageIcon image = new ImageIcon("etc/vault.jpg");
        JLabel background = new JLabel(image);
        leFrame.setContentPane(background); // Utilisation de setContentPane pour ajouter l'image à la frame
        leFrame.setLayout(new BorderLayout()); // Spécification du BorderLayout pour la frame
        leFrame.setVisible(true);

        
        
        // *******************************************************************************************************************************
        
        // *******************************************************************************************************************************
        
        // *******************************************************************************************************************************
        // Actions
        // Création d'un survivant rapidement (par défault)
        Map<Integer, Object> finalTousLesSurvivant = tousLesSurvivant;
        itemQuickCreationSurvivant.addActionListener(e ->{
            afficherFromulaireQuick(leFrame, finalTousLesSurvivant, listeForceSecurite,listeGestion,listeMaintenance);
        });

        itemCreationSurvivant.addActionListener(e -> {
            afficherFormulaireBase(leFrame, finalTousLesSurvivant, listeForceSecurite, listeGestion, listeMaintenance);
        });

        itemSupprimerSurvivant.addActionListener(e -> {
            afficherFormulaireSuppression(leFrame, finalTousLesSurvivant);
        });
        

        itemModifierSurvivant.addActionListener(e -> {
            System.out.println("ERREUR - section pas encore codée :)");
        });
        

        




        itemAfficherSurvivant.addActionListener(e -> {
            System.out.println("Il y a présentement " + finalTousLesSurvivant.size()+ " survivants dans l'habrit, les voicis");
            for (Map.Entry<Integer, Object> entry : finalTousLesSurvivant.entrySet()) {

                
                Object survivor = entry.getValue();
                System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------");
                // Print survivor information
                System.out.println("Détails : " + survivor.toString());
                System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------");
            }

        });


        // sauvegarder et quitter
        itemSaveAndExit.addActionListener(e -> {
            sauvegardeFichier(leFrame, lib, listeForceSecurite, listeGestion,listeMaintenance);
            serialisationMap(finalTousLesSurvivant, lib);
            System.exit(0);
        });

        // sauvegarder dans txt, ne pas quitter
        itemSave.addActionListener(e -> {
            sauvegardeFichier(leFrame, lib, listeForceSecurite, listeGestion,listeMaintenance);
        });
        


    }

    public static void serialisationMap(Map<Integer, Object> mapDonnee, String lib) {
        try {
            FileOutputStream fichiersortie = new FileOutputStream(lib+"bunker.ser");
            ObjectOutputStream texteSortie = new ObjectOutputStream(fichiersortie);
            texteSortie.writeObject(mapDonnee);
            texteSortie.close();
            fichiersortie.close();
            System.out.println("Donnees bel et bien sauvegarder dans le fichier bunker.ser");
        } catch (Exception e) {
            System.out.print("ERREUR - une erreur s'est produite lors de la serialisation de la map");
        }
    }

    public static Map<Integer, Object> deSerialisationMap(String lib) {
        Map<Integer, Object> mapAllerChercher = null;
        try {
            FileInputStream nomFichierEntrant = new FileInputStream(lib+"bunker.ser");
            ObjectInputStream texteEntrant = new ObjectInputStream(nomFichierEntrant);
            mapAllerChercher = (Map<Integer, Object>) texteEntrant.readObject();
            texteEntrant.close();
            nomFichierEntrant.close();
            System.out.println("Donnees chargés avec success");
        } catch (Exception e) {
            System.out.println("ERREUR - La map n'as pas pus être de-serialiser, puisuqe celle-ci n'existe pas encore");
        }
        return mapAllerChercher;
    }




    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************


    public static void afficherFromulaireQuick(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, List<Object> listeForceSecurite, List<Object> listeGestion, List<Object> listeMaintenance){

        JFrame leFormulaireQuick = new JFrame("Création rapide survivant");
        leFormulaireQuick.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();

        // Sélection du type de travail du survivant
        panel.setLayout(new GridLayout(9, 2));

        
        JLabel labelChoix = new JLabel("Sélectionnez le type de travail du survivant :");
        JPanel panelChoix = new JPanel();
        ButtonGroup groupeChoix = new ButtonGroup();
        JRadioButton buttonMilice = new JRadioButton("Milice");
        JRadioButton buttonArmee = new JRadioButton("Armée");
        JRadioButton buttonScientifique = new JRadioButton("Scientifique");
        JRadioButton buttonAdministrateur = new JRadioButton("Administrateur");
        JRadioButton buttonIngenieur = new JRadioButton("Ingénieur");
        JRadioButton buttonOuvrier = new JRadioButton("Ouvrier");
        
        groupeChoix.add(buttonMilice);
        groupeChoix.add(buttonArmee);
        groupeChoix.add(buttonScientifique);
        groupeChoix.add(buttonAdministrateur);
        groupeChoix.add(buttonIngenieur);
        groupeChoix.add(buttonOuvrier);
        
        panelChoix.add(buttonMilice);
        panelChoix.add(buttonArmee);
        panelChoix.add(buttonScientifique);
        panelChoix.add(buttonAdministrateur);
        panelChoix.add(buttonIngenieur);
        panelChoix.add(buttonOuvrier);
        panel.add(labelChoix);
        panel.add(panelChoix);

        JButton submitButtonFormulaireQuick = new JButton("Soumettre");
        JButton annulerButtonFormulaireQuick = new JButton("Annuler");
        panel.add(submitButtonFormulaireQuick);
        panel.add(annulerButtonFormulaireQuick);
        
        leFormulaireQuick.add(panel);
        leFormulaireQuick.pack();
        leFormulaireQuick.setLocationRelativeTo(leFrame);
        leFormulaireQuick.setVisible(true);
        
        
        submitButtonFormulaireQuick.addActionListener(e ->{
            if (!champsQuick(buttonMilice, buttonArmee, buttonScientifique, buttonAdministrateur, buttonIngenieur, buttonOuvrier)) {
                JOptionPane.showMessageDialog(leFormulaireQuick, "Veuillez sélectionner un type de travail.", "Champs obligatoires manquants", JOptionPane.WARNING_MESSAGE);
                return; // Sortie de la méthode si aucun bouton n'est sélectionné
            }
            // Options
            if (buttonMilice.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Milice();
                System.out.println("Survivant milice creer avec succes");
                nouveauSurvivant.setMatricule(tousLesSurvivant.size()+1);
                tousLesSurvivant.put(tousLesSurvivant.size()+1, nouveauSurvivant);
                listeForceSecurite.add(nouveauSurvivant);
                
            } else if (buttonArmee.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Armee();
                System.out.println("Survivant armee creer avec succes");
                nouveauSurvivant.setMatricule(tousLesSurvivant.size()+1);
                tousLesSurvivant.put(tousLesSurvivant.size()+1, nouveauSurvivant);
                listeForceSecurite.add(nouveauSurvivant);
            } 
            else if (buttonAdministrateur.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Administrateurs(); 
                System.out.println("Survivant administrateur creer avec succes");
                nouveauSurvivant.setMatricule(tousLesSurvivant.size()+1);
                tousLesSurvivant.put(tousLesSurvivant.size()+1, nouveauSurvivant);   
                listeGestion.add(nouveauSurvivant);        
            }
            else if (buttonScientifique.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Scientifiques();
                System.out.println("Survivant scientifique creer avec succes");
                nouveauSurvivant.setMatricule(tousLesSurvivant.size()+1);
                tousLesSurvivant.put(tousLesSurvivant.size()+1, nouveauSurvivant);
                listeGestion.add(nouveauSurvivant);   
            }
            else if (buttonIngenieur.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Ingenieur();
                System.out.println("Survivant ingenieur creer avec succes");
                nouveauSurvivant.setMatricule(tousLesSurvivant.size()+1);
                tousLesSurvivant.put(tousLesSurvivant.size()+1, nouveauSurvivant);
                listeMaintenance.add(nouveauSurvivant);   
            }
            else if (buttonOuvrier.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Ouvrier();
                System.out.println("Survivant ouvrier creer avec succes");
                nouveauSurvivant.setMatricule(tousLesSurvivant.size()+1);
                tousLesSurvivant.put(tousLesSurvivant.size()+1, nouveauSurvivant);
                listeMaintenance.add(nouveauSurvivant);
            } else {
                JOptionPane.showMessageDialog(leFrame, "Aucune réponse entré, retour au menu principal !");
            }

            // Fermer le formulaire après soumission
        leFormulaireQuick.setVisible(false);
        // Réinitialisation des choiux après fermeture
        buttonMilice.setSelected(false);
        buttonArmee.setSelected(false);
        buttonScientifique.setSelected(false);
        buttonAdministrateur.setSelected(false);
        buttonIngenieur.setSelected(false);
        buttonOuvrier.setSelected(false);
        });

        annulerButtonFormulaireQuick.addActionListener(e-> {
            // Fermer le formulaire après soumission
            leFormulaireQuick.setVisible(false);
            // Réinitialisation des choiux après fermeture
            buttonMilice.setSelected(false);
            buttonArmee.setSelected(false);
            buttonScientifique.setSelected(false);
            buttonAdministrateur.setSelected(false);
            buttonIngenieur.setSelected(false);
            buttonOuvrier.setSelected(false);
        });


    }

    // Source chat gpt pour l'autocomplétion (les champs multiples) et stackOverflow pour l'idée : https://stackoverflow.com/questions/16877625/how-to-check-if-all-the-jtexfields-are-empty-or-not
    /*
     * Il prend tout les bouttons présents sur le forms en paramètre et regarde s'il sont empty(retorune un boolean), tant qu'il est false, le message d'erreur en JOptionPane s'affiche
     */
    public static boolean champsQuick(JRadioButton buttonMilice, JRadioButton buttonArmee, JRadioButton buttonScientifique, JRadioButton buttonAdministrateur, JRadioButton buttonIngenieur, JRadioButton buttonOuvrier) {
        if (!buttonMilice.isSelected() && !buttonArmee.isSelected() && !buttonScientifique.isSelected() && !buttonAdministrateur.isSelected() && !buttonIngenieur.isSelected() && !buttonOuvrier.isSelected()) {
            return false;
        }
        return true;
    }
    




    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************


    public static void afficherFormulaireBase(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, List<Object> listeForceSecurite, List<Object> listeGestion, List<Object> listeMaintenance){

        JFrame leFormulaireBase = new JFrame("Formulaire création survivant");
        leFormulaireBase.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();

        // Sélection du type de travail du survivant
        panel.setLayout(new GridLayout(9, 2));
        
        
        // Informations personnelles
        JLabel labelNom = new JLabel("Nom :");
        JTextField fieldNom = new JTextField(20);
        panel.add(labelNom);
        panel.add(fieldNom);
        
        JLabel labelPrenom = new JLabel("Prénom :");
        JTextField fieldPrenom = new JTextField(20);
        panel.add(labelPrenom);
        panel.add(fieldPrenom);
        
        JLabel labelSexe = new JLabel("Sexe :");
        JPanel panelSexe = new JPanel();
        ButtonGroup groupeSexe = new ButtonGroup();
        JRadioButton radioM = new JRadioButton("M");
        JRadioButton radioF = new JRadioButton("F");
        JRadioButton radioAutres = new JRadioButton("Autres");
        groupeSexe.add(radioM);
        groupeSexe.add(radioF);
        groupeSexe.add(radioAutres);
        panelSexe.add(radioM);
        panelSexe.add(radioF);
        panelSexe.add(radioAutres);
        panel.add(labelSexe);
        panel.add(panelSexe);
        
        JLabel labelDateNaissanceJour = new JLabel("Date de naissance (jour) :");
        JTextField  fieldDateNaissanceJour = new JTextField();
        panel.add(labelDateNaissanceJour);
        panel.add(fieldDateNaissanceJour);
        
        JLabel labelDateNaissanceMois = new JLabel("Date de naissance (mois) :");
        JTextField  fieldDateNaissanceMois = new JTextField (); // formate les valeurs optenues en nombre
        panel.add(labelDateNaissanceMois);
        panel.add(fieldDateNaissanceMois);
        
        JLabel labelDateNaissanceAnnee = new JLabel("Date de naissance (année) :");
        JTextField  fieldDateNaissanceAnnee = new JTextField ();
        panel.add(labelDateNaissanceAnnee);
        panel.add(fieldDateNaissanceAnnee);
        
        
        
        JLabel labelVivant = new JLabel("Ce survivant est-il vivant ? ");
        JPanel panelVivant = new JPanel();
        ButtonGroup groupeVivant = new ButtonGroup();
        JRadioButton radioVivantTrue = new JRadioButton("Oui");
        JRadioButton radioVivantFalse = new JRadioButton("Non");
        groupeVivant.add(radioVivantTrue);
        groupeVivant.add(radioVivantFalse);
        
        
        panelVivant.add(radioVivantTrue);
        panelVivant.add(radioVivantFalse);
        panel.add(labelVivant);
        panel.add(panelVivant);
        
        // Sélection du type de travail du survivant
        JLabel labelChoix = new JLabel("Sélectionnez le type de travail du survivant :");
        JPanel panelChoix = new JPanel();
        ButtonGroup groupeChoix = new ButtonGroup();
        JRadioButton buttonMilice = new JRadioButton("Milice");
        JRadioButton buttonArmee = new JRadioButton("Armée");
        JRadioButton buttonScientifique = new JRadioButton("Scientifique");
        JRadioButton buttonAdministrateur = new JRadioButton("Administrateur");
        JRadioButton buttonIngenieur = new JRadioButton("Ingénieur");
        JRadioButton buttonOuvrier = new JRadioButton("Ouvrier");
        
        groupeChoix.add(buttonMilice);
        groupeChoix.add(buttonArmee);
        groupeChoix.add(buttonScientifique);
        groupeChoix.add(buttonAdministrateur);
        groupeChoix.add(buttonIngenieur);
        groupeChoix.add(buttonOuvrier);
        
        panelChoix.add(buttonMilice);
        panelChoix.add(buttonArmee);
        panelChoix.add(buttonScientifique);
        panelChoix.add(buttonAdministrateur);
        panelChoix.add(buttonIngenieur);
        panelChoix.add(buttonOuvrier);
        panel.add(labelChoix);
        panel.add(panelChoix);

        JButton annulerButton = new JButton("Annuler");
        JButton submitButton = new JButton("Soumettre");
        panel.add(annulerButton);
        panel.add(submitButton);
        
        conventionAffichageFormulairesDeuxBouttons(leFormulaireBase, leFrame, panel, submitButton, annulerButton);

        
        submitButton.addActionListener(e -> {

            // Vérification des champs obligatoires
            if (!champsPersonnel(fieldNom, fieldPrenom, radioM, radioF, radioAutres, fieldDateNaissanceJour, fieldDateNaissanceMois, fieldDateNaissanceAnnee,
                    buttonMilice, buttonArmee, buttonScientifique, buttonAdministrateur, buttonIngenieur, buttonOuvrier)) {
                alertMessage(leFormulaireBase);
                return;
            }
        
            String sexe = "";
            if (radioM.isSelected()) {
                sexe = "M";
            } else if (radioF.isSelected()) {
                sexe = "F";
            } else if (radioAutres.isSelected()) {
                sexe = "X";
            }

            int jours = ValeurParserPerso(fieldDateNaissanceAnnee.getText(),1);
            int mois = ValeurParserPerso(fieldDateNaissanceAnnee.getText(),1);
            int annee = ValeurParserPerso(fieldDateNaissanceAnnee.getText(),2001);
        
            String vivant = "";
            if (radioVivantTrue.isSelected()) {
                vivant = "Oui";
            } else if (radioVivantFalse.isSelected()) {
                vivant = "Non";
            }
        
            // Récupérer les valeurs des champs de texte et les afficher
            if (buttonMilice.isSelected()) {
        
                // création de l'objet
                PersonnelBunker nouveauSurvivant = new Milice();
                int mat = tousLesSurvivant.size()+1;
                tousLesSurvivant.put(mat, nouveauSurvivant);
        
                // fonctions mettre attributs de base
                mettreAttributsBase(mat,nouveauSurvivant, fieldNom.getText(), fieldPrenom.getText(), sexe, annee, mois, jours, vivant);


                // Maintenant que afficherSecurite est terminé, vous pouvez passer à afficherMilice
                afficherMilice(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule(), listeForceSecurite);
                afficherSecurite(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule());
                
        
            } else if (buttonArmee.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Armee();
                int mat = tousLesSurvivant.size()+1;
                tousLesSurvivant.put(mat, nouveauSurvivant);
        
                // fonctions mettre attributs de base
                mettreAttributsBase(mat,nouveauSurvivant, fieldNom.getText(), fieldPrenom.getText(), sexe, annee, mois, jours, vivant);
        
                afficherArmee(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule(), listeForceSecurite);
                afficherSecurite(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule());
        
        
            }  else if (buttonScientifique.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Scientifiques();
                int mat = tousLesSurvivant.size()+1;
                tousLesSurvivant.put(mat, nouveauSurvivant);
        
                // fonctions mettre attributs de base
                mettreAttributsBase(mat,nouveauSurvivant, fieldNom.getText(), fieldPrenom.getText(), sexe, annee, mois, jours, vivant);

                afficherScientifiques(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule(), listeGestion);
                afficherGestion(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule());
            } else if (buttonAdministrateur.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Administrateurs();
                int mat = tousLesSurvivant.size()+1;
                tousLesSurvivant.put(mat, nouveauSurvivant);
        
                // fonctions mettre attributs de base
                mettreAttributsBase(mat,nouveauSurvivant, fieldNom.getText(), fieldPrenom.getText(), sexe, annee, mois, jours, vivant);

                afficherAdministrateurs(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule(), listeGestion);
                afficherGestion(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule());
            } else if (buttonIngenieur.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Ingenieur();
                int mat = tousLesSurvivant.size()+1;
                tousLesSurvivant.put(mat, nouveauSurvivant);
        
                // fonctions mettre attributs de base
                mettreAttributsBase(mat,nouveauSurvivant, fieldNom.getText(), fieldPrenom.getText(), sexe, annee, mois, jours, vivant);

                afficherIngenieurs(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule(), listeMaintenance);
                afficherMaintenance(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule());
            } else if (buttonOuvrier.isSelected()) {
                PersonnelBunker nouveauSurvivant = new Ouvrier();
                int mat = tousLesSurvivant.size()+1;
                tousLesSurvivant.put(mat, nouveauSurvivant);
        
                // fonctions mettre attributs de base
                mettreAttributsBase(mat,nouveauSurvivant, fieldNom.getText(), fieldPrenom.getText(), sexe, annee, mois, jours, vivant);

                afficherOuvriers(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule(), listeMaintenance);
                afficherMaintenance(leFrame, tousLesSurvivant, nouveauSurvivant.getMatricule());
            }
        
            // Fermer le formulaire après soumission
            leFormulaireBase.setVisible(false);
            // Réinitialisation des choix après fermeture
            buttonMilice.setSelected(false);
            buttonArmee.setSelected(false);
            buttonScientifique.setSelected(false);
            buttonAdministrateur.setSelected(false);
            buttonIngenieur.setSelected(false);
            buttonOuvrier.setSelected(false);
        
            fieldNom.setText("");
            fieldPrenom.setText("");
            radioM.setSelected(false);
            radioF.setSelected(false);
            radioAutres.setSelected(false);
            fieldDateNaissanceJour.setText("");
            fieldDateNaissanceMois.setText("");
            fieldDateNaissanceAnnee.setText("");
            radioVivantTrue.setSelected(false);
            radioVivantFalse.setSelected(false);
        
        });
        
        annulerButton.addActionListener(e ->{
            // Fermer le formulaire après soumission
            leFormulaireBase.setVisible(false);
            // Réinitialisation des choiux après fermeture
            fieldNom.setText("");
            fieldPrenom.setText("");
            radioM.setSelected(false);
            radioF.setSelected(false);
            radioAutres.setSelected(false);
            fieldDateNaissanceJour.setText("");
            fieldDateNaissanceMois.setText("");
            fieldDateNaissanceAnnee.setText("");
            radioVivantTrue.setSelected(false);
            radioVivantFalse.setSelected(false);

        });
        
    }


    // Il est différents des autres, il fait entrer les textField et les traites directement à l'interrieur et non a l'extérieur comme le reste des autres
    public static boolean champsPersonnel(JTextField fieldNom, JTextField fieldPrenom, JRadioButton radioM, JRadioButton radioF, JRadioButton radioAutres, JTextField fieldDateNaissanceJour, JTextField fieldDateNaissanceMois, JTextField fieldDateNaissanceAnnee, JRadioButton buttonMilice, JRadioButton buttonArmee, JRadioButton buttonScientifique, JRadioButton buttonAdministrateur, JRadioButton buttonIngenieur, JRadioButton buttonOuvrier) {
        if (fieldNom.getText().isEmpty() || fieldPrenom.getText().isEmpty() || (!radioM.isSelected() && !radioF.isSelected() && !radioAutres.isSelected())
                || fieldDateNaissanceJour.getText().isEmpty() || fieldDateNaissanceMois.getText().isEmpty() || fieldDateNaissanceAnnee.getText().isEmpty()
                || (!buttonMilice.isSelected() && !buttonArmee.isSelected() && !buttonScientifique.isSelected() && !buttonAdministrateur.isSelected()
                && !buttonIngenieur.isSelected() && !buttonOuvrier.isSelected())) {
            return false;
        }
        return true;
    }

    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************

    public static void afficherFormulaireSuppression(JFrame leFrame, Map<Integer, Object> tousLesSurvivant){
        JFrame formulaireSuppresion = new JFrame("Formulaire Supression Survivant");
        formulaireSuppresion.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        
        
        // Informations personnelles
        JLabel labelMatriculeSupprimer = new JLabel("entrez le matricule à supprimer");
        JTextField fieldMatriculeSupprimer = new JTextField(20);
        panel.add(labelMatriculeSupprimer  );
        panel.add(fieldMatriculeSupprimer );

        JButton annulerButton = new JButton("Annuler");
        JButton submitButton = new JButton("Soumettre");
        panel.add(annulerButton);
        panel.add(submitButton);
        
        conventionAffichageFormulaires(formulaireSuppresion, leFrame, panel, submitButton);

        
        submitButton.addActionListener(e -> {
            // Vérification des champs obligatoires
            if (!champsSuppression(fieldMatriculeSupprimer.getText())) {
                alertMessage(formulaireSuppresion);
                return;
            }
            int matriculeASupprimer = ValeurParserPerso(fieldMatriculeSupprimer.getText(), -1);
        
            if (matriculeASupprimer == -1) {
                formulaireSuppresion.setVisible(false);
                fieldMatriculeSupprimer.setText("");
            } else {
                
                if (tousLesSurvivant.containsKey(matriculeASupprimer)) {
                    
                    tousLesSurvivant.remove(matriculeASupprimer);
                    System.out.println("Le survivant avec le matricule " + matriculeASupprimer + " a été supprimé avec succès.");
                    JOptionPane.showMessageDialog(leFrame, "le survivant avec le matricule " + matriculeASupprimer + " a bel et bien été supprimer");
                } else {
                    JOptionPane.showMessageDialog(leFrame,"Aucun survivant trouvé avec le matricule " + matriculeASupprimer);
                }
            }
        });
        
        
        annulerButton.addActionListener(e ->{
            // Fermer le formulaire après soumission
            formulaireSuppresion.setVisible(false);
            // Réinitialisation des choiux après fermeture
            fieldMatriculeSupprimer.setText("");

        });
    }

    public static boolean champsSuppression(String matricule){
        if (matricule.isEmpty()) {
            return false;
        }
        return true;
    }

    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************








    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    public static void afficherSecurite(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, int mat){

        JFrame formulaireSecurite = new JFrame("Formulaire Force Securite");
        formulaireSecurite.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        
        
        // Informations personnelles
        JLabel labelGrade = new JLabel("Le grade : ");
        JTextField fieldGrade = new JTextField(20);
        panel.add(labelGrade  );
        panel.add(fieldGrade );

        JLabel labelArme = new JLabel("L'arme : ");
        JTextField fieldArme = new JTextField(20);
        panel.add(labelArme);
        panel.add(fieldArme);

        JLabel labelPoste  = new JLabel("Le poste : ");
        JTextField fieldPoste  = new JTextField(20);
        panel.add(labelPoste );
        panel.add(fieldPoste );

        JLabel labelAnneeService  = new JLabel("Année service : ");
        JTextField fieldAnneeService  = new JTextField(20);
        panel.add(labelAnneeService );
        panel.add(fieldAnneeService );
        
        // Actions
        JLabel emptyLabel = new JLabel(" ");
        panel.add(emptyLabel);


        JButton submitButton = new JButton("Soumettre");
        
        conventionAffichageFormulaires(formulaireSecurite, leFrame, panel, submitButton);
        
        submitButton.addActionListener(e -> {
            if (!champsForceSecurite(fieldGrade.getText(), fieldArme.getText(), fieldPoste.getText(), fieldAnneeService.getText())) {
                alertMessage(formulaireSecurite);
                return; // Sortie de la méthode si les champs ne sont pas tous remplis
            }

            int nbrAnnee = ValeurParserPerso(fieldAnneeService.getText(), 1);

            ((ForceSecurite) tousLesSurvivant.get(mat)).setGrade(fieldGrade.getText());
            ((ForceSecurite) tousLesSurvivant.get(mat)).setArme(fieldArme.getText());
            ((ForceSecurite) tousLesSurvivant.get(mat)).setPoste(fieldPoste.getText());
            ((ForceSecurite) tousLesSurvivant.get(mat)).setAnneeService(nbrAnnee);

            
            // fermeture du formulaire
            formulaireSecurite.setVisible(false);
            fieldGrade.setText("");
            fieldArme.setText("");
            fieldPoste.setText("");
            fieldAnneeService.setText("");
        });
        

    }
    // Source chat gpt pour l'autocomplétion (les champs multiples) et stackOverflow pour l'idée : https://stackoverflow.com/questions/16877625/how-to-check-if-all-the-jtexfields-are-empty-or-not
    public static boolean champsForceSecurite(String grade, String arme, String poste, String anneeService) {
        if (grade.isEmpty() || arme.isEmpty() || poste.isEmpty() || anneeService.isEmpty()) {
            return false;
        }
        return true;
    }
    
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    
    public static void afficherMilice(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, int mat, List<Object> listeForceSecurite){

        JFrame formulaireMilice = new JFrame("Formulaire Milice");
        formulaireMilice.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        
        
        // Informations personnelles
        JLabel labelNbrPlaintes  = new JLabel("Nombre de plaintes : ");
        JTextField fieldNbrPlaintes  = new JTextField(20);
        panel.add(labelNbrPlaintes );
        panel.add(fieldNbrPlaintes );
        
        // Actions
        JLabel emptyLabel = new JLabel(" ");
        panel.add(emptyLabel);


        JButton submitButton = new JButton("Soumettre");
        
        conventionAffichageFormulaires(formulaireMilice, leFrame, panel, submitButton);
        
        submitButton.addActionListener(e -> {
            if (!champsMilice(fieldNbrPlaintes.getText())) {
                alertMessage(formulaireMilice);
                return; // Sortie de la méthode si les champs ne sont pas tous remplis
            }

            int nbrPlaintes = ValeurParserPerso(fieldNbrPlaintes.getText(),0);

            ((Milice) tousLesSurvivant.get(mat)).setNbrPlaintes(nbrPlaintes);

            listeForceSecurite.add(tousLesSurvivant.get(mat));
            
            // fermeture du formulaire
            formulaireMilice.setVisible(false);
            fieldNbrPlaintes.setText("");
        });

    }
    public static boolean champsMilice(String nbrPlaintes){
        if (nbrPlaintes.isEmpty()) {
            return false;
        }
        return true;
    }

    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************

    public static void afficherArmee(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, int mat, List<Object> listeForceSecurite){
        JFrame formulaireArmee = new JFrame("Formulaire Armee");
        formulaireArmee.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        
        
        // Informations personnelles
        JLabel labelNbrSortie  = new JLabel("Nombre de sorties : ");
        JTextField fieldNbrSorties  = new JTextField(20);
        panel.add(labelNbrSortie );
        panel.add(fieldNbrSorties );

        JLabel labelNbrVictimes  = new JLabel("Nombre de victimes : ");
        JTextField fieldNbrVictimes  = new JTextField(20);
        panel.add(labelNbrVictimes );
        panel.add(fieldNbrVictimes );

        JLabel labelNbrMatriculesSousOrdres  = new JLabel("Nombre de matricule sous ses ordres (aléatoire) : ");
        JTextField fieldMatriculesSousOrdre  = new JTextField(20);
        panel.add(labelNbrMatriculesSousOrdres );
        panel.add(fieldMatriculesSousOrdre );
        
        // Actions
        JLabel emptyLabel = new JLabel(" ");
        panel.add(emptyLabel);


        JButton submitButton = new JButton("Soumettre");
        
        conventionAffichageFormulaires(formulaireArmee, leFrame, panel, submitButton);
        
        submitButton.addActionListener(e -> {
            if (!champsArmee(fieldNbrSorties.getText(), fieldNbrVictimes.getText(), fieldMatriculesSousOrdre.getText())) {
                alertMessage(formulaireArmee);
                return; // Sortie de la méthode si les champs ne sont pas tous remplis
            }

            
            int nbrSorties = ValeurParserPerso(fieldNbrSorties.getText(), 0);
            int nbrVictimes = ValeurParserPerso(fieldNbrVictimes.getText(),0);
            int nbrMatricules = ValeurParserPerso(fieldMatriculesSousOrdre.getText(), 0);
            


            // création du tableau temporaire de stockage de matricules aléatoire pour constituer l'Armée en fonction de la size de la map
            int[] tableauMatricules = new int[nbrMatricules];
            Random random = new Random();

            // si l'Armée est plus grand que le nombre de gens dans le bunker
            if (nbrMatricules > tousLesSurvivant.size()) {
                System.out.println("ERREUR - Il n'y a pas assez de gens dans l'abris pour constituer l'armée, le nombre d'habitants dans l'habrit est la grandeur de l'armée");
                nbrMatricules = tousLesSurvivant.size();
            }

            for(int ctr = 0; ctr <= nbrMatricules; ctr++){
                tableauMatricules[ctr] = random.nextInt(tousLesSurvivant.size()) + 1;
            }


            ((Armee) tousLesSurvivant.get(mat)).setNbrSortie(nbrSorties);
            ((Armee) tousLesSurvivant.get(mat)).setNbrVictimes(nbrVictimes);
            ((Armee) tousLesSurvivant.get(mat)).setMatriculeSousOrdres(tableauMatricules);

            listeForceSecurite.add(tousLesSurvivant.get(mat));
            
            // fermeture du formulaire
            formulaireArmee.setVisible(false);
            fieldMatriculesSousOrdre.setText("");

            
        });
    }

    public static boolean champsArmee(String nbrSorties, String nbrVictimes, String nbrMatriculesSousOrdres) {
        if (nbrSorties.isEmpty() || nbrVictimes.isEmpty() || nbrMatriculesSousOrdres.isEmpty()) {
            return false;
        }
        return true;
    }
    
    

    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
 
    public static void afficherGestion(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, int mat){
        JFrame formulaireGestion = new JFrame("Formulaire Gestionnaires");
        formulaireGestion.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        
        
        // Informations personnelles
        JLabel labelNbrEmployer = new JLabel("Le nombre employés : ");
        JTextField fieldNbrEmployer = new JTextField(20);
        panel.add(labelNbrEmployer);
        panel.add(fieldNbrEmployer);

        JLabel labelNomSecteur = new JLabel("Le secteur de travail : ");
        JTextField fieldNomSecteur = new JTextField(20);
        panel.add(labelNomSecteur);
        panel.add(fieldNomSecteur);
        
        // Actions
        JLabel emptyLabel = new JLabel(" ");
        panel.add(emptyLabel);


        JButton submitButton = new JButton("Soumettre");
        
        conventionAffichageFormulaires(formulaireGestion, leFrame, panel, submitButton);

        submitButton.addActionListener(e -> {
            if (!champsGestion(fieldNbrEmployer.getText(), fieldNomSecteur.getText())) {
                alertMessage(formulaireGestion);
                return;
            }

            int nbrEmployer = ValeurParserPerso(fieldNbrEmployer.getText(), 0);

            ((Gestionnaire) tousLesSurvivant.get(mat)).setNbrEmployer(nbrEmployer);
            ((Gestionnaire) tousLesSurvivant.get(mat)).setNomSecteur(fieldNomSecteur.getText());

            
            // fermeture du formulaire
            formulaireGestion.setVisible(false);
            fieldNbrEmployer.setText("");
            fieldNomSecteur.setText("");
        });
    }
    public static boolean champsGestion(String nbrEmployes, String secteurTravail) {
        if (nbrEmployes.isEmpty() || secteurTravail.isEmpty()) {
            return false;
        }
        return true;
    }
    

    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************

    public static void afficherScientifiques(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, int mat, List<Object> listeGestion){
        JFrame formulaireScientifiques = new JFrame("Formulaire Scientifiques");
        formulaireScientifiques.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        
        
        // Informations personnelles
        JLabel labelNbrProjets = new JLabel("Le nombre de projets assignés : ");
        JTextField fieldNbrProjets = new JTextField(20);
        panel.add(labelNbrProjets);
        panel.add(fieldNbrProjets);

        JLabel labelListeProjets = new JLabel("La taille de la liste des projets : ");
        JTextField fieldListeProjets = new JTextField(20);
        panel.add(labelListeProjets);
        panel.add(fieldListeProjets);
        
        // Actions
        JLabel emptyLabel = new JLabel(" ");
        panel.add(emptyLabel);


        JButton submitButton = new JButton("Soumettre");
        
        
        conventionAffichageFormulaires(formulaireScientifiques, leFrame, panel, submitButton);

        submitButton.addActionListener(e -> {
            if (!champsGestion(fieldNbrProjets.getText(), fieldListeProjets.getText())) {
                alertMessage(formulaireScientifiques);
                return;
            }

            int nbrProjets = ValeurParserPerso(fieldNbrProjets.getText(),0);
            int tailleListeProjets = ValeurParserPerso(fieldListeProjets.getText(),0);

            if (tailleListeProjets > 3) {
                JOptionPane.showMessageDialog(formulaireScientifiques, "Il faut pas abuser quand meme, la taille est mise à 3");
                tailleListeProjets = 3;
            }
            
            // Tableau des projets
            String[] tableauNomsProjets = new String[tailleListeProjets];
            for(int ctr = 0; ctr < tailleListeProjets; ctr++){
                String nom = JOptionPane.showInputDialog(formulaireScientifiques,"Quel est le nom du projet " + (ctr+1) + " : ");
                tableauNomsProjets[ctr] = nom;
            }


            ((Scientifiques) tousLesSurvivant.get(mat)).setNbrProjets(nbrProjets);
            ((Scientifiques) tousLesSurvivant.get(mat)).setListeProjet(tableauNomsProjets);

            listeGestion.add(tousLesSurvivant.get(mat));
            
            // fermeture du formulaire
            formulaireScientifiques.setVisible(false);
            fieldNbrProjets.setText("");
            fieldListeProjets.setText("");
        });
    }
    public static boolean champsScientifiques(String nbrEmployes, String secteurTravail) {
        if (nbrEmployes.isEmpty() || secteurTravail.isEmpty()) {
            return false;
        }
        return true;
    }

    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************

    public static void afficherAdministrateurs(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, int mat, List<Object> listeGestion){
        JFrame formulaireAdmin = new JFrame("Formulaire Administrateurs");
        formulaireAdmin.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        
        
        // Informations personnelles
        JLabel labelProjetAffecter = new JLabel("Projet lui étant affecté : ");
        JTextField fieldProjetAffecter = new JTextField(20);
        panel.add(labelProjetAffecter);
        panel.add(fieldProjetAffecter);

        JLabel labelTitre = new JLabel("Son titre dans le bunker : ");
        JTextField fieldTitre = new JTextField(20);
        panel.add(labelTitre);
        panel.add(fieldTitre);
        
        // Actions
        JLabel emptyLabel = new JLabel(" ");
        panel.add(emptyLabel);


        JButton submitButton = new JButton("Soumettre");
        
        
        conventionAffichageFormulaires(formulaireAdmin, leFrame, panel, submitButton);

        submitButton.addActionListener(e -> {
            if (!champsGestion(fieldProjetAffecter.getText(), fieldTitre.getText())) {
                alertMessage(formulaireAdmin);
                return;
            }


            ((Administrateurs) tousLesSurvivant.get(mat)).setProjetAffecter(fieldProjetAffecter.getText());;
            ((Administrateurs) tousLesSurvivant.get(mat)).setTitre(fieldProjetAffecter.getText());;

            listeGestion.add(tousLesSurvivant.get(mat));
            
            // fermeture du formulaire
            formulaireAdmin.setVisible(false);
            fieldProjetAffecter.setText("");
            fieldTitre.setText("");
        });
    }
    public static boolean champsAdministrateurs(String fieldProjetAffecter, String fieldTitre) {
        if (fieldProjetAffecter.isEmpty() || fieldTitre.isEmpty()) {
            return false;
        }
        return true;
    }

    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************

    public static void afficherMaintenance(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, int mat){
        JFrame formulaireMaintenance = new JFrame("Formulaire Maintenance");
        formulaireMaintenance.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        
        
        // Informations personnelles

        JLabel labelNomSecteur = new JLabel("Le secteur de travail : ");
        JTextField fieldNomSecteur = new JTextField(20);
        panel.add(labelNomSecteur);
        panel.add(fieldNomSecteur);
        
        // Actions
        JLabel emptyLabel = new JLabel(" ");
        panel.add(emptyLabel);


        JButton submitButton = new JButton("Soumettre");
        
        conventionAffichageFormulaires(formulaireMaintenance, leFrame, panel, submitButton);

        submitButton.addActionListener(e -> {
            if (!champsMaintenance(fieldNomSecteur.getText())) {
                alertMessage(formulaireMaintenance);
                return;
            }

            ((Maintenance) tousLesSurvivant.get(mat)).setNomSecteur(fieldNomSecteur.getText());

            
            // fermeture du formulaire
            formulaireMaintenance.setVisible(false);
            fieldNomSecteur.setText("");
        });
    }
    public static boolean champsMaintenance(String nomSecteur) {
        if (nomSecteur.isEmpty()) {
            return false;
        }
        return true;
    }

    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************

    public static void afficherIngenieurs(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, int mat, List<Object>listeMaintenance){
        JFrame formulaireMaintenance = new JFrame("Formulaire Maintenance");
        formulaireMaintenance.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        
        
        // Informations personnelles

        JLabel labelSpecialiter = new JLabel("La spécialitée : ");
        JTextField fieldSpecialiter = new JTextField(20);
        panel.add(labelSpecialiter);
        panel.add(fieldSpecialiter);

        JLabel labelJourFinEtude = new JLabel("Date de graduation (jour) : ");
        JTextField fieldJourFinEtude = new JTextField(20);
        panel.add(labelJourFinEtude);
        panel.add(fieldJourFinEtude);

        JLabel labelMoisFinEtude = new JLabel("Date de graduation (mois) : ");
        JTextField fieldMoisFinEtude = new JTextField(20);
        panel.add(labelMoisFinEtude);
        panel.add(fieldMoisFinEtude);

        JLabel labelAnneeFinEtude = new JLabel("Date de graduation (annee) : ");
        JTextField fieldAnneeFinEtude = new JTextField(20);
        panel.add(labelAnneeFinEtude);
        panel.add(fieldAnneeFinEtude);

        JLabel labelNiveauEtude = new JLabel("Niveau d'étude (secondaire/cegep/universite): ");
        JTextField fieldNiveauEtude = new JTextField(20);
        panel.add(labelNiveauEtude);
        panel.add(fieldNiveauEtude);
        
        // Actions
        JLabel emptyLabel = new JLabel(" ");
        panel.add(emptyLabel);


        JButton submitButton = new JButton("Soumettre");
        
        conventionAffichageFormulaires(formulaireMaintenance, leFrame, panel, submitButton);

        submitButton.addActionListener(e -> {
            if (!champsIngenieurs(fieldSpecialiter.getText(), fieldJourFinEtude.getText(), fieldMoisFinEtude.getText(), fieldAnneeFinEtude.getText(), fieldNiveauEtude.getText())) {
                alertMessage(formulaireMaintenance);
                return;
            }
            

            int jour = ValeurParserPerso(fieldJourFinEtude.getText(),0);
            int mois = ValeurParserPerso(fieldMoisFinEtude.getText(),0);
            int annee = ValeurParserPerso(fieldAnneeFinEtude.getText(),0);


            ((Ingenieur) tousLesSurvivant.get(mat)).setSpecialiter(fieldSpecialiter.getText());
            ((Ingenieur) tousLesSurvivant.get(mat)).setJour(jour);
            ((Ingenieur) tousLesSurvivant.get(mat)).setMois(mois);
            ((Ingenieur) tousLesSurvivant.get(mat)).setAnnee(annee);
            ((Ingenieur) tousLesSurvivant.get(mat)).setSpecialiter(fieldNiveauEtude.getText());
            
            listeMaintenance.add(tousLesSurvivant.get(mat));
            
            // fermeture du formulaire
            formulaireMaintenance.setVisible(false);
            fieldSpecialiter.setText("");
        });
    }
    public static boolean champsIngenieurs(String nomSecteur, String jour, String mois, String annee, String niveauEtude) {
        if (nomSecteur.isEmpty() || jour.isEmpty() || mois.isEmpty() || annee.isEmpty() || niveauEtude.isEmpty()) {
            return false;
        }
        return true;
    }

    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************

    public static void afficherOuvriers(JFrame leFrame, Map<Integer, Object> tousLesSurvivant, int mat, List<Object>listeMaintenance){
        System.err.println("Il est un ouvrier");
    }
    public static boolean champsOuvriers(String nomSecteur) {
        if (nomSecteur.isEmpty()) {
            return false;
        }
        return true;
    }


    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************


    public static void playMP3(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("Le fichier MP3 n'existe pas.");
            return;
        }

        try {
            // Utilisation des classes Audio pour lire le fichier MP3
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();

            // Attendre que le Clip termine de jouer
            while (clip.isRunning()) {
                Thread.sleep(1000);
            }

            // Fermer le Clip après la lecture
            clip.close();

        } catch (UnsupportedAudioFileException | LineUnavailableException | IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }


    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************


    // Source : https://youtu.be/DkQFO6IMwi8?si=cLfuCQWlx2IzUCvn
    public static void playMusic(String location) throws Exception {
        File musicPath = new File(location);

        if (!musicPath.exists()) {
            throw new IllegalArgumentException("The file does not exist: " + location);
        }

        try (AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
             Clip clip = AudioSystem.getClip()) {

            clip.open(audioInput);
            clip.start();

            // Wait until the clip finishes playing
            while (clip.getMicrosecondLength() != clip.getMicrosecondPosition()) {
                Thread.sleep(100);
            }
        }
    }


    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************
    // ********************************************************************************************************************************************   

    // Source du Buffer : https://stackoverflow.com/questions/24666805/java-only-read-first-line-of-a-file
    // Source du DateTimeFormatter : https://stackoverflow.com/questions/29588264/datetimeformatter-java
    // Source du localDateTime :  https://stackoverflow.com/questions/29588264/datetimeformatter-java
    public static void sauvegardeFichier(JFrame leFrame, String lib, List<Object> listeForceSecurite, List<Object>listeGestion, List<Object>listeMaintenance){
        // Prend le temps actuel et le formatte à mon gout
        LocalDateTime heureActuelle = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String heureFormatter = heureActuelle.format(formatter);

        // Écriture des données
        try (FileWriter ecritureDansFichier = new FileWriter(new File(lib + "Force_De_Securite.txt"), true)) {
            // Créez le BufferedReader pour lire le fichier
            BufferedReader brTest = new BufferedReader(new FileReader(lib +"Force_De_Securite.txt"));
            if (brTest.readLine() == null) {
                ecritureDansFichier.write("--------------------------------------------------------------\n" + 
                "Force_De_Securite.txt - " + heureFormatter + 
                "\n--------------------------------------------------------------\n");
            }
            brTest.close();
            if (!listeForceSecurite.isEmpty()) {
                for (Object objetforceSecurite : listeForceSecurite) {
                    ecritureDansFichier.write(System.getProperty("line.separator"));
                    ecritureDansFichier.write(objetforceSecurite.toString() + System.getProperty("line.separator"));
                }
                ecritureDansFichier.write(System.getProperty("line.separator"));
                JOptionPane.showMessageDialog(leFrame, "Données ajoutées avec succès dans le fichier : Force_De_Securite.txt");
                listeForceSecurite.clear();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(leFrame, "ERREUR -- erreur de sauvegarde dans le fichier Force_De_Securite.txt", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
        

        try (FileWriter ecritureDansFichier = new FileWriter(new File(lib + "Gestion.txt"), true)) {
            // Créez le BufferedReader pour lire le fichier
            BufferedReader brTest = new BufferedReader(new FileReader(lib +"Gestion.txt"));
            if (brTest.readLine() == null) {
                ecritureDansFichier.write("--------------------------------------------------------------\n" + 
                "Gestion.txt - " + heureFormatter + 
                "\n--------------------------------------------------------------\n");
            }
            brTest.close();
        
            // Écrivez dans le fichier comme vous l'avez déjà fait
            if (!listeGestion.isEmpty()) {
                for (Object objetGestion : listeGestion) {
                    ecritureDansFichier.write(System.getProperty("line.separator"));
                    ecritureDansFichier.write(objetGestion.toString() + System.getProperty("line.separator"));
                }
                ecritureDansFichier.write(System.getProperty("line.separator"));
                JOptionPane.showMessageDialog(leFrame, "Données ajoutées avec succès dans le fichier : Gestion.txt");
                listeGestion.clear();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(leFrame, "ERREUR -- erreur de sauvegarde dans le fichier : Gestion.txt", "Erreur", JOptionPane.ERROR_MESSAGE);
        }

        try (FileWriter ecritureDansFichier = new FileWriter(new File(lib + "Employer_De_Maintenance.txt"), true)) {
            // Créez le BufferedReader pour lire le fichier
            BufferedReader brTest = new BufferedReader(new FileReader(lib + "Employer_De_Maintenance.txt"));
            if (brTest.readLine() == null) {
                ecritureDansFichier.write("--------------------------------------------------------------\n" + 
                "Employer_De_Maintenance.txt - " + heureFormatter + 
                "\n--------------------------------------------------------------\n");
            }
            brTest.close();
        
            // Écrivez dans le fichier comme vous l'avez déjà fait
            if (!listeMaintenance.isEmpty()) {
                for (Object objetMaintenance : listeMaintenance) {
                    ecritureDansFichier.write(System.getProperty("line.separator"));
                    ecritureDansFichier.write(objetMaintenance.toString() + System.getProperty("line.separator"));
                }
                ecritureDansFichier.write(System.getProperty("line.separator"));
                JOptionPane.showMessageDialog(leFrame, "Données ajoutées avec succès dans le fichier : Employer_De_Maintenance.txt");
                listeMaintenance.clear();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(leFrame, "ERREUR -- erreur de sauvegarde dans le fichier : Employer_De_Maintenance.txt", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
        

        JOptionPane.showMessageDialog(leFrame, "Fichiers sauvegardés avec succès", "Sauvegarde", JOptionPane.INFORMATION_MESSAGE);
    }


    // ********************************************************************************************************************************************   

    public static int ValeurParserPerso(String input, int valeur) {
        int result;
        try {
            result = Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            System.out.println("ERREUR - entrée non-numérique, la valeur sera mise à 0 automatiquement");
            result = valeur;
        }
        return result;
    }

    // ********************************************************************************************************************************************   

    public static void alertMessage(JFrame formulaireEnQuestion){
        JOptionPane.showMessageDialog(formulaireEnQuestion, "Veuillez remplir tous les champs.", "Champs obligatoires manquants", JOptionPane.WARNING_MESSAGE);
    }

    // ********************************************************************************************************************************************   

    public static void mettreAttributsBase(int matricule,PersonnelBunker nouveauSurvivant, String nom, String prenom, String sexe, int annee, int mois, int jours, String vivant) {
        nouveauSurvivant.setMatricule(matricule);
        nouveauSurvivant.setNom(nom);
        nouveauSurvivant.setPrenom(prenom);
        nouveauSurvivant.setSexe(sexe);
        nouveauSurvivant.setDateNaissance(annee, mois, jours);
        nouveauSurvivant.setAlive(vivant);
    }

    // ********************************************************************************************************************************************   
    
    public static void conventionAffichageFormulaires(JFrame frame,JFrame leFrame, JPanel panel, JButton submitButton) {
        panel.add(submitButton);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(leFrame);
        frame.setVisible(true);
    }

    public static void conventionAffichageFormulairesDeuxBouttons(JFrame frame,JFrame leFrame, JPanel panel, JButton submitButton, JButton annulerButton) {
        panel.add(annulerButton);
        panel.add(submitButton);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(leFrame);
        frame.setVisible(true);
    }
    
    // ********************************************************************************************************************************************   
    
    public static void alerteCreationSurvivant(JFrame leFrame){
        JOptionPane.showMessageDialog(leFrame, "Survivant créer avec succès !");
    }
}