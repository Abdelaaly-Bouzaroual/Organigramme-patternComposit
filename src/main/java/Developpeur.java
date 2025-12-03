public class Developpeur implements Employe {
    private String nom;
    private long empId;

    public Developpeur(String nom, long empId) {
        this.nom = nom;
        this.empId = empId;
    }


    @Override
    public void showDetails() {
        System.out.println("Nom: " + nom);
        System.out.println("Id: " + empId);
    }
}
