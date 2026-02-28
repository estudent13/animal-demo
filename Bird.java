/**
 * Subclass representing birds.
 * Extends the Animal class and adds bird-specific properties and behavior.
 *
 * @author Mariia Chesnova
 * @version V-36
 */
public class Bird extends Animal{

    // Wing span of the bird (in meters)
    private double wingSpan;

    // Indicates whether the bird is able to fly
    private boolean canFly;

    /**
     * Constructor for creating a Bird object.
     *
     * @param name      Name of the animal
     * @param species   Species of the animal
     * @param energy    Initial energy level
     * @param wingSpan  Wing span of the bird
     * @param canFly    Indicates whether the bird can fly
     */

    public Bird(String name, String species, int energy, double wingSpan, boolean canFly) {

        super(name, species, energy);

        this.wingSpan = wingSpan;
        this.canFly = canFly;
    }

    /**
     * Returns the wing span of the bird.
     *
     * @return wing span in meters
     */
    public double getWingSpan() {
        return wingSpan;
    }

    /**
     * Returns whether the bird is able to fly.
     *
     * @return true if bird can fly, otherwise false
     */
    public boolean canFly() {
        return canFly;
    }

    /**
     * Makes the bird fly if it is able to.
     * Flying decreases energy. If energy reaches zero,
     * the bird becomes tired and hungry.
     *
     * @throws AnimalExceptions.NoEnergyException   if there is not enough energy
     * @throws AnimalExceptions.CannotFlyException  if the bird cannot fly
     */
    public void fly() throws AnimalExceptions.NoEnergyException,
            AnimalExceptions.CannotFlyException {

        // Check if bird is able to fly
        if (!canFly) {
            throw new AnimalExceptions.CannotFlyException(name + " cannot fly.");
        }

        // Check if bird has enough energy
        if (energy < 20) {
            throw new AnimalExceptions.NoEnergyException(name + " does not have enough energy to fly.");
        }

        // Perform flying action
        System.out.println(name + " is flying.");

        energy -= 20;

        // Update state if energy drops to zero
        if (energy <= 0) {
            energy = 0;
            isHungry = true;
            System.out.println(name + " is tired and hungry.");
        }
    }

    /**
     * Sets wing span.
     */
    public void setWingSpan(double wingSpan) {
        this.wingSpan = wingSpan;
    }

    /**
     * Sets flying ability.
     */
    public void setCanFly(boolean canFly) {
        this.canFly = canFly;
    }
}