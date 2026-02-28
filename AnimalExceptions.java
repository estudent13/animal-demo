/**
 * Custom exceptions used in Animal hierarchy.
 *
 * @author Mariia Chesnova
 * @version V-36
 */
public class AnimalExceptions {

    /**
     * Thrown when trying to feed an animal that is not hungry.
     */
    public static class NotHungryException extends Exception {
        public NotHungryException(String message) {
            super(message);
        }
    }

    /**
     * Thrown when an animal does not have enough energy
     * to perform an action.
     */
    public static class NoEnergyException extends Exception {
        public NoEnergyException(String message) {
            super(message);
        }
    }

    /**
     * Thrown when a bird is not able to fly.
     */
    public static class CannotFlyException extends Exception {
        public CannotFlyException(String message) {
            super(message);
        }
    }
}