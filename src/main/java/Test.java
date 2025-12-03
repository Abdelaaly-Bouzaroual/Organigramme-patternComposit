public class Test {
    public static void main(String[] args) {
        // 1. Niveau 3 : Les Soldats (Leafs)
        Developpeur dev1 = new Developpeur("Abdelaaly", 101);
        Developpeur dev2 = new Developpeur("Hassan", 102);
        Developpeur dev3 = new Developpeur("Sara", 103);

        // 2. Niveau 2 : Les Managers (Composites)
        Manager techLead = new Manager("Rachid (Tech Lead)", 200);
        Manager marketingLead = new Manager("Yassine (Marketing)", 201);

        // On remplit les équipes
        techLead.addEmploye(dev1); // Rachid gère Abdelaaly
        techLead.addEmploye(dev2); // Rachid gère Hassan

        // Disons que le marketing a aussi des employés (on simplifie, on met un dev ici pour l'exemple)
        marketingLead.addEmploye(dev3);

        // 3. Niveau 1 : Le Grand Patron (Root Composite)
        Manager ceo = new Manager("Mounir (CEO)", 999);

        // Le CEO gère les chefs de département
        ceo.addEmploye(techLead);
        ceo.addEmploye(marketingLead);

        // -----------------------------------------
        // LE MOMENT DE VÉRITÉ
        // -----------------------------------------
        System.out.println("--- ORGANIGRAMME DE L'ENTREPRISE ---");
        // Une seule ligne de code pour afficher toute l'entreprise !
        ceo.showDetails();
    }
}