
package repository;

import model.Employe;
import java.util.ArrayList;
import java.util.List;

public class EmployeRepository implements IEmployeRepository {

    private List<Employe> employes;
    private final int MAX = 10;

    public EmployeRepository() {
        employes = new ArrayList<>();
    }

    @Override
    public void ajouter(Employe employe) {
        if (employes.size() >= MAX) {
            System.out.println(" Impossible d'ajouter : capacité maximale atteinte (10 employés).");
            return;
        }

        employes.add(employe);
    }

    @Override
    public List<Employe> listerTous() {
        return employes;
    }

    @Override
    public Employe rechercherParMatricule(String matricule) {
        for (Employe e : employes) {
            if (e.getMatricule().equalsIgnoreCase(matricule)) {
                return e;
            }
        }
        return null;
    }

    @Override
    public int compter() {
        return employes.size();
    }
}