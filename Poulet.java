public class Poulet extends Volaille {
    private static double prixAuKilo = 4.0; // Prix par défaut
    private static final double POIDS_ABATTAGE = 2.5; // Poids d'abattage fixe pour poulets
    
    // Constructeur
    public Poulet(String numeroIdentification, double poids) {
        super(numeroIdentification, poids);
    }
    
    @Override
    public void enregistrerPrix(double prix) {
        prixAuKilo = prix;
    }
    
    @Override
    public double getPrixAuKilo() {
        return prixAuKilo;
    }
    
    @Override
    public double getPoidsAbattage() {
        return POIDS_ABATTAGE;
    }
    
    @Override
    public boolean isPretAAbattre() {
        return poids >= POIDS_ABATTAGE;
    }
    
    @Override
    public void majPrix(double nouveauPrix) {
        prixAuKilo = nouveauPrix;
    }
    
    @Override
    public void afficherDetails() {
        System.out.println("=== POULET ===");
        System.out.println("Numéro: " + numeroIdentification);
        System.out.println("Poids: " + poids + " kg");
        System.out.println("Age: " + age + " semaines");
        System.out.println("Prix au kilo: " + prixAuKilo + " €");
        System.out.println("Poids d'abattage: " + POIDS_ABATTAGE + " kg");
        System.out.println("Prêt à abattre: " + (isPretAAbattre() ? "OUI" : "NON"));
        if (isPretAAbattre()) {
            System.out.println("Valeur: " + (poids * prixAuKilo) + " €");
        }
        System.out.println();
    }
    
    @Override
    public String toString() {
        return "POULET " + super.toString() + " | Prix: " + prixAuKilo + " €/kg | " + 
               (isPretAAbattre() ? "✓ Prêt" : "✗ Pas prêt");
    }
}