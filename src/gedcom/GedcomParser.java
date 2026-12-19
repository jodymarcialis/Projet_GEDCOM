package gedcom;
 
import java.util.*;

import Individu.Child;
import Individu.Famille;
import Individu.Husband;
import Individu.Individu;
import Individu.Wife;
import exceptions.*;
import main.*;

/** 
 * <p> Classe contenant le parser, ainsi que les méthodes d'affichage et d'analyse associées </p>
 *
 * @author BONNEMAIN Nattan, MARCIALIS Jody
 * @version 1.1
*/
public class GedcomParser { 
	
	/** HashMap contenant tous les individus créés pendant la lecture du fichier GEDCOM */
	public HashMap<String, Individu> indivMap = new HashMap<>();
	
	/** HashMap contenant toutes les familles créées pendant la lecture du fichier GEDCOM */
	public HashMap<String, Famille> famMap = new HashMap<>();
	
	private boolean marr = false, birth = false, death = false, obj_indiv = false, obj_fam = false; 
	
	/**
	 * 
	 * @return indivMap
	 */
	public HashMap<String, Individu> getIndivMap() {return indivMap;}
	
	/**
	 * 
	 * @return famMap
	 */
	public HashMap<String, Famille> getFamMap(){return famMap;}
	
 
	/**
	 * <p> Fonction lineParser pour assurer la bonne lecture des lignes, élimine les espaces avant et après et sépare en trois parties 
	 * la ligne en utilisant les espaces comme séparateur. </p>
	 * 
	 * @param line -> Ligne à parser
	 * @return String[] -> Tableau de String contenant chaque partie de la ligne GEDCOM parsée (level, tag, value)
	 * 
	*/
 
	public String[] lineParser(String line) {
		line = line.trim();
		String[] parts = line.split(" ", 3);
		return parts;
	} 
 
	/** 
	 * <p> Fonction d'affichage de la Hashmap contenant les individus </p>
	 * 
	 * @param map
	 * 
	*/
 
	public void afficheMapI(HashMap<String, Individu> map) {
		if(map.isEmpty()) {
			System.out.println("Map vide");
		}
		else {
			for(Map.Entry<String, Individu> entry : map.entrySet()) {
				System.out.println("key -> " + entry.getKey() + " | value -> " + entry.getValue());
			}
		}
	}
 
 
	/**
	 * <p> Fonction d'affichage de la Hashmap contenant les familles </p>
	 * 
	 * @param map
	 * 
	*/
 
	public void afficheMapF(HashMap<String, Famille> map) {
		if(map.isEmpty()) {
			System.out.println("Map vide");
		}
		else {
			for(Map.Entry<String, Famille> entry : map.entrySet()) {
				System.out.println("key -> " + entry.getKey() + " | value -> " + entry.getValue());
			}
		}
	}
	
	/** 
	 * <p> Méthode permettant d'ajouter un enfant à la liste des enfants de cette famille, créée car la méthode .add() 
	 * de la Collection List ne renvoie pas d'exception </p>
	 * 
	 * @param F
	 * @param C
	 * @throws MissingLinkException afin de gérer en cas de mauvais lien de parenté famille / individu
	 * @throws UnknownReferenceException afin de gérer si l'individu donné en argument n'existe pas
	 *  
	*/
	public void addChild(Famille F, Child C) throws MissingLinkException, UnknownReferenceException{
		if(C == null) {
			throw new UnknownReferenceException("Individu inexistant");
		}
		else if(!(C.getFamc().equals(F.getId()))) {
			throw new MissingLinkException("L'individu n'a pas été attribué comme enfant de cette famille");
		}
		else {
			F.getList().add(C);
		}
	}
	
	
	/** 
	 * <p> Fonction qui analyse chaque ligne et créer les individus/familles avec tous leurs attributs </p>
	 * 
	 * @param line -> ligne du fichier GEDCOM passée en argument après l'appel à la méthode de lecture dans le main
	 * @param id afin de récupérer l'id de l'objet courant (famille / individu ) pour les assignations de nom, genre, membres etc...
	 * @return String -> renvoie l'id de l'objet courant
	 * @throws UnknownReferenceException 
	 * 
	*/
 
	public String lineAnalyze(String line, String id) throws UnknownReferenceException {
 
		if(line == null || line.trim().isEmpty()) return id; // si la ligne lue est vide, alors on ne fait rien
 
		String[] parts = lineParser(line);			// Découpe [0] = niveau, [1] = tag, [2] = valeur
		int level = Integer.parseInt(parts[0]);
		String tag = parts[1];
		String value = (parts.length >= 3) ? parts[2] : "";    //gère le cas où il n'y à pas de valeur
 
		if(level == 0) {
			// je mets les booléens de test à 0 car on n'est pas/plus 
			// dans un cas d'initialisation de mariage, de naissance ou de mort
			marr = birth = death = obj_indiv = obj_fam = false;
 
			if(parts.length == 2) { 
				// pour HEAD et TRLR, la ligne n'a que deux valeurs et non 3 donc ça bloque avec value
 
				if(tag.equals("HEAD")) return id;
				if(tag.equals("TRLR")) {
					System.out.println("La lecture du fichier est terminée");
					return id;
				}
				return id;
			}		
 
			switch(value) {
 
				case "INDI" :
					// Création d'un nouvel individu
					indivMap.put(tag, new Individu(tag));
					return tag;
				case "FAM" :
					// Création d'une nouvelle famille
					famMap.put(tag, new Famille(tag));
					return tag;
 
				default : break;
			}
		}
 
		if(level == 1) {
			if(id == null) return null; // return en cas d'id null afin de ne pas faire crash
 
			// si l'id courant est un individu
			if(indivMap.containsKey(id)) { // on vérifie qu'il existe un individu avec l'id recherché
 
				switch(tag) { 
 
					// cases pour INDI
					case "NAME" :
						indivMap.get(id).setName(value);
						return id;
					case "SEX" :
						indivMap.get(id).setSex(value);
						return id;
					case "FAMC" : // Lien vers les familles -> enfant
						indivMap.get(id).setFamc(value);
						return id;
					case "FAMS" : // Lien vers les famille -> parent
						indivMap.get(id).setFams(value);
						return id;
					case "OBJE" :
						obj_indiv = true;
						return id;
 
					default : break;
				}
			}
			
			// si l'id courant est une famille
			if(famMap.containsKey(id)) { 
				// on vérifie qu'il existe une famille avec l'id recherché
 
				switch(tag) {
 
					// cases pour FAM					
					case "HUSB" :
						
						// on crée un individu "fantôme" au cas où l'individu n'existe pas encore 
						// au moment de la création de la famille
						Individu Husband = indivMap.get(value); // on cherche l'individu référencé
						if(Husband == null) { 
							Husband = new Individu(value); 
							indivMap.put(value, Husband); 
							System.out.println("Ajout du mari dans la famille " + id);
						}
						try {
							famMap.get(id).setHusb(Husband); // on lie le mari à la famille
							System.out.println("Le mari de la famille " + id + " est modifié:");
							System.out.println(Husband.toString() + "\n");
							
							Main.writeToFile(Husband);
							System.out.println("\n\n");
						} catch (GenderMismatchException e) {
							e.printStackTrace();
						}
						return id;
						
						
					case "WIFE" :
						Individu Wife = indivMap.get(value); 
						if(Wife == null) { 
							Wife = new Individu(value);  
							indivMap.put(value, Wife);
							System.out.println("Ajout de la femme dans la famille " + id);
						}
						try {
							famMap.get(id).setWife(Wife);
							System.out.println("La femme de la famille " + id + " est modifiée.");
						} catch (GenderMismatchException e) {
							e.printStackTrace();
						}
						

						Main.writeToFile(Wife);
						System.out.println("\n\n");
						return id;
					case "CHIL" :
						Individu Child = indivMap.get(value); 
						if(Child == null) { 
							Child = new Individu(value); 
							indivMap.put(value, Child); 
							System.out.println("Ajout d'un enfant dans la famille " + id);
						}
						famMap.get(id).getList().add( Child);
						System.out.println("L'enfant de la famille " + id + " est modifié.");
						famMap.get(id).afficheChildren();
						
						Main.writeToFile(Child);
						
						System.out.println("\n\n");
						return id;
					case "OBJE" : 
						obj_fam = true;
						return id;
						
					default : break;
				}
			}
 
			switch(tag) {
 
				/*
					les booléens servent à distinguer si c'est un marriage, une naissance ou une mort 
			 		qu'on initialisera au niveau 2 car ce sont les tags DATE et PLAC qui initialisent
				 	les dates et lieux de chacun des cas suivants (on évite une ambiguïté) 
				*/
 
				case "MARR" :
					marr = true;
					break;
				case "BIRT" :
					birth = true;
					break;
				case "DEAT" :
					death = true;
					break;
 
				default : break;
			}
		}
 
		if(level == 2) {
 
			switch(tag) {
 
				case "DATE" :
					// on regarde quel booléen est actif pour savoir quelle date remplir
					if(marr) famMap.get(id).getMar().setDate(value);
					if(birth) indivMap.get(id).getBirth().setDate(value);
					if(death) indivMap.get(id).getDeath().setDate(value);
					break;
				case "PLAC" :
					// idem pour le lieu
					if(marr) famMap.get(id).getMar().setPlace(value);
					if(birth) indivMap.get(id).getBirth().setPlace(value);
					if(death) indivMap.get(id).getDeath().setPlace(value);
					break;
				case "FORM" :
					if(obj_indiv) indivMap.get(id).getMedia().setForm(value);
					else if(obj_fam) famMap.get(id).getMedia().setForm(value);
					break;
				case "TITL" :
					if(obj_indiv) indivMap.get(id).getMedia().setTitle(value);
					else if(obj_fam) famMap.get(id).getMedia().setTitle(value);
					break;
				case "FILE" :
					if(obj_indiv) {
						indivMap.get(id).getMedia().setFile(value);
					}
					else if(obj_fam) {
						famMap.get(id).getMedia().setFile(value);
					}
					break;
 
				default : break;
			}
		}


		return id;
	}
}