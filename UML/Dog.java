public class Dog extends Animal {
    // Atribut tambahan
    private String breed;

    // Konstruktor tanpa parameter
    public Dog() {
        super();
        this.breed = "Unknown";
    }

    // Konstruktor dengan parameter
    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    // Getter dan Setter
    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    // Implementasi method abstrak
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof! Woof!");
    }

    // Override toString()
    @Override
    public String toString() {
        return super.toString() + ", Breed: " + breed;
    }
}
