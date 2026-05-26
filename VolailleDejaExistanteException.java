public class VolailleDejaExistanteException extends Exception {
    public VolailleDejaExistanteException (String id){
        super ( " La volaille que vous essayer d'ajouter existe deja avec l'id :" +  id + "dans l'elevage ") ;
    }
}