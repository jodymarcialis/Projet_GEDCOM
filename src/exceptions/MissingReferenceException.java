package exceptions;

/** 
 * Exception renvoyée en cas de mauvais formatage 
 * 
 * @author MARCIALIS Jody
 * @version 1.0
*/
public class MissingReferenceException extends Exception {
	
	/**
	 * <p> Lève une exception si un membre de la famille indiqué dans le fichier gedcom
	 * est introuvable dans le graphe de la famille</p>
	 * @param message
	 */
	public MissingReferenceException(String message) {
		super("Classe Famille: " + message);
	}
}
 