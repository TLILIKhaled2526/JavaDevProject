package tn.esprit.gestionzoo.entities;

public class Terrestrial extends Animal {

    protected int nbrLegs;

    public Terrestrial(String family, String name, int age, boolean isMammal) {
        super(family, name, age, isMammal);

    }

    public Terrestrial(int nbrLegs) {
        this.nbrLegs = nbrLegs;
    }

    @Override
    public String toString() {
        return "Terrestrial Animal [Legs N°= " + nbrLegs + "]";
    }



}
