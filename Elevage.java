import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Elevage {
    private List<Volaille> volailles;
    private String nom;
    
    // Constructeur
    public Elevage(String nom) {
        this.nom = nom;
        this.volailles = new ArrayList<>();
    }
    
    // Enregistrer une nouvelle volaille
    public void enregistrerVolaille(Volaille volaille) {
        volailles.add(volaille);
        System.out.println("✓ Volaille " + volaille.getNumeroIdentification() + " enregistrée");
    }
    
    // Afficher toutes les volailles
    public void afficherVolailles() {
        System.out.println("\n========================================");
        System.out.println("     ÉLEVAGE : " + nom);
        System.out.println("========================================");
        System.out.println("Total de volailles : " + volailles.size());
        System.out.println();
        
        if (volailles.isEmpty()) {
            System.out.println("Aucune volaille dans l'élevage");
            return;
        }
        
        for (Volaille v : volailles) {
            System.out.println(v);
        }
        System.out.println();
    }
    
    // Afficher les détails de toutes les volailles
    public void afficherDetailsVolailles() {
        System.out.println("\n========================================");
        System.out.println("     DÉTAILS DES VOLAILLES");
        System.out.println("========================================\n");
        
        for (Volaille v : volailles) {
            v.afficherDetails();
        }
    }
    
    // Obtenir la liste des volailles prêtes à être abattues
    public List<Volaille> getVolaillesPretesAAbattre() {
        List<Volaille> pretes = new ArrayList<>();
        for (Volaille v : volailles) {
            if (v.isPretAAbattre()) {
                pretes.add(v);
            }
        }
        return pretes;
    }
    
    // Trier les volailles prêtes à être abattues par poids (décroissant)
    public void trierVolaillesAAbattre() {
        System.out.println("\n========================================");
        System.out.println("  VOLAILLES PRÊTES À ÊTRE ABATTUES");
        System.out.println("========================================");
        
        List<Volaille> pretes = getVolaillesPretesAAbattre();
        
        if (pretes.isEmpty()) {
            System.out.println("Aucune volaille prête à être abattue");
            return;
        }
        
        // Tri par poids décroissant
        Collections.sort(pretes, new Comparator<Volaille>() {
            @Override
            public int compare(Volaille v1, Volaille v2) {
                return Double.compare(v2.getPoids(), v1.getPoids());
            }
        });
        
        System.out.println("Nombre de volailles prêtes : " + pretes.size());
        System.out.println("\nTriées par poids (décroissant) :");
        System.out.println();
        
        for (Volaille v : pretes) {
            System.out.println(v);
        }
        System.out.println();
    }
    
    // Évaluer le prix total des volailles prêtes à être abattues
    public double evaluerPrixTotal() {
        double total = 0;
        for (Volaille v : volailles) {
            if (v.isPretAAbattre()) {
                total += v.getPoids() * v.getPrixAuKilo();
            }
        }
        return total;
    }
    
    // Calculer les revenus estimés
    public void calculerRevenusEstimes() {
        System.out.println("\n========================================");
        System.out.println("       REVENUS ESTIMÉS");
        System.out.println("========================================");
        
        double totalCanards = 0;
        double totalPoulets = 0;
        int nbCanards = 0;
        int nbPoulets = 0;
        
        for (Volaille v : volailles) {
            if (v.isPretAAbattre()) {
                double valeur = v.getPoids() * v.getPrixAuKilo();
                if (v instanceof Canard) {
                    totalCanards += valeur;
                    nbCanards++;
                } else if (v instanceof Poulet) {
                    totalPoulets += valeur;
                    nbPoulets++;
                }
            }
        }
        
        System.out.println("Canards prêts : " + nbCanards + " | Revenus : " + 
                         String.format("%.2f", totalCanards) + " €");
        System.out.println("Poulets prêts : " + nbPoulets + " | Revenus : " + 
                         String.format("%.2f", totalPoulets) + " €");
        System.out.println("----------------------------------------");
        System.out.println("TOTAL ESTIMÉ : " + String.format("%.2f", (totalCanards + totalPoulets)) + " €");
        System.out.println();
    }
    
    // Mettre à jour le prix des canards
    public void majPrixCanards(double nouveauPrix) {
        for (Volaille v : volailles) {
            if (v instanceof Canard) {
                v.majPrix(nouveauPrix);
            }
        }
        System.out.println("✓ Prix des canards mis à jour : " + nouveauPrix + " €/kg");
    }
    
    // Mettre à jour le prix des poulets
    public void majPrixPoulets(double nouveauPrix) {
        for (Volaille v : volailles) {
            if (v instanceof Poulet) {
                v.majPrix(nouveauPrix);
            }
        }
        System.out.println("✓ Prix des poulets mis à jour : " + nouveauPrix + " €/kg");
    }
    
    // Statistiques
    public void afficherStatistiques() {
        System.out.println("\n========================================");
        System.out.println("         STATISTIQUES");
        System.out.println("========================================");
        
        int nbCanards = 0;
        int nbPoulets = 0;
        int nbPretsCanards = 0;
        int nbPretsPoulets = 0;
        
        for (Volaille v : volailles) {
            if (v instanceof Canard) {
                nbCanards++;
                if (v.isPretAAbattre()) nbPretsCanards++;
            } else if (v instanceof Poulet) {
                nbPoulets++;
                if (v.isPretAAbattre()) nbPretsPoulets++;
            }
        }
        
        System.out.println("Total volailles : " + volailles.size());
        System.out.println("  - Canards : " + nbCanards + " (dont " + nbPretsCanards + " prêts)");
        System.out.println("  - Poulets : " + nbPoulets + " (dont " + nbPretsPoulets + " prêts)");
        System.out.println();
    }
}