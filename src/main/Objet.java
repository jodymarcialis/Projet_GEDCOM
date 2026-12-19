package main;

import java.io.Serializable;

/** 
 * <p> Classe gérant la création et la manipulation des objets associés aux individus et familles mentionnés dans le fichier GEDCOM  </p>
 * @author BONNEMAIN Nattan
 * @version 1.0
*/
public class Objet implements Serializable{
 
	private static final long serialVersionUID = 1L;
	private String form;
	private String title;
	private String file;
	
	/**
	 * <p> constructeur </p>
	 */
	public Objet() {
		this.form = "-";
		this.title = "-";
		this.file = "-";
	}
 
	/**
	 * 
	 * @param form
	 */
	public void setForm(String form) {
		this.form = form;
	}
 
	/**
	 * 
	 * @param title
	 */
	public void setTitle(String title) {
		this.title = title;
	}
 
	/**
	 * 
	 * @param file
	 */
	public void setFile(String file) {
		this.file = file;
	}
 
	/**
	 * 
	 * @return the form of the file
	 */
	public String getForm() {
		return this.form;
	}
 
	/**
	 * 
	 * @return the title of the file
	 */
	public String getTitle() {
		return this.title;
	}
 
	/**
	 * 
	 * @return 
	 */
	public String getFile() {
		return this.file;
	}
 

	
	@Override
	public String toString() {
		return "Media: " + title + "." + form + " | Lien -> " + file;
	}
}