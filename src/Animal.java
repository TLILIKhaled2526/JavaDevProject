public class Animal {

        String family;
        String name;
        int age;
        boolean isMammal;

        public Animal(String family, String name, int age, boolean isMammal) {
            this.family = family;
            this.name = name;
            this.age = age;
            this.isMammal = isMammal;
        }

        @Override
        public String toString() {
            return "Animal [Family=" + family +
                    ", Name=" + name +
                    ", Age=" + age +
                    ", IsMammal=" + isMammal + "]";
        }

    // ✅ Vérifier unicité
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
