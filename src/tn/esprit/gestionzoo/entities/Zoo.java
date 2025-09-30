package tn.esprit.gestionzoo.entities;

public class Zoo {


    private final int nbrCages;
    Animal[] animals;
    //String name;
    String city;
    int currentNbrAnimals = 0;
    public static final int MAX_CAGES = 25;
    private String name; // toujours private

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Zoo(String name, String city, int nbrCages) {

        if (!TestNameNotEmpty(name))
        {
            this.name = name;
        }else {

            System.out.println("tn.esprit.gestionzoo.entities.Zoo name ne doit etre vide !"+ this.name);
        }
        this.city = city;
        this.nbrCages = Math.max(nbrCages, 25);
        this.animals = new Animal[this.nbrCages];
    }

    public boolean TestNameNotEmpty(String zooName) {
        if (zooName == null || zooName.isEmpty()) {
        return true;
        }
        return false;
    }

    public void displayZoo() {
        System.out.println("tn.esprit.gestionzoo.entities.Zoo name: " + name +
                ", City: " + city +
                ", Number of cages: " + nbrCages +
                ", Animals inside: " + currentNbrAnimals);
        System.out.println("=== Liste des animaux ===");
        for (int i = 0; i < currentNbrAnimals; i++) {
            System.out.println(animals[i]);
        }
    }

    /*public void addAnimal(tn.esprit.gestionzoo.entities.Animal animal) {
        if (currentNbrAnimals < nbrCages) {
            animals[currentNbrAnimals] = animal;
            currentNbrAnimals++;
        }
    }*/

    public boolean addAnimal(Animal animal) {
        // we test zoo is full or not
        if (isZooFull()) {
            System.out.println("tn.esprit.gestionzoo.entities.Zoo plein, impossible d’ajouter " + animal.getName());
            return false;
        }
        //we test if animal age > 0
        if (animal.age <= 0) {
            System.out.println("l'age de l'animal doit etre un nombre positif " + animal.age);
           return false;
        }
        for (int i = 0; i < currentNbrAnimals; i++) {
            if (animals[i].equals(animal)) {
                System.out.println("l'animal " + animal.getName() + " existe déjà !");
                return false;
            }
        }
        animals[currentNbrAnimals] = animal;
        currentNbrAnimals++;
        System.out.println("l'animal " + animal.getName() + " ajouté avec succès !");
        return true;
    }


    public boolean removeAnimal(Animal animal) {
        for (int i = 0; i < currentNbrAnimals; i++) {
            if (animals[i].equals(animal)) {
                // Décaler les éléments restants
                for (int j = i; j < currentNbrAnimals - 1; j++) {
                    animals[j] = animals[j + 1];
                }
                animals[currentNbrAnimals - 1] = null; // libérer dernière case
                currentNbrAnimals--;
                System.out.println("l'animal " + animal.getName() + " supprimé avec succès !");
                return true;
            }
        }
        System.out.println("animals " + animal.getName() + " introuvable.");
        return false;
    }

    public void listAnimals() {
        System.out.println("=== Animaux du zoo " + getName() + " ===");
        if (currentNbrAnimals == 0) {
            System.out.println("Aucun animal pour le moment.");
        } else {
            for (int i = 0; i < currentNbrAnimals; i++) {
                System.out.println(i + " → " + animals[i]);
            }
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < currentNbrAnimals; i++) {
            if (animals[i].equals(animal)) {
                return i;
            }
        }
        return -1;
    }

    public boolean isZooFull() {
        return currentNbrAnimals >= MAX_CAGES;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.currentNbrAnimals >= z2.currentNbrAnimals) {
            return z1;
        } else {
            return z2;
        }
    }

    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Zoo [Name=" + name +
                ", City=" + city +
                ", Animals=" + currentNbrAnimals +
                "/" + MAX_CAGES + "]";
    }






}
