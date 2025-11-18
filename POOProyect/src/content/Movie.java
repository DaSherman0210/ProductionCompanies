
package content;
import pooproyect.Validation;
import staff.*;

public abstract class Movie extends AudiovisualContent{
    
     //Attributes 
    private int oscarsWon;
    private double earnings;
    private double duration;
     
    //Constructors
     
    public Movie(){
        this.oscarsWon = 0;
        this.earnings = 0;
        this.duration = 0;
     }
    
    public Movie(String id, String title, String synopsis, String releaseDate, String genre, Director director, double rating, String originalLanguage, int oscarsWon, double earnings, double duration){
     
        super(id, title, synopsis, releaseDate, genre, director, rating, originalLanguage);
        this.setOscarsWon(oscarsWon);
        this.setEarnings(earnings);
        this.setDuration(duration);
     }
     
    //SETS
     
    public final void setOscarsWon(int oscarsWon){
       Validation.validatePositiveNumber(oscarsWon);
       this.oscarsWon = oscarsWon;
     }
     
    public final void setEarnings(double earnings){
        Validation.validatePositiveDouble(earnings);
        this.earnings = earnings;
    }
     
    public final void setDuration(double duration){
        Validation.validatePositiveDouble(duration);
        this.duration = duration;
    }
     
     // GETS
     
     public int getOscarsWon(){
        return this.oscarsWon;
    }
     
    public double getEarnings(){
        return this.earnings;
    }
    
    public double getDuration(){
        return this.duration;
    }
     
     
    //toString
    @Override
    public String toString(){
        String str = super.toString() + "\nOscars won: " + this.oscarsWon + "\nEarnings: " + this.earnings + "\nDuration: " + this.duration;
        return str;
    }
    //Abstract methods heredated
    @Override
    public double calculateTotalDuration(){
        return duration / 60.0;
    }
    @Override
    public abstract double calculateProductionBudget();
}
