
package presentation;

import repository.EmployeRepository;
import repository.IEmployeRepository;
import service.EmployeService;
import service.IEmployeService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        IEmployeRepository repository = new EmployeRepository();
        IEmployeService service = new EmployeService(repository);

        int choix = 0;

        do {
            
            System.out.println("===== GESTION DES EMPLOYÉS =====");
            System.out.println("1. Ajouter un employé");
            System.out.println("2. Afficher tous les employés");
            System.out.println("3. Rechercher un employé par matricule");
            System.out.println("4. Afficher les statistiques");
            System.out.println("5. Quitter");
            System.out.println("================================");
            System.out.print("Votre choix : ");

            try {
                choix = Integer.parseInt(scanner.nextLine());

                switch (choix) {

                    case 1:
                        System.out.println("\n=== Ajout d'un employé ===");

                        System.out.print("Matricule : ");
                        String matricule = scanner.nextLine();

                        System.out.print("Nom : ");
                        String nom = scanner.nextLine();

                        System.out.print("Prénom : ");
                        String prenom = scanner.nextLine();

                        System.out.print("Département : ");
                        String departement = scanner.nextLine();

                        System.out.print("Salaire brut : ");
                        double salaireBrut = Double.parseDouble(scanner.nextLine());

                        service.inscrireEmploye(
                                matricule,
                                nom,
                                prenom,
                                departement,
                                salaireBrut
                        );
                        break;

                    case 2:
                        service.afficherTousLesEmployes();
                        break;

                    case 3:
                        System.out.print("Matricule à rechercher : ");
                        String recherche = scanner.nextLine();
                        service.rechercherEtAfficher(recherche);
                        break;

                    case 4:
                        service.afficherStatistiques();
                        break;

                    case 5:
                        System.out.println("Fin du programme.");
                        break;

                    default:
                        System.out.println(" Choix invalide.");
                }

            } catch (NumberFormatException e) {
                System.out.println(" Veuillez entrer une valeur valide.");
            } catch (Exception e) {
                System.out.println("Une erreur est survenue : " + e.getMessage());
            }

        } while (choix != 5);

        scanner.close();
    }
}
