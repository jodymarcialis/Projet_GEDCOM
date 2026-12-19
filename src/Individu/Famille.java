package Individu;
 
import java.util.*;

import Event.Mariage;
import exceptions.*;
import main.Objet;

/**
 * <p> Classe gérant les familles mentionnées dans le fichier GEDCOM </p>
 * 
 * @author MARCIALIS Jody,  BONNEMAIN Nattan
 * @version 1.0
 * 
*/
public class Famille {
 
	private String id;
	private Individu husb;
	private Individu wife;
	private List<Individu> child;
	private Mariage marr;
	private Objet media;
	private ArrayList<Individu> members;	
	private ArrayList<String> childrenIds;
	private ArrayList<String> siblings;
	
	/**
	 * <p> constructeur de la famille. Chaque famille peut posséder des enfants qui sont stockés dans une arrayList, 
	 * s'être marié (obligatoirement), et possède un objet (obligatoirement) </p>
	 * @param id
	 */
	public Famille(String id) {
		this.id = id;
		this.child = new ArrayList<>();
		this.marr = new Mariage();
		this.media = new Objet();
	}
 
	/**
	 * @param new_id
	 */
	public void setId (String new_id) {
		id = new_id;
	}
	
	/**
	 * 
	 * @param husband
	 * @throws GenderMismatchException
	 * @throws UnknownReferenceException
	 */
	public void setHusb (Individu husband) throws GenderMismatchException, UnknownReferenceException {
		if(husband == null) {
			throw new UnknownReferenceException("Individu inexistant");
		}
		if(husband.getSex().equals("F")) {
			throw new GenderMismatchException(
				"Impossible de mettre " + husband.getId() + "comme père car c'est une femme."
			);
		}
		husb = husband;
	}
	
	/**
	 * 
	 * @param new_husb
	 */
	public void set_Husb(Husband new_husb) {
		husb = new_husb;
	}
	
	/**
	 * 
	 * @param individu
	 * @throws GenderMismatchException
	 * @throws UnknownReferenceException
	 */
	public void setWife (Individu wife2) throws GenderMismatchException, UnknownReferenceException {
		if(wife2 == null) {
			throw new UnknownReferenceException("Individu inexistant");
		}
		if(wife2.getSex().equals("M")) {
			throw new GenderMismatchException(
				"Impossible de mettre " + wife.getId() + "comme mère car c'est un homme."
			);
		}
		wife = wife2;
	}
	
	/**
	 * 
	 * @param new_wife
	 */
	public void set_Wife(Wife new_wife) {
		wife = new_wife;
	}
 
	/**
	 * 
	 * @return l'identifiant de la famille
	 */
	public String getId () {
		return id;
	}
	
	/**
	 * 
	 * @return Individu (husb)
	 */
	public Individu getHusb () {
		return husb;
	}
	
	/**
	 * 
	 * @return Individu (wife)
	 */
	public Individu getWife () {
		return wife;
	}
	
	/**
	 * 
	 * @return List<Individu> (child)
	 */
	public List<Individu> getList () {
		return child;
	}
	
	/**
	 * 
	 * @return media (Objet)
	 */
	public Objet getMedia() {
		return media;
	}
	
	/**
	 * 
	 * @return marr
	 */
	public Mariage getMar() {
		return marr;
	}
	
	/**
	 * <p> Renvoie une arrayList contenant l'identifiant des enfants de la famille</p>
	 * @return childrenIds
	 */
	public ArrayList<String> getChildrenIds(){return childrenIds;}
	
	/**
	 * <p> Renvoie une arrayList contenant la fraterie de la famille</p>
	 * @return siblings
	 */
    public ArrayList<String> getSiblingIds(){return siblings;}
    
    /**
     * <p>Renvoie une arrayList contenant les membres de la famille</p>
     * @return members
     */
    public ArrayList<Individu> getMembers(){return members;}
 

	/**
	 * <p> Méthode affichant le nom des enfants de la famille </p>
	 * 
	 * @return String contenant les noms
	 */
    public String afficheChildren() {
    	System.out.println("----- Enfants de la famille " + this.id + " -----");
    	for(int i = 0; i < child.size(); i++) {
    		System.out.println("-> " + child.get(i).getName());
    	}
    	System.out.println("------------------------");
    	return "";
    }
 
    @Override
    public String toString() {
    	String h = (husb == null) ? "?" : (husb.getId() + "/" + husb.getName());
    	String w = (wife == null) ? "?" : (wife.getId() + "/" + wife.getName());
    	String children = child.stream().map(Individu::getId).toList().toString();
 
    	/* Equivalent de children ->
 
    	  List<String> ids = new ArrayList<>();
    	  for(Individu i : child) {
    	      ids.add(i.getId());
    	  }
 
    	*/
 
    	return "----- Famille " + id + " -----"
    			+ "Husb -> " + h
    			+ ", Wife -> " + w
    			+ "\nEnfants -> " + children
    			+ "\nLieu du mariage -> " + marr.getPlace()
    			+ "\nDate du mariage -> " + marr.getDate()
    			+ "\nMedia -> " + media.toString()
    			+ "\n------------------------";
    }
}