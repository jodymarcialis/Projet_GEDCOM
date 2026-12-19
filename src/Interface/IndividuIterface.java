package Interface;

import Event.Birth;
import Event.Death;
import main.Objet;
/**
 *  <p> Cette interface est implémentée par tous les individus à travers la classe mère </p>
 *  @author MARCIALIS Jody,  BONNEMAIN Nattan
 *  @version 1.0
 */
public interface IndividuIterface {
	
	/**
	 * <p> affacte un identifiant à l'individu </p>
	 * @param new_id
	 */
	public void setId(String new_id);
	
	/**
	 * 
	 * @param new_name
	 */
	public void setName(String new_name);
	
	/**
	 * 
	 * @param new_sex
	 */
	public void setSex(String new_sex);
	
	/**
	 * 
	 * @param new_famc
	 */
	public void setFamc(String new_famc);
	
	/**
	 * 
	 * @param new_fams
	 */
	public void setFams(String new_fams);
	
	/**
	 * 
	 * @return l'identifiant de l'individu
	 */
	public String getId();
	
	/**
	 * 
	 * @return le nom de l'individu
	 */
	public String getName();
	
	/**
	 * 
	 * @return le sexe de l'individu
	 */
	public String getSex();
	
	/**
	 * 
	 * @return la naissance de l'individu
	 */
	public Birth getBirth();
	
	/**
	 * 
	 * @return la mort de l'individu
	 */
	public Death getDeath();
	
	/**
	 * 
	 * @return les enfants de l'individu s'il en a (sous forme de chaîne de texte)
	 */
	public String getFamc();
	
	/**
	 * 
	 * @return les frères/soeurs de l'individu s'il en a (sous forme de chaîne de texte)
	 */
	public String getFams();
	
	/**
	 * 
	 * @return le(s) medium(media) rattaché  l'individu s'il en a 
	 */
	public Objet getMedia();
	
	/**
	 * 
	 * @return les attributs de l'instance
	 */
	public String toString();

}
