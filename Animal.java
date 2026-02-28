/**
 *
 * Class representing an animal
 *
 * @author Mariia Chesnova
 * @version V-36
 *
 */
public class Animal implements Movable {

    // Properties
    protected String name;
    private String species;
    protected int energy;    // 0-100
    protected boolean isHungry;

    /**
     * Constructor
     *
     * @param name      Animal name
     * @param species   Animal species
     * @param energy    Initial energy level
     */
    public Animal(String name, String species, int energy) {

        System.out.println("Creating animal: name = " + name + ", species = " + species);

        this.name = name;
        this.species = species;
        this.energy = energy;
        this.isHungry = true;
    }

    /**
     * Feed the animal
     */
    public void feed() throws AnimalExceptions.NotHungryException {

        if (!isHungry) {
            throw new AnimalExceptions.NotHungryException(name + " is not hungry.");
        }

        energy += 20;

        if (energy > 100) {
            energy = 100;
        }

        isHungry = false;
    }

    /**
     * Animal movement decreases energy
     */
    public void move() throws AnimalExceptions.NoEnergyException {

        if (energy <= 0) {
            throw new AnimalExceptions.NoEnergyException(name + " has no energy to move.");
        }

        System.out.println(name + " is moving.");

        energy -= 15;

        if (energy <= 0) {
            energy = 0;
            isHungry = true;
            System.out.println(name + " is tired and hungry.");
        }
    }

    /**
     * Display current state
     */
    public void showStatus() {

        System.out.println("Animal: " + name);
        System.out.println("Species: " + species);
        System.out.println("Energy: " + energy);
        System.out.println("Hungry: " + isHungry);
        System.out.println("-------------------------");
    }

    /**
     * Returns the name of the animal.
     *
     * @return Animal name
     */
    public String getName() {

        // Return name
        return name;
    }

    /**
     * Returns the species of the animal.
     *
     * @return Animal species
     */
    public String getSpecies() {

        // Return species
        return species;
    }

    /**
     * Returns the current energy level.
     *
     * @return Energy value (0–100)
     */
    public int getEnergy() {

        // Return energy
        return energy;
    }

    /**
     * Returns whether the animal is hungry.
     *
     * @return true if hungry, otherwise false
     */
    public boolean isHungry() {

        // Return hunger state
        return isHungry;
    }

    /**
     * Sets a new name for the animal.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets a new species for the animal.
     */
    public void setSpecies(String species) {
        this.species = species;
    }

    /**
     * Sets a new energy value for the animal.
     */
    public void setEnergy(int energy) {
        this.energy = energy;
    }
}