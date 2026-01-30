public class Canard extends Volaille {
    private static double prixAuKilo = 5.5; // Prix par défaut
    private static final double POIDS_ABATTAGE = 3.5; // Poids d'abattage fixe pour canards
    
    // Constructeur
    public Canard(String numeroIdentification, double poids) {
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
        System.out.println("=== CANARD ===");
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
        return "CANARD " + super.toString() + " | Prix: " + prixAuKilo + " €/kg | " + 
               (isPretAAbattre() ? "✓ Prêt" : "✗ Pas prêt");
    }
}