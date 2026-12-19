package gedcom;

import java.util.*;

import Individu.Famille;
import Individu.Individu;
import exceptions.*;
import main.*;

/**
 * <p> Classe gérant l'exécution des commandes entrées par l'utilisateur dans la console </p>
 * 
 * @author BONNEMAIN Nattan
 * @version 1.0
 */
public class GedcomQuery {
	
	/**
	 * <p> Méthode renvoyant si deux individus sont mariés ou non -> renvoie une exception en cas d'individu inexistant </p>
	 * 
	 * @param I1
	 * @param I2
	 * @param gp (afin d'utiliser les méthodes et HashMaps contenues dans le GedcomParser)
	 * @return boolean
	 * @throws UnknownReferenceException
	 */
	public static boolean areMarried(Individu I1, Individu I2, GedcomParser gp) throws UnknownReferenceException{
		if(I1 == null) {
			throw new UnknownReferenceException("L'individu I1 (l-value) n'existe pas");
		}
		if(I2 == null) {
			throw new UnknownReferenceException("L'individu I2 (r-value) n'existe pas");
		}
		return ((I1.getFams().equals(I2.getFams())) && (gp.famMap.get(I1.getFams()).getMar() != null));
		
		/* 
		 *     if((I1.getFams().equals(I2.getFams())) && (gedcomParser.famMap.get(I1.getFams()).getMar() != null)) {
		 *         return true;
		 *     } else {
		 *         return false;
		 *     }
		 */
	}
	
	/** 
	 * <p> Fonction permettant à l'utilisateur d'entrer des commandes dans la console et les exécute </p>
	 * 
	 * @param gedcomParser -> afin d'utiliser les méthodes et HashMaps contenues dans le GedcomParser
	 */
	public static void queryScanner(GedcomParser gedcomParser) {
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			
			String query = sc.nextLine();
			String[] parts = query.trim().split(" ");
			Individu entryValue = new Individu("");
			Individu entryValue2 = new Individu("");
			
			if(parts.length == 3) {
				parts[1] = parts[1] + " /" + parts[2] + "/";

				
				for(Map.Entry<String, Individu> entry : gedcomParser.indivMap.entrySet()) {
					if(entry.getValue().getName().equals(parts[1])) {
						entryValue = entry.getValue();
						break;
					}
				}
				
				switch(parts[0]) {
				
					case "INFO" :
						System.out.println(entryValue.toString());
						break;
					case "CHILD" :
						if(entryValue.getFams() != "-" && gedcomParser.famMap.containsKey(entryValue.getFams())) {
							Famille fam = gedcomParser.famMap.get(entryValue.getFams());
							System.out.println("----- Enfants de " + entryValue.getName() + " -----");
							for(Individu I : fam.getList()) {
								System.out.println("-> " + I.toString());
							}
							System.out.println("--------------------------------");
						} else {
							System.out.println("L'individu n'est pas dans une famille");
						}
						break;
						
					case "SIBLINGS" :
						if(entryValue.getFamc() != "-" && gedcomParser.famMap.containsKey(entryValue.getFamc())) {
							Famille fam = gedcomParser.famMap.get(entryValue.getFamc());
							System.out.println("----- Siblings de " + entryValue.getName() + " -----");
							for(Individu I : fam.getList()) {
								if(I.equals(entryValue)) continue;
								System.out.println("-> " + I.toString());
							}
						} else {
							System.out.println("L'individu n'est pas dans une famille");
						}
						break;
						
					case "FAM" :
						boolean assert1 = !(entryValue.getFamc().equals("-")); //est enfant
						boolean assert2 = !(entryValue.getFams().equals("-")); //est parent
						boolean assert3 = gedcomParser.famMap.containsKey(entryValue.getFamc()); //la famille dont l'individu est enfant existe
						boolean assert4 = gedcomParser.famMap.containsKey(entryValue.getFams()); //la famille dont l'individu est parent existe
						
						if((assert1 || assert2) && ((assert1 && assert3) || (assert2 && assert4))) {
							List<Individu> members = new ArrayList<>();
							if(assert1) {
								Famille famC = gedcomParser.famMap.get(entryValue.getFamc());
								members.add(famC.getHusb());
								members.add(famC.getWife());
								members.addAll(famC.getList());
								System.out.println(members
										.stream()
										.filter(Objects::nonNull)
										.map(Individu::getName)
										.toList()
										.toString()
								);
								
							} else if(assert2 && !assert1) {
								Famille famS = gedcomParser.famMap.get(entryValue.getFams());
								members.add(famS.getHusb());
								members.add(famS.getWife());
								members.addAll(famS.getList());
								System.out.println(members
										.stream()
										.filter(Objects::nonNull)
										.map(Individu::getName)
										.toList()
										.toString()
								);
							}
						} else {
							System.out.println("L'individu n'est pas dans une famille");
						}
						break;
					case "STOP" :
						System.out.println("Fin");
						sc.close();
						
					default : break;	
				}
			}
			
			if(parts.length == 5) {
				String name_1 = parts[0] + " /" + parts[1] + "/";
				String name_2 = parts[3] + " /" + parts[4] + "/";
				
				for(Map.Entry<String, Individu> entry : gedcomParser.indivMap.entrySet()) {
					if(entry.getValue().getName().equals(name_1)) {
						entryValue = entry.getValue();
					}
					if(entry.getValue().getName().equals(name_2)) {
						entryValue2 = entry.getValue();
					}
				}
				
				switch(parts[2]) {
					case "MARRIED" :
						boolean married = false;
						try {
							married = areMarried(entryValue, entryValue2, gedcomParser);
						} catch (UnknownReferenceException URe) {
							URe.printStackTrace();
						}
						if(married) {
							System.out.println(name_1 + " et " + name_2 + " sont mariés");
						} else {
							System.out.println(name_1 + " et " + name_2 + " ne sont pas mariés");
						}
					default : break;
				}
			}
		}
	}	
}