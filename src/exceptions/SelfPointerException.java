package exceptions;

/** 
 * Exception renvoyée si jamais un individu est marqué comme étant parent de lui-même 
 * 
 * @author BONNEMAIN Nattan
*/
public class SelfPointerException extends Exception {
	
	/**
	 * <p> Lève une exception si l'arbre généalogique est circulaire, si un individu est son propre parent ou enfant </p>
	 * @param message
	 */
	public SelfPointerException(String message) {
		super("Classe individu : " + message);
	}
}
