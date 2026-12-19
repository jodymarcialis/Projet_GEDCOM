package Event;

/** 
 * <p> Classe gérant les Naissances mentionnées dans le fichier GEDCOM </p>
 * 
 * @author BONNEMAIN Nattan
 * @version 1.0
*/
public class Birth extends Event{
	
	private String date;
    private String place;
    
    /**
     * <p> instancie des évènements de naissance </p>
     */
    public Birth() {
        super("-","-");
    }
    
    
    @Override
    public void setDate(String new_date) {
        date = new_date;
    }
    
    @Override
    public void setPlace(String new_place) {
        place = new_place;
    }
    
    
    @Override
    public String getDate() {
        return date;
    }
    
    @Override
    public String getPlace() {
        return place;
    }
    
    
    
}
