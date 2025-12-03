import java.util.ArrayList;
import java.util.List;

public class Manager implements Employe{
    private String nom;
    private long empId;

    private List<Employe> subordonnes = new ArrayList<>();

    public Manager(String nom, long empId) {
        this.nom = nom;
        this.empId = empId;
    }

    @Override
    public void showDetails() {
        System.out.println("Nom manager: " + nom);
        System.out.println("Id manager: " + empId);
        for (Employe emp : subordonnes) {
            emp.showDetails();
        }
    }

    public void addEmploye(Employe emp) {
        subordonnes.add(emp);
    }
   public void removeEmploye(Employe emp){
        subordonnes.remove(emp);
   }
}
