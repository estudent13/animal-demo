/**
 * Subclass representing mammals.
 * Extends the Animal class and adds specific properties of mammals.
 *  @author Mariia Chesnova
 *  @version V-36
 *
 */
public class Mammal extends Animal{

    // Indicates whether the mammal has fur
    private boolean hasFur;

    /**
     *
     * @param name      Name of the animal
     * @param species   Species of the animal
     * @param energy    Initial energy level
     * @param hasFur    Indicates whether the mammal has fur
     *
     */

    public Mammal(String name, String species, int energy, boolean hasFur) {

        // Call constructor of parent class
        super(name, species, energy);

        this.hasFur = hasFur;
    }

    /**
     * Returns information about fur presence.
     *
     * @return true if the mammal has fur, otherwise false
     */
    public boolean hasFur() {
        return hasFur;
    }

    /**
     * Sets fur property.
     */
    public void setHasFur(boolean hasFur) {
        this.hasFur = hasFur;
    }
}