public class Main {
    public static void main(String[] args) {
        // Créer un élevage
        Elevage elevage = new Elevage("La Ferme du Soleil");
        
        System.out.println("========================================");
        System.out.println("  SYSTÈME DE GESTION D'ÉLEVAGE");
        System.out.println("========================================\n");
        
        // Créer et enregistrer des volailles
        System.out.println("--- Enregistrement des volailles ---\n");
        
        // CORRECTION : Enlever les "numeroIdentification:" et "poids:"
        Canard c1 = new Canard("C001", 3.8);
        Canard c2 = new Canard("C002", 3.2);
        Canard c3 = new Canard("C003", 4.1);
        Canard c4 = new Canard("C004", 2.9);
        
        Poulet p1 = new Poulet("P001", 2.7);
        Poulet p2 = new Poulet("P002", 2.3);
        Poulet p3 = new Poulet("P003", 2.9);
        Poulet p4 = new Poulet("P004", 2.1);
        
        elevage.enregistrerVolaille(c1);
        elevage.enregistrerVolaille(c2);
        elevage.enregistrerVolaille(c3);
        elevage.enregistrerVolaille(c4);
        elevage.enregistrerVolaille(p1);
        elevage.enregistrerVolaille(p2);
        elevage.enregistrerVolaille(p3);
        elevage.enregistrerVolaille(p4);
        
        // Afficher toutes les volailles
        elevage.afficherVolailles();
        
        // Afficher les statistiques
        elevage.afficherStatistiques();
        
        // Trier et afficher les volailles prêtes à être abattues
        elevage.trierVolaillesAAbattre();
        
        // Calculer les revenus estimés
        elevage.calculerRevenusEstimes();
        
        // Mise à jour des prix
        System.out.println("\n--- Mise à jour des prix ---\n");
        elevage.majPrixCanards(6.0);
        elevage.majPrixPoulets(4.5);
        
        // Recalculer les revenus après mise à jour des prix
        elevage.calculerRevenusEstimes();
        
        // Afficher les détails d'une volaille spécifique
        System.out.println("\n--- Détails d'une volaille ---\n");
        c1.afficherDetails();
        p1.afficherDetails();
        
        // Simuler la croissance des volailles
        System.out.println("\n--- Simulation : 2 semaines plus tard ---\n");
        c4.setPoids(3.6);
        c4.setAge(5);
        p4.setPoids(2.6);
        p4.setAge(5);
        
        System.out.println("✓ Croissance simulée pour C004 et P004");
        
        // Afficher les nouvelles statistiques
        elevage.afficherStatistiques();
        elevage.trierVolaillesAAbattre();
        elevage.calculerRevenusEstimes();
    }
}