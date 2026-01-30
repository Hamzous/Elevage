public abstract class Volaille {
    protected double poids;
    protected String numeroIdentification;
    protected int age; // en semaines
    
    // Constructeur
    public Volaille(String numeroIdentification, double poids) {
        this.numeroIdentification = numeroIdentification;
        this.poids = poids;
        this.age = 3; // Arrivent à 3 semaines
    }
    
    // Getters
    public double getPoids() {
        return poids;
    }
    
    public String getNumeroIdentification() {
        return numeroIdentification;
    }
    
    public int getAge() {
        return age;
    }
    
    // Setters
    public void setPoids(double poids) {
        this.poids = poids;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    // Méthodes abstraites (à implémenter dans les sous-classes)
    public abstract void enregistrerPrix(double prix);
    public abstract double getPrixAuKilo();
    public abstract double getPoidsAbattage();
    public abstract boolean isPretAAbattre();
    public abstract void afficherDetails();
    public abstract void majPrix(double nouveauPrix);
    
    @Override
    public String toString() {
        return "N°" + numeroIdentification + " | Poids: " + poids + " kg | Age: " + age + " semaines";
    }
}