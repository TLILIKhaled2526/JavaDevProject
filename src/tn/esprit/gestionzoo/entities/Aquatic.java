package tn.esprit.gestionzoo.entities;

public class Aquatic extends Animal{
    protected String habitat;

    public Aquatic(String habitat){
        super();
        this.habitat = habitat;
    }
    public String getHabitat() {
        return habitat;
    }
    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    @Override
    public String toString() {
        return "Aquatic Animal [habitat = " + habitat + "]";
    }

    public void swim() {
        System.out.println("This aquatic animal is swimming.");
    }


}
