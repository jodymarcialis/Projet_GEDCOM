package exceptions;

/** 
 * Exception renvoyée en cas de mauvais formatage 
 * 
 * @author BONNEMAIN Nattan
 * @version 1.0
*/
public class GCIOException extends Exception { 
	
	/**
	 * <p> Lève une exception si le fichier gedcom n'est pas trouvé, ou est invalide </p>
	 * @param message
	 */
	public GCIOException(String message) {
		super("Classe  :" + message);
	}
}
