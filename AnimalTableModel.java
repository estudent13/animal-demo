// Import classes for working with tables
import javax.swing.table.*;

/**
 *
 * Class for managing a table of Animal objects.
 * Extends the default table model.
 *
 * @author Mariia Chesnova
 * @version V-36
 *
 */
public class AnimalTableModel extends DefaultTableModel {

    /**
     * Constructor that creates the table structure.
     */
    public AnimalTableModel() {

        // Call parent constructor
        super();

        // Add columns to the table
        addColumn("Name");
        addColumn("Species");
        addColumn("Energy");
        addColumn("Hungry");
        addColumn("Type");
        addColumn("Fur");
        addColumn("Wing Span");
    }

    /**
     * Public method that adds an Animal object to the table.
     *
     * @param a Animal object to be added
     */
    public void addAnimal(Animal a) {
        // Default values for columns that are not applicable
        // If the animal is not a Mammal, Fur will be displayed as "-"
        // If the animal is not a Bird, Wing Span will be displayed as "-"
        String fur = "-";
        String wing = "-";

        // Check if the animal is a Mammal
        // If yes, get the value of the fur property
        if (a instanceof Mammal) {
            fur = String.valueOf(((Mammal) a).hasFur());
        }

        // Check if the animal is a Bird
        // If yes, get the wing span value
        if (a instanceof Bird) {
            wing = String.valueOf(((Bird) a).getWingSpan());
        }

        // Create a new table row containing all animal properties
        Object[] row = new Object[] {
                a.getName(),
                a.getSpecies(),
                a.getEnergy(),
                a.isHungry(),
                a.getClass().getSimpleName(),
                fur,
                wing
        };

        // Add row to table
        addRow(row);
    }
}