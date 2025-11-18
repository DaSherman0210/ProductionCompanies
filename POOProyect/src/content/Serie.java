
package content;

import pooproyect.Validation;
import staff.Director;

public abstract class Serie extends AudiovisualContent{
     //Attributes 
    private int seasons;
    private int chapters;
    private double averageChapterDuration;
   
    //Constructors
    public Serie(){
    this.seasons = 0;
    this.chapters = 0;
    this.averageChapterDuration = 0;
   }
    public Serie(String id, String title, String synopsis, String releaseDate, String genre, Director director, Double rating, String originalLanguage, int seasons, int chapters, double averageChapterDuration){
        super(id, title, synopsis, releaseDate, genre, director, rating, originalLanguage);
        this.setSeasons(seasons);
        this.setChapters(chapters);
        this.setAverageChapterDuration(averageChapterDuration);
    }
    
    //SETTERS 
    public final void setSeasons(int seasons){
        Validation.validatePositiveNumber(seasons);
        this.seasons = seasons;
    }
    public final void setChapters(int chapters){
        Validation.validatePositiveNumber(chapters);
        this.chapters = chapters;
    }
    public final void setAverageChapterDuration(double averageChapterDuration){
        Validation.validatePositiveDouble(averageChapterDuration);
        this.averageChapterDuration = averageChapterDuration;
    }
    
     // GETTERS
    public int getSeasons(){
        return this.seasons;
    }
    public int getChapters(){
        return this.chapters;
    }
    public double getAverageChapterDuration(){
        return this.averageChapterDuration;
    }

    //toString
    @Override
    public String toString(){
        String str = super.toString() + "\nNumber of seasons: " + this.seasons + "\nNumber of chapters: " + this.chapters + 
                    "\nAverage of chapter duration: " + this.averageChapterDuration;
        return str;
    }
    
    //Abstract methods heredated
    @Override
    public double calculateTotalDuration() {
        double a = (this.getAverageChapterDuration() * this.getSeasons() * this.getChapters())/60;
        return a;
    }

    @Override
    public abstract double calculateProductionBudget();

}
