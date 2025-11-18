
package content;

import interfaces.LiveAction;
import java.util.ArrayList;
import staff.Director;

public class LiveActionSeries extends Serie implements LiveAction{
    
     //Attributes
    private boolean scriptSupervisor;
    private ArrayList<String> locations;
    
     //Constructors
    
public LiveActionSeries(){
    this.scriptSupervisor = true;
    this.locations = null;
}    
public LiveActionSeries(String id, String title, String synopsis, String releaseDate, String genre, Director director, Double rating, String originalLanguage, int seasons, int chapters, double averageChapterDuration, boolean scriptSupervisor){
super(id, title, synopsis, releaseDate, genre, director, rating, originalLanguage, seasons, chapters, averageChapterDuration);
 this.setScriptSupervisor(scriptSupervisor);
 this.locations = new ArrayList<>();
}
     // SETTERS
public final void setScriptSupervisor(boolean scriptSupervisor){
    this.scriptSupervisor = scriptSupervisor;
}
     // GETTERS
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
    String str = super.toString() + "\nWas there a scriptSupervisor: " + this.scriptSupervisor;
     for(int i=0; i<this.locations.size(); i++){
        str += this.locations.get(i) + "\t";
    }
    return str;
}    
     //Abstract method overwritten
   @Override
    public double calculateProductionBudget(){
    double baseCost = this.getCast().size() * 5000;
    double seasonsCost = this.getSeasons() * 20000;
    double totalLocationCost = this.locations.size() * 2500;
    double scriptSupervisorCost = 0.0;
    if (this.scriptSupervisor) { scriptSupervisorCost = 1000;}
    double totalBudget = baseCost + seasonsCost + totalLocationCost + scriptSupervisorCost;
  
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