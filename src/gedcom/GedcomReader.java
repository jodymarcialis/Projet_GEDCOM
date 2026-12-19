package gedcom;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import exceptions.UnknownReferenceException;

/** 
 * <p> Classe contenant la méthode de lecture du fichier GEDCOM associé </p>
 * 
 * @author BONNEMAIN Nattan
 * @version 1.0
*/
public class GedcomReader {
	
	/**
	 * <p> Lit le fichier .ged ligne par ligne, puis l'analyse avec le GedcomParser
	 * @param file
	 * @param gp
	 * @throws UnknownReferenceException 
	 */
	public static void GReader(String file, GedcomParser gp) throws UnknownReferenceException {
		
		try(BufferedReader reader = new BufferedReader(new FileReader(file))){
			
			String line, id="";
			
			while((line = reader.readLine()) != null) {
				System.out.println(line);
				id = gp.lineAnalyze(line, id);
			}
			
		} catch (FileNotFoundException FNFe) {
			FNFe.printStackTrace();
		} catch (IOException IOe) {
			IOe.printStackTrace();
		}
		
		// System.out.println();System.out.println();
		// System.out.println("Requetage : ");
	}
}
