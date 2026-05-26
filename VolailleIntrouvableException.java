public class VolailleIntrouvableException extends Exception {
    public VolailleIntrouvableException (String id){
        super ("La volaille avec l'id :" + id + " n'existe pas dans l'elevage") ;
    }
}