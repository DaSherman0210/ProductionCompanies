
package content;

import java.util.ArrayList;
import staff.Director;
import interfaces.LiveAction;

public class LiveActionMovies extends Movie implements LiveAction{
    //Attributes 
    private boolean scriptSupervisor;
    private ArrayList<String> locations;
    
    //Constructors
    public LiveActionMovies (){
    this.scriptSupervisor = false;
    this.locations = new ArrayList<String>();
    }
    
    public LiveActionMovies (String id, String title,  String synopsis, String releaseDate, String genre, Director director, double rating, String originalLanguage, int oscarsWon, double earnings, double duration, boolean scriptSupervisor){
    
        super(id, title, synopsis, releaseDate, genre, director, rating, originalLanguage, oscarsWon, earnings, duration);
        this.setScriptSupervisor(scriptSupervisor);
        this.locations = new ArrayList<String>();
    }
    
    //Set and Gets
    public final void setScriptSupervisor(boolean scriptSupervisor){
        this.scriptSupervisor = scriptSupervisor;
    }
    
    public boolean getScriptSupervisor(){
    return this.scriptSupervisor;
    }
    
    //Unique methods 
    public void addLocations(String location){
    this.locations.add(location);
    }
    
    
    //toString
    @Override
    public String toString(){
        String str = super.toString() + "\nScript Supervisor: " + this.scriptSupervisor + "\nLocations: ";
         for(int i=0;i<this.locations.size();i++){
        str += this.locations.get(i) + "\t";}
    return str;
    }
    
    //Abstract method overwritten
    @Override
    public double calculateProductionBudget(){
    double baseCost = this.getCast().size() * 5000;
    double earningsContribution = this.getEarnings() * 0.10;
    double totalLocationCost = this.locations.size() * 2500;
    double scriptSupervisorCost = 0.0;
    if (this.scriptSupervisor) { scriptSupervisorCost = 1000;}
    double totalBudget = baseCost + earningsContribution + totalLocationCost + scriptSupervisorCost;
  
    return totalBudget;
    }
    
     //Implements methods 
       @Override
    public int getLogisticalComplexity(){
    int complexityIndex = 0;

    if (this.locations != null) {
        complexityIndex += this.locations.size() * 10;
    }
    
    if (this.getScriptSupervisor()) {
        complexityIndex += 50;
    }
    return complexityIndex;
    }
}
