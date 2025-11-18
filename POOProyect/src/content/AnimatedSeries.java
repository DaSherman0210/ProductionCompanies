
package content;

import java.util.ArrayList;
import pooproyect.Validation;
import staff.Animator;
import staff.Director;
import interfaces.Animated;

public class AnimatedSeries extends Serie implements Animated{
    
     //Attributes 
    private String renderEngine;
    private String dimension;
    private ArrayList<Animator> animators;
    
     //Constructors
public AnimatedSeries(){
    this.renderEngine = null;
    this.dimension = null;
    this.animators = null;
}
public AnimatedSeries(String id, String title, String synopsis, String releaseDate, String genre, Director director, Double rating, String originalLanguage, int seasons, int chapters, double averageChapterDuration, String renderEngine, String dimension){
    super(id, title, synopsis, releaseDate, genre, director, rating, originalLanguage, seasons, chapters, averageChapterDuration);
    this.setRenderEngine(renderEngine);
    this.setDimension(dimension);
    this.animators = new ArrayList<>();
}

     // SETTERS

public final void setRenderEngine(String renderEngine){
    Validation.validateText(renderEngine);
    this.renderEngine = renderEngine;
}    
public final void setDimension(String dimension){
    Validation.validateTextNumbers(dimension);
    this.dimension = dimension;
}    

     // GETTERS

public String getRenderEngine(){
    return this.renderEngine;
}    
public String getDimension(){
    return this.dimension;
}    
     //Unique methods 
public void addAnimator(Animator animator){
    this.animators.add(animator);
}
     //toString
@Override
public String toString(){
    String str = super.toString() + "\nRender engine: " + this.renderEngine + "\nDimension: " + this.dimension + "\n";
    for(int i=0;i<this.animators.size();i++){
        str += "\n Animators \n";
        str += this.animators.get(i) + "\t";
    }
    return str;
}
     //Abstract method overwritten
    @Override
public double calculateProductionBudget() {
    double baseCost = animators.size() * 30000;
    double timeCost = getChapters() * 200000;

    double dimensionCost = 0;
    if (dimension.equalsIgnoreCase("3D")) {
        dimensionCost = 500000;
    }

    return baseCost + timeCost + dimensionCost;
}  
    
     //Implements methods
@Override
 public void showAnimators(){
if (this.animators != null && !this.animators.isEmpty()) {
        System.out.println("Lista de Animadores:");
        for (Animator a : this.animators) {
            System.out.println(a.toString()); 
        }
    } else {
        System.out.println("No hay animadores registrados para esta producción.");
    }

}
 @Override
public String searchAnimatorsByName(String name) {
    if (this.animators == null || this.animators.isEmpty()) {
        return "La lista de animadores está vacía.";
    }

    for (Animator animator : this.animators) {
        if (animator.getName().equalsIgnoreCase(name)) { 
            return "Animador encontrado: " + animator.toString();
        }
    }

    return "Animador con el nombre '" + name + "' no encontrado.";
}
}
