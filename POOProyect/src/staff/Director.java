package staff;

import java.util.ArrayList;
import pooproyect.Validation;


public class Director extends Person{
    //Attributes 
    private int directedMovies;
    private ArrayList<String> awards;
    
      //Constructors
    public Director(){
        this.directedMovies = 0;
        this.awards = new ArrayList<>();
    }
    public Director(String id, String name, int age, String nationality, int telephoneNumber, String emailAddress, double salary, int yearsExperience, int directedMovies){
        super(id, name, age, nationality, telephoneNumber, emailAddress, salary, yearsExperience);
        this.setDirectedMovies(directedMovies);
        this.awards = new ArrayList<>();
    }
    
    //SETS
    public final void setDirectedMovies(int directedMovies){
        Validation.validatePositiveNumber(directedMovies);
        this.directedMovies = directedMovies;
    }
    
     // GETS
    public int getDirectedMovies(){
        return this.directedMovies;
    }
    
    //Unique methods
    public void addAwards(String awards){
        this.awards.add(awards);
    }
    
    public double averageFilmsPerYear(){
        if (getYearsExperience() == 0) return 0;
        return directedMovies / getYearsExperience();
    }
    
    //toString
    @Override
    public String toString(){
        String str = super.toString() + "\nDirected movies: " + this.getDirectedMovies();
        return str;
    }
    
    //Abstract method overwritten
    @Override
    public String showTitle(){
        if (this.getYearsExperience() < 2) {
            return "Director Novel";
        } else if (this.getYearsExperience() >= 2 && this.getYearsExperience() <= 5) {
            return "Director Junior";
        } else if (this.getYearsExperience() >= 6 && this.getYearsExperience() <= 10) {
            return "Director Senior";
        } else if (this.getYearsExperience() >= 11 && this.getYearsExperience() <= 15) {
            return "Director Experto";
        } else {
            return "Director Máster";
        }
    }
    
    @Override
    public double calculateSalary(){
        // Ejemplo: salario base + bono por película dirigida + bono por experiencia
        double bonusPerMovie = 500;
        double experienceBonus = getYearsExperience() * 100;
        return getSalary() + (directedMovies * bonusPerMovie) + experienceBonus;
    }

}