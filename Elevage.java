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
    public void enregistrerVolaille(Volaille volaille) throws VolailleDejaExistanteException {
        for (Volaille v : volailles) {
            if (v.getNumeroIdentification().equals(volaille.getNumeroIdentification())) {
                throw new VolailleDejaExistanteException(volaille.getNumeroIdentification());
            }
        }
        volailles.add(volaille);
        System.out.println("Volaille " + volaille.getNumeroIdentification() + " enregistree");
    }

    // Afficher toutes les volailles
    public void afficherVolailles() {
        System.out.println("\n========================================");
        System.out.println("     ELEVAGE : " + nom);
        System.out.println("========================================");
        System.out.println("Total de volailles : " + volailles.size());
        System.out.println();

        if (volailles.isEmpty()) {
            System.out.println("Aucune volaille dans l'elevage");
            return;
        }

        for (Volaille v : volailles) {
            System.out.println(v);
        }
        System.out.println();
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
        System.out.println("  VOLAILLES PRETES A ETRE ABATTUES");
        System.out.println("========================================");

        List<Volaille> pretes = getVolaillesPretesAAbattre();

        if (pretes.isEmpty()) {
            System.out.println("Aucune volaille prete a etre abattue");
            return;
        }

        Collections.sort(pretes, new Comparator<Volaille>() {
            @Override
            public int compare(Volaille v1, Volaille v2) {
                return Double.compare(v2.getPoids(), v1.getPoids());
            }
        });

        System.out.println("Nombre de volailles pretes : " + pretes.size());
        System.out.println("\nTriees par poids (decroissant) :");
        System.out.println();

        for (Volaille v : pretes) {
            System.out.println(v);
        }
        System.out.println();
    }

    // Calculer les revenus estimés
    public void calculerRevenusEstimes() {
        System.out.println("\n========================================");
        System.out.println("       REVENUS ESTIMES");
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

        System.out.println("Canards prets : " + nbCanards + " | Revenus : " +
                String.format("%.2f", totalCanards) + " euros");
        System.out.println("Poulets prets : " + nbPoulets + " | Revenus : " +
                String.format("%.2f", totalPoulets) + " euros");
        System.out.println("----------------------------------------");
        System.out.println("TOTAL ESTIME : " + String.format("%.2f", (totalCanards + totalPoulets)) + " euros");
        System.out.println();
    }

    // Mettre à jour le prix des canards
    public void majPrixCanards(double nouveauPrix) throws PrixInvalideException {
        for (Volaille v : volailles) {
            if (v instanceof Canard) {
                v.majPrix(nouveauPrix);
            }
        }
        System.out.println("Prix des canards mis a jour : " + nouveauPrix + " euros/kg");
    }

    // Mettre à jour le prix des poulets
    public void majPrixPoulets(double nouveauPrix) throws PrixInvalideException {
        for (Volaille v : volailles) {
            if (v instanceof Poulet) {
                v.majPrix(nouveauPrix);
            }
        }
        System.out.println("Prix des poulets mis a jour : " + nouveauPrix + " euros/kg");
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
        System.out.println("  - Canards : " + nbCanards + " (dont " + nbPretsCanards + " prets)");
        System.out.println("  - Poulets : " + nbPoulets + " (dont " + nbPretsPoulets + " prets)");
        System.out.println();
    }
}