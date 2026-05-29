public class Canard extends Volaille {
    private static double prixAuKilo = 5.5; // Prix par défaut
    private static final double POIDS_ABATTAGE = 3.5; // Poids d'abattage fixe pour canards
    
    // Constructeur
    public Canard(String numeroIdentification, double poids) throws PoidsInvalideException{
        super(numeroIdentification, poids);
    }
    
    @Override
    public void enregistrerPrix(double prix) throws PrixInvalideException{
        if (prix <= 0) {
            throw new PrixInvalideException(prix) ;
        }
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
    public void majPrix(double nouveauPrix) throws PrixInvalideException{
        if (nouveauPrix <= 0) {
            throw new PrixInvalideException(nouveauPrix) ;
        }
        prixAuKilo = nouveauPrix;
    }
    
    @Override
    public void afficherDetails() {
        System.out.println("=== CANARD ===");
        System.out.println("Numéro: " + numeroIdentification);
        System.out.println("Poids: " + poids + " kg");
        System.out.println("Age: " + age + " semaines");
        System.out.println("Prix au kilo: " + prixAuKilo + " Euros ");
        System.out.println("Poids d'abattage: " + POIDS_ABATTAGE + " kg");
        System.out.println("Prêt à abattre: " + (isPretAAbattre() ? "OUI" : "NON"));
        if (isPretAAbattre()) {
            System.out.println( "Valeur: " + String.format("%.2f"  , (poids * prixAuKilo )) + " Euros"); 
        }
        System.out.println();
    }
    
    @Override
    public String toString() {
        return "CANARD " + super.toString() + " | Prix: " + prixAuKilo + " Euros/kg | " + 
               (isPretAAbattre() ? "✓ Prêt" : "✗ Pas prêt");
    }
}