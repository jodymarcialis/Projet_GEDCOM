package exceptions;

/**
 * Exception renvoyée en cas d'appel à un individu inexistant
 * 
 * @author BONNEMAIN Nattan
 */
public class UnknownReferenceException extends Exception {

	/**
	 * <p> Lève une exception si l'individu n'est pas trouvé/invalide </p>
	 * @param message
	 */
	public UnknownReferenceException(String message) {
		super("Classe indiviu : " + message);
	}
	
}
