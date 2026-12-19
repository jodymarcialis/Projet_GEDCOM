package Individu;

import java.io.Serializable;

import Event.Birth;
import Event.Death;
import Interface.IndividuIterface;
import main.Objet;

/**
 * <p> Classe gérant les individus mentionnés dans le fichier GEDCOM </p>
 * 
 * @author  BONNEMAIN Nattan
 * @version 1.1
 */
public class Individu implements IndividuIterface, Serializable{
	private static final long SerialVersionUID = 1L;
 
	protected String id;
	protected String name;
	protected String sex;
	protected Birth birth;
	protected Death death;
	protected String famc;
	protected String fams;
	protected Objet media;
	

	/**
	 * <p> constructeur de la classe  </p>
	 * @param id
	 */
    public Individu(String id) {
        this.id = id;
        this.name = "-";
        this.sex = "-";
        this.famc = "-";
        this.fams = "-";
        this.media = new Objet();
        this.birth = new Birth();
        this.death = new Death();
    }
 
    /**
     * 
     * @param new_id
     */
	public void setId(String new_id) {
		id = new_id;
	}
	
	/**
	 * 
	 * @param new_name
	 */
	public void setName(String new_name) {
		name = new_name;
	}
	
	/**
	 * 
	 * @param new_sex
	 */
	public void setSex(String new_sex) {
		sex = new_sex;
	}
	
	/**
	 * 
	 * @param new_famc
	 */
    public void setFamc(String new_famc) {
    	famc = new_famc;
    }
    
    /**
     * 
     * @param new_fams
     */
    public void setFams(String new_fams) {
    	fams = new_fams;
    }
 
    /**
     * 
     * @return id
     */
    public String getId() {return id;}
    
    /**
     * 
     * @return name
     */
    public String getName() {return name;}
    
    /**
     * 
     * @return sex
     */
    public String getSex() {return sex;}
    
    /**
     * 
     * @return birth
     */
    public Birth getBirth() {return birth; }
    
    /**
     * 
     * @return death
     */
    public Death getDeath() {return death;}
    
    /**
     * 
     * @return famc
     */
    public String getFamc() {return famc;}
    
    /**
     * 
     * @return famc
     */
    public String getFams() {return fams;}
    
    /**
     * 
     * @return media
     */
    public Objet getMedia() {return media;}
 

    @Override
    public String toString() {
		return "Individu " + id
				+ " | Name : " + name
				+ " | Sex : " + sex
				+ " | Date de naissance : " + birth.getDate()
				+ " | Lieu de naissance : " + birth.getPlace()
				+ " | Date de mort : " + death.getDate()
				+ " | Lieu de mort : " + death.getPlace()
				+ " | Famc : " + famc
				+ " | Fams : " + fams
				+ " | Media -> " + media.toString();
    }
}