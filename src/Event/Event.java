package Event;

import java.io.Serializable;

import Interface.EventInterface;

/**
 * <p> Classe Event générique dont seront héritées les classes Birth, Death et Mariage
 * car ayant les mêmes attributs et méthodes </p>
 * 
 * @author BONNEMAIN Nattan, MARCIALIS Jody
 * @version 1.1
 */
abstract class Event implements EventInterface, Serializable{
	private static final long serialVersionUID = 1L;
	protected String date;
	protected String place;
	
	/**
	 * <p> Permet de créer un évènement relatif à un des membres d'une famille</p>
	 * @param date
	 * @param place
	 */
	protected Event(String date, String place) {
		this.date = date;
		this.place = place;
	}
	
	/**
	 * 
	 * @return date
	 */
	public String getDate() {
		return date;
	}
	
	/**
	 * 
	 * @return place
	 */
	public String getPlace() {
		return place;
	}
	
	/**
	 * 
	 * @param date
	 */
	public void setDate(String newDate) {this.date = newDate;}
	
	/**
	 * 
	 * @param place
	 */
	public void setPlace(String newPlace) {this.place = newPlace;}
	
	
	@Override
	public String toString() {
		return "Date -> " + date + " | Place -> " + place;
	}
}
