package Interface;

/**
 *  <p> Cette interface est implémentée par chaque évènement</p>
 *  @author MARCIALIS Jody,  BONNEMAIN Nattan
 *  @version 1.0
 */
public interface EventInterface {
	
	/**
	 * 
	 * @return la date d'un évènement
	 */
	public String getDate();
	
	/**
	 * 
	 * @return le lieu où s'est passé l'évènement
	 */
	public String getPlace();
	
	/**
	 * 
	 * @param newDate
	 */
	public void setDate(String newDate);
	
	/**
	 * 
	 * @param newPlace
	 */
	public void setPlace(String newPlace);
	
	/**
	 * 
	 * @return les attributs de chaque instance
	 */
	public String toString();

}
