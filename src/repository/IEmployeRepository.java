package repository;

import model.Employe;
import java.util.List;

public interface IEmployeRepository {

    // Ajoute un emp
    void ajouter(Employe employe);

    // Retourne les emp
    List<Employe> listerTous();

    // Recherche par mat
    Employe rechercherParMatricule(String matricule);

    
    int compter();
}