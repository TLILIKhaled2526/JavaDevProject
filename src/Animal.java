public class Animal {

    String family;
    String name;
    int age;
    boolean isMammal;

    // Constructeur paramétré
    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }

    // Redéfinition pour afficher les infos
    @Override
    public String toString() {
        return "Animal [Family=" + family +
                ", Name=" + name +
                ", Age=" + age +
                ", IsMammal=" + isMammal + "]";
    }
}
