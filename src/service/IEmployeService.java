
package service;

public interface IEmployeService {

    void inscrireEmploye(String matricule, String nom, String prenom,
                         String departement, double salaireBrut);

    void afficherTousLesEmployes();

    void rechercherEtAfficher(String matricule);

    void afficherStatistiques();
}