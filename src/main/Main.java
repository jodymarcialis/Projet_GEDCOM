package main;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

import Individu.Individu;
import exceptions.MissingReferenceException;
import exceptions.UnknownReferenceException;
import gedcom.*;

/**
 * <p> classe Main où la lecture et analyse du fichier gedcom a lieu </p>
 * @author  BONNEMAIN Nattan
 * @version 1.0
 */
public class Main {
	
	/**
	 * <p>Permet de sérialiser un individu au format .ser, dans un dossier dédié</p>
	 * @param i
	 */
	public static void writeToFile(Individu i) {
		System.out.println("Sérialisation de l'individu" + i.getName());
		
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("src/serializedPerson/I_" + i.getId() + ".ser"))){
			oos.writeObject(i);
			System.out.println("L'individu a été sérialisée.");
			System.out.println("Emplacement du fichier: ");
			System.out.println(new File("src/serializedPerson/" + i.getName() + ".ser").getAbsolutePath());
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * <p> Cette méthode instancie un parser de fichier gedcom, lit le fichier en argument, 
	 * et utilise queryScanner pour scanner chaque ligne </p>
	 * @param args
	 * @throws UnknownReferenceException 
	 */
	public static void main(String[] args) throws UnknownReferenceException {
		GedcomParser gp = new GedcomParser();
		
		System.out.println("•Lecture du fichier gedcom");
		GedcomReader.GReader("doe.ged", gp);

		// GedcomReader.GReader("complet.ged", gp);
		// GedcomReader.GReader("full_test.ged", gp);
		// ^ permet de montrer les exceptions créées
		
		GedcomQuery.queryScanner(gp);
	}
}