public class Zoo {


    private final int nbrCages;
    Animal[] animals;
    String name;
    String city;
    int currentNbrAnimals = 0;
    public static final int MAX_CAGES = 25;

    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        this.nbrCages = Math.max(nbrCages, 25);
        this.animals = new Animal[this.nbrCages];
    }


    public void displayZoo() {
        System.out.println("Zoo name: " + name +
                ", City: " + city +
                ", Number of cages: " + nbrCages +
                ", Animals inside: " + currentNbrAnimals);
        System.out.println("=== Liste des animaux ===");
        for (int i = 0; i < currentNbrAnimals; i++) {
            System.out.println(animals[i]);
        }
    }

    /*public void addAnimal(Animal animal) {
        if (currentNbrAnimals < nbrCages) {
            animals[currentNbrAnimals] = animal;
            currentNbrAnimals++;
        }
    }*/

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Zoo plein, impossible d’ajouter " + animal.name);
            return false;
        }
        for (int i = 0; i < currentNbrAnimals; i++) {
            if (animals[i].equals(animal)) {
                System.out.println(" " + animal.name + " existe déjà !");
                return false;
            }
        }
        animals[currentNbrAnimals] = animal;
        currentNbrAnimals++;
        System.out.println("✅ " + animal.name + " ajouté avec succès !");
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
                System.out.println("l'animal " + animal.name + " supprimé avec succès !");
                return true;
            }
        }
        System.out.println("animals " + animal.name + " introuvable.");
        return false;
    }

    public void listAnimals() {
        System.out.println("=== Animaux du zoo " + name + " ===");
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
        return "Zoo [Name=" + name +
                ", City=" + city +
                ", Animals=" + currentNbrAnimals +
                "/" + MAX_CAGES + "]";
    }






}
