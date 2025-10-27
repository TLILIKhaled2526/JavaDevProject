package tn.esprit.gestionzoo.entities;

public class Animal {

         String family;
         //String name;
         int age;
         boolean isMammal;
            private String name;

    public Animal() {

    }

    public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

        public Animal(String family, String name, int age, boolean isMammal) {
            this.family = family;
            this.name = name;
            this.age = age;
            this.isMammal = isMammal;
        }

        @Override
        public String toString() {
            return "tn.esprit.gestionzoo.entities.Animal [Family=" + family +
                    ", Name=" + name +
                    ", Age=" + age +
                    ", IsMammal=" + isMammal + "]";
        }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Animal other = (Animal) obj;
        return age == other.age &&
                isMammal == other.isMammal &&
                family.equalsIgnoreCase(other.family) &&
                name.equalsIgnoreCase(other.name);
    }



}
