package exceptions;

/** 
 * Exception renvoyée en cas d'assignation d'un individu n'ayant pas le bon genre 
 * Assignation d'un homme en tant que mère ou d'une femme en tant que père
 * 
 * @author BONNEMAIN Nattan
*/
public class GenderMismatchException extends Exception {
	
	/**
	 * <p> Lève une exception si l'individu est de sexe masculin mais indiqué Femme (Wife), 
	 * ou si c'est un individu de sexe féminin, mais indiqué comme Husband</p>
	 * @param message
	 */
	public GenderMismatchException(String message) {
		super("Classe individu : " + message);
	}
}
