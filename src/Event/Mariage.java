package Event;

/**
 * <p> Classe gérant les mariages mentionnés dans le fichier GEDCOM </p>
 * 
 * @author BONNEMAIN Nattan
 * @version 1.0
 */
public class Mariage extends Event{
    
    private String date_marr;
    private String place_marr;
    
    /**
     * <p> instancie des évènements de marriage </p>
     */
    public Mariage() {
        super("-","-");
    }
    
    @Override
    public void setDate(String new_date) {
        date_marr = new_date;
    }
    
    @Override
    public void setPlace(String new_place) {
        place_marr = new_place;
    }
    
    @Override
    public String getDate() {
        return date_marr;
    }
    
    @Override
    public String getPlace() {
        return place_marr;
    }
    
}