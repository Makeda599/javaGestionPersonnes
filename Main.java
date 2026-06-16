import java.util.ArrayList;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Prof>     listeProfs     = new ArrayList<>();
        ArrayList<Etudiant> listeEtudiants = new ArrayList<>();

        int choix = 0; 
        do {
            afficherMenu();

            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("\n=== Ajouter un Professeur ===");
                    System.out.print("Nom        : "); String nomP  = sc.nextLine();
                    System.out.print("Prénom     : "); String prenomP = sc.nextLine();
                    System.out.print("Email      : "); String emailP = sc.nextLine();
                    System.out.print("Grade      : "); String grade = sc.nextLine();
                    System.out.print("Spécialité : "); String spec  = sc.nextLine();

                    Prof prof = new Prof(nomP, prenomP, emailP, grade, spec);
                    listeProfs.add(prof);
                    System.out.println("✔ Professeur ajouté avec succès !\n");
                    break;

                case 2:
                    System.out.println("\n=== Ajouter un Etudiant ===");
                    System.out.print("Nom       : "); String nomE      = sc.nextLine();
                    System.out.print("Prénom    : "); String prenomE   = sc.nextLine();
                    System.out.print("Email     : "); String emailE    = sc.nextLine();
                    System.out.print("Matricule : "); String matricule = sc.nextLine();
                    System.out.print("Filière   : "); String filiere   = sc.nextLine();

                    Etudiant etudiant = new Etudiant(nomE, prenomE, emailE, matricule, filiere);
                    listeEtudiants.add(etudiant);
                    System.out.println("✔ Etudiant ajouté avec succès !\n");
                    break;

                case 3: 
                    System.out.println("\n=== Liste des Professeurs ===");
                    if (listeProfs.isEmpty()) {
                        System.out.println("Aucun professeur enregistré.");
                    } else {
                        for (Prof p : listeProfs) {
                            p.afficherInfo();
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n=== Liste des Etudiants ===");
                    if (listeEtudiants.isEmpty()) {
                        System.out.println("Aucun étudiant enregistré.");
                    } else {
                        for (Etudiant e : listeEtudiants) {
                            e.afficherInfo();
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 5: 
                    System.out.println("\n=== Liste de Toutes les Personnes ===");

                   
                    ArrayList<Personne> tousLesPersonnes = new ArrayList<>();
                    tousLesPersonnes.addAll(listeProfs);
                    tousLesPersonnes.addAll(listeEtudiants);

                    if (tousLesPersonnes.isEmpty()) {
                        System.out.println("Aucune personne enregistrée.");
                    } else {
                        for (Personne p : tousLesPersonnes) {
                            p.afficherInfo(); 
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 6: 
                    System.out.println("\nAu revoir !\n");
                    break;

                default:
                    System.out.println("Choix invalide. Entrez un nombre entre 1 et 6.\n");
            }

        } while (choix != 6);

        sc.close(); 
    }

    public static void afficherMenu() {
        System.out.println("=============================");
        System.out.println("   GESTION DES PERSONNES    ");
        System.out.println("=============================");
        System.out.println("1. Ajouter un Prof");
        System.out.println("2. Ajouter un Etudiant");
        System.out.println("3. Lister les Profs");
        System.out.println("4. Lister les Etudiants");
        System.out.println("5. Lister Tous");
        System.out.println("6. Quitter");
        System.out.println("=============================");
    }
}
