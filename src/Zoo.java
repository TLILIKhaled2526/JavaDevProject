public class Zoo {
    Animal[] animals;
    String name;
    String city;
    int nbrCages;
    int currentNbrAnimals = 0;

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
            System.out.println(animals[i]); // appelle toString() de Animal
        }
    }

    public void addAnimal(Animal animal) {
        if (currentNbrAnimals < nbrCages) {
            animals[currentNbrAnimals] = animal;
            currentNbrAnimals++;
        }
    }

    @Override
    public String toString() {
        return "Zoo [Name=" + name +
                ", City=" + city +
                ", nbrCages=" + nbrCages +
                ", currentNbrAnimals=" + currentNbrAnimals + "]";
    }

}