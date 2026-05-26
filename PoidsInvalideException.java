public class PoidsInvalideException extends Exception {
    public PoidsInvalideException (double poids){
        super ("Poids Invalide : " + poids + " kg. Veuillez selctionner un poids superieur a 0") ;
        
    }
}