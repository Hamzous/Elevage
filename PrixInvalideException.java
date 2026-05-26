public class PrixInvalideException extends Exception {
    public PrixInvalideException ( double prix) {
        super(" Prix invalide : " + prix + "euros. Veuillez entrer un prix superieur a 0" ) ;
    }
}