public class Main {
    public static void main(String[] args) {

        Elevage elevage = new Elevage("La Ferme du Soleil");

        System.out.println("========================================");
        System.out.println("  SYSTEME DE GESTION D'ELEVAGE");
        System.out.println("========================================\n");

        // --- Enregistrement des canards ---
        // Les variables sont déclarées AVANT le try pour être utilisables après
        Canard c1 = null, c2 = null, c3 = null, c4 = null;
        Poulet p1 = null, p2 = null, p3 = null, p4 = null;

        System.out.println("--- Enregistrement des volailles ---\n");

        try {
            c1 = new Canard("C001", 3.8);
            c2 = new Canard("C002", 3.2);
            c3 = new Canard("C003", 4.1);
            c4 = new Canard("C004", 2.9);

            elevage.enregistrerVolaille(c1);
            elevage.enregistrerVolaille(c2);
            elevage.enregistrerVolaille(c3);
            elevage.enregistrerVolaille(c4);

        } catch (PoidsInvalideException e) {
            System.out.println("Erreur poids : " + e.getMessage());
        } catch (VolailleDejaExistanteException e) {
            System.out.println("Erreur doublon : " + e.getMessage());
        }

        try {
            p1 = new Poulet("P001", 2.7);
            p2 = new Poulet("P002", 2.3);
            p3 = new Poulet("P003", 2.9);
            p4 = new Poulet("P004", 2.1);

            elevage.enregistrerVolaille(p1);
            elevage.enregistrerVolaille(p2);
            elevage.enregistrerVolaille(p3);
            elevage.enregistrerVolaille(p4);

        } catch (PoidsInvalideException e) {
            System.out.println("Erreur poids : " + e.getMessage());
        } catch (VolailleDejaExistanteException e) {
            System.out.println("Erreur doublon : " + e.getMessage());
        }

        // --- Test volontaire d'erreurs ---
        System.out.println("\n--- Tests des exceptions ---\n");

        // Test poids négatif
        try {
            Canard cBad = new Canard("C999", -1.0);
        } catch (PoidsInvalideException e) {
            System.out.println("Erreur poids : " + e.getMessage());
        }

        // Test doublon
        try {
            Canard cDoublon = new Canard("C001", 3.5);
            elevage.enregistrerVolaille(cDoublon);
        } catch (PoidsInvalideException e) {
            System.out.println("Erreur poids : " + e.getMessage());
        } catch (VolailleDejaExistanteException e) {
            System.out.println("Erreur doublon : " + e.getMessage());
        }

        // Test prix négatif
        try {
            elevage.majPrixCanards(-2.0);
        } catch (PrixInvalideException e) {
            System.out.println("Erreur prix : " + e.getMessage());
        }

        // --- Affichages ---
        elevage.afficherVolailles();
        elevage.afficherStatistiques();
        elevage.trierVolaillesAAbattre();
        elevage.calculerRevenusEstimes();

        // --- Mise à jour des prix ---
        System.out.println("\n--- Mise a jour des prix ---\n");
        try {
            elevage.majPrixCanards(6.0);
            elevage.majPrixPoulets(4.5);
        } catch (PrixInvalideException e) {
            System.out.println("Erreur prix : " + e.getMessage());
        }

        elevage.calculerRevenusEstimes();

        // --- Détails ---
        System.out.println("\n--- Details d'une volaille ---\n");
        if (c1 != null) c1.afficherDetails();
        if (p1 != null) p1.afficherDetails();

        // --- Simulation croissance ---
        System.out.println("\n--- Simulation : 2 semaines plus tard ---\n");
        try {
            if (c4 != null) c4.setPoids(3.6);
            if (p4 != null) p4.setPoids(2.6);
        } catch (PoidsInvalideException e) {
            System.out.println("Erreur poids : " + e.getMessage());
        }
        if (c4 != null) c4.setAge(5);
        if (p4 != null) p4.setAge(5);

        System.out.println("Croissance simulee pour C004 et P004");

        elevage.afficherStatistiques();
        elevage.trierVolaillesAAbattre();
        elevage.calculerRevenusEstimes();
    }
}