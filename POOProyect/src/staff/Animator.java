package staff;

import pooproyect.Validation;

public class Animator extends Person{
    //Attributes 
    private String animationStyle;
    private int animatedMovies;
    
    //Constructors
    public Animator(){
        this.animationStyle = "";
        this.animatedMovies = 0;
    }
    public Animator(String id, String name, int age, String nationality, int telephoneNumber, String emailAddress, double salary, int yearsExperience, String animationStyle, int animatedMovies){
        super(id, name, age, nationality, telephoneNumber, emailAddress, salary, yearsExperience);
        this.setAnimationStyle(animationStyle);
        this.setAnimatedMovies(animatedMovies);
    }
    
    //SETS
    public final void setAnimationStyle(String animationStyle){
        Validation.validateTextNumbers(animationStyle);
        this.animationStyle = animationStyle;
    }
    public final void setAnimatedMovies(int animatedMovies){
        Validation.validatePositiveNumber(animatedMovies);
        this.animatedMovies = animatedMovies;
    }
    
     // GETS
    public String getAnimationStyle(){
        return this.animationStyle;
    }
    public int getAnimatedMovies(){
        return this.animatedMovies;
    }
    
    //toString
    @Override
    public String toString(){
        String str = super.toString() + "\nAnimation style: " + this.getAnimationStyle() + "\nAnimated movies: " + this.getAnimatedMovies();
        return str;
    }
    
    //Abstract method overwritten
    @Override
   public String showTitle(){
int xp = this.getYearsExperience();

    if (xp <= 3) {
        return "Animador Junior";
    } else if (xp <= 7) {
        return "Animador Semi Senior";
    } else {
        return "Animador Senior";
    }
    }
    @Override
    public double calculateSalary(){
        // Ejemplo: salario base + bono por película animada
        double bonusPerMovie = 400;
        return getSalary() + (animatedMovies * bonusPerMovie);
    }
}