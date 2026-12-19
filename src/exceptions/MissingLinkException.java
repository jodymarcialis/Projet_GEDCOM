package exceptions;

/** 
 * Exception renvoyée si jamais un individu est marqué comme enfant d'une famille
 * mais n'étant pas déclaré par cette famille comme étant un de ses enfants 
 * -> il n'est pas dans la liste CHILD 
 * 
 * @author BONNEMAIN Nattan
*/
public class MissingLinkException extends Exception {
	
	/**
	 * <p> Lève une exception si un enfant n'a pas d'identifiant, mais est quand même rattaché à un famille, ou l'inverse</p>
	 * @param message
	 */
	public MissingLinkException(String message) {
		super("Classe Individu : " + message);
	}
}
 