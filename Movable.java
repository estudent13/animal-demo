/**
 * Interface representing objects that can move.
 * @author Mariia Chesnova
 * @version V-34
 */
public interface Movable {

    /**
     * Performs movement action.
     */
    void move() throws AnimalExceptions.NoEnergyException;
}