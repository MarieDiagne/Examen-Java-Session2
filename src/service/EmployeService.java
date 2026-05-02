// service/EmployeService.java
package service;

import model.Employe;
import repository.IEmployeRepository;

public class EmployeService implements IEmployeService {

    private IEmployeRepository repository;

    public EmployeService(IEmployeRepository repository) {
        this.repository = repository;
    }

    @Override
    public void inscrireEmploye(String matricule, String nom, String prenom,
                                String departement, double salaireBrut) {

        
        if (matricule == null || matricule.trim().isEmpty()) {
            System.out.println("Le matricule est obligatoire.");
            return;
        }

        if (repository.rechercherParMatricule(matricule) != null) {
            System.out.println("Ce matricule existe deja.");
            return;
        }

        
        if (nom == null || nom.trim().isEmpty()) {
            System.out.println(" Le nom est obligatoire.");
            return;
        }

        
        if (prenom == null || prenom.trim().isEmpty()) {
            System.out.println(" Le prénom est obligatoire.");
            return;
        }

    
        if (salaireBrut <= 0) {
            System.out.println(" Le salaire brut doit être supérieur à 0.");
            return;
        }

        Employe employe = new Employe(
                matricule.trim(),
                nom.trim(),
                prenom.trim(),
                departement.trim(),
                salaireBrut
        );

        repository.ajouter(employe);
        System.out.println("✔ Employé enregistré avec succès.");
    }

    @Override
    public void afficherTousLesEmployes() {
        if (repository.compter() == 0) {
            System.out.println("Aucun employé enregistré.");
            return;
        }

        for (Employe e : repository.listerTous()) {
            e.afficher();
        }
    }

    @Override
    public void rechercherEtAfficher(String matricule) {
        Employe employe = repository.rechercherParMatricule(matricule);

        if (employe == null) {
            System.out.println(" Aucun employe trouve avec ce matricule.");
            return;
        }

        employe.afficher();
    }

    @Override
    public void afficherStatistiques() {
        int total = repository.compter();

        if (total == 0) {
            System.out.println("Aucune statistique disponible.");
            return;
        }

        double sommeBrut = 0;
        double sommeNet = 0;

        for (Employe e : repository.listerTous()) {
            sommeBrut += e.getSalaireBrut();
            sommeNet += e.calculerSalaireNet();
        }

        double moyenneBrut = sommeBrut / total;
        double moyenneNet = sommeNet / total;

        System.out.println("\n===== STATISTIQUES =====");
        System.out.println("Nombre total d'employés : " + total);
        System.out.println("Salaire brut moyen : " + moyenneBrut + " F");
        System.out.println("Salaire net moyen : " + moyenneNet + " F");
        System.out.println("========================\n");
    }
}