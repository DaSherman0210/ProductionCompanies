
package content;

import interfaces.StopMotion;
import pooproyect.Validation;
import staff.Director;

public class StopMotionSeries extends Serie implements StopMotion{
    
     //Attributes
    private int fps;
    private String technique;
    private String dimension;
    
     //Constructors
public StopMotionSeries(){
    this.fps = 0;
    this.technique = null;
    this.dimension = null;
}
public StopMotionSeries(String id, String title, String synopsis, String releaseDate, String genre, Director director, Double rating, String originalLanguage, int seasons, int chapters, double averageChapterDuration, int fps, String technique, String dimension){
    super(id, title, synopsis, releaseDate, genre, director, rating, originalLanguage, seasons, chapters, averageChapterDuration);
    this.setFps(fps);
    this.setDimension(dimension);
    this.setTechnique(technique);
}    

     // SETTERS
public final void setFps(int fps){
    Validation.validatePositiveNumber(fps);
    this.fps = fps;
}
public final void setTechnique(String technique){
    Validation.validateText(technique);
    this.technique = technique;
}    
public final void setDimension(String dimension){
    Validation.validateText(technique);
    this.dimension = technique;
}    
     // GETTERS

public int getFps(){
    return this.fps;
}    
public String getTechnique(){
    return this.technique;
}    
public String getDimension(){
    return this.dimension;
}    
     //toString
@Override
public String toString(){
   String str = super.toString() + "\nNumber of fps: " + this.fps + "\nUsed technique: " + this.technique + "\nDimension: " + this.dimension;
    return str;
}
     //Abstract method overwritten
    @Override
public double calculateProductionBudget() {
    double fpsCost = fps * 2000;
    double timeCost = getChapters() * 300000;

    double techniqueCost = 0;
    if (technique.equalsIgnoreCase("claymation")) {
        techniqueCost = 400000;
    } else if (technique.equalsIgnoreCase("puppet")) {
        techniqueCost = 250000;
    }

    return fpsCost + timeCost + techniqueCost;
}
    //Implements methods
    @Override
    public boolean isHighFrameRate(){
   return this.getFps() > 12;
}
    @Override
    public  int calculateFramesPerHour(){
    return this.getFps() * 3600;
    }
}
