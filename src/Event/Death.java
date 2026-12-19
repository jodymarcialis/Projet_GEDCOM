package Event;

/** 
 * <p> Classe gérant les Morts mentionnées dans le fichier GEDCOM </p>
 * 
 * @author BONNEMAIN Nattan
 * @version 1.0
*/
public class Death extends Event{
	
	private String date;
    private String place;
    
    /**
     * <p> instancie des évènements de mort </p>
     */
    public Death() {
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
