// Import classes for GUI and events
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * Class demonstrating graphical user interface
 * for managing Animal objects and executing their business logic.
 *
 * @author Mariia Chesnova
 * @version V-36
 *
 */
public class AnimalDemo extends JFrame implements ActionListener {

    // Declare GUI components
    // Main container panel
    private JPanel panel;

    // Input fields
    private JTextField nameTextField;
    private JTextField speciesTextField;
    private JTextField energyTextField;
    private JComboBox<String> typeComboBox;

    // Checkbox for mammal fur property
    private JCheckBox furCheckBox;
    private JCheckBox canFlyCheckBox;
    private JTextField wingSpanField;

    // Buttons
    private JButton addButton;
    private JButton moveButton;
    private JButton feedButton;
    private JButton flyButton;
    private JButton updateButton;

    // Table and model
    private JTable table;
    private AnimalTableModel tableModel;

    // List storing real Animal objects
    private List<Animal> animals;

    /**
     * Main method of the program.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {

        System.out.println("Starting Animal GUI...");

        // Create GUI object
        new AnimalDemo();
    }

    /**
     * Constructor that sets up the window.
     */
    public AnimalDemo() {

        // Call parent constructor
        super("Animal Management System");

        // Close application when clicking [X]
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Set window size
        setSize(1000, 600);

        // Initialize list of animals
        animals = new ArrayList<>();

        /***** Initialize GUI elements *****/

        // Main panel with BorderLayout
        panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Top panel for title and instructions
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        // Title label
        JLabel titleLabel = new JLabel("Animal Management System");
        topPanel.add(titleLabel);

        // Instruction label
        JLabel instructionLabel = new JLabel(
                "<html>"
                        + "1. Enter data and add animal to table.<br>"
                        + "2. Select a row and use Move/Feed/Fly.<br>"
                        + "3. To update: edit fields and press 'Update Animal'."
                        + "</html>"
        );
        topPanel.add(instructionLabel);

        // Form panel for inputs
        JPanel formPanel = new JPanel();

        // Name input
        formPanel.add(new JLabel("Name: "));
        nameTextField = new JTextField(10);
        formPanel.add(nameTextField);

        // Species input
        formPanel.add(new JLabel("Species: "));
        speciesTextField = new JTextField(10);
        formPanel.add(speciesTextField);

        // Energy input
        formPanel.add(new JLabel("Energy: "));
        energyTextField = new JTextField(5);
        formPanel.add(energyTextField);

        // Animal type selection
        formPanel.add(new JLabel("Type: "));
        typeComboBox = new JComboBox<>(new String[]{"Mammal", "Bird"});
        formPanel.add(typeComboBox);

        // Fur checkbox
        furCheckBox = new JCheckBox("Has Fur");
        formPanel.add(furCheckBox);

        // Can fly checkbox
        canFlyCheckBox = new JCheckBox("Can Fly");
        formPanel.add(canFlyCheckBox);

        // Wing span field
        formPanel.add(new JLabel("Wing Span: "));
        wingSpanField = new JTextField(5);
        formPanel.add(wingSpanField);

        // Initial state (Mammal selected by default)
        canFlyCheckBox.setEnabled(false);
        wingSpanField.setEnabled(false);

        // Type selection logic
        typeComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String type = (String) typeComboBox.getSelectedItem();

                if (type.equals("Mammal")) {

                    furCheckBox.setEnabled(true);
                    canFlyCheckBox.setEnabled(false);
                    wingSpanField.setEnabled(false);

                } else {

                    furCheckBox.setEnabled(false);
                    canFlyCheckBox.setEnabled(true);
                    wingSpanField.setEnabled(true);
                }
            }
        });

        // Add animal button
        addButton = new JButton("Add Animal");
        addButton.addActionListener(this);
        formPanel.add(addButton);

        // Action panel
        JPanel actionPanel = new JPanel();

        // Button for move action
        moveButton = new JButton("Move");
        moveButton.addActionListener(this);
        actionPanel.add(moveButton);

        // Button for feed action
        feedButton = new JButton("Feed");
        feedButton.addActionListener(this);
        actionPanel.add(feedButton);

        // Button for fly action (Bird only)
        flyButton = new JButton("Fly");
        flyButton.addActionListener(this);
        actionPanel.add(flyButton);

        // Button for updating selected animal
        updateButton = new JButton("Update Animal");
        updateButton.addActionListener(this);
        actionPanel.add(updateButton);

        // Combine topPanel + formPanel + actionPanel
        JPanel upperPanel = new JPanel();
        upperPanel.setLayout(new BoxLayout(upperPanel, BoxLayout.Y_AXIS));
        upperPanel.add(topPanel);
        upperPanel.add(formPanel);
        upperPanel.add(actionPanel);

        panel.add(upperPanel, BorderLayout.NORTH);

        // Table model and table
        tableModel = new AnimalTableModel();
        table = new JTable(tableModel);

        // Wrap table in scroll pane
        JScrollPane scrollPane = new JScrollPane(table);

        // Add table to bottom of window
        panel.add(scrollPane, BorderLayout.CENTER);

        // Add panel to window
        add(panel);

        // Show window
        setVisible(true);
    }

    /**
     * Method called when button is pressed.
     *
     * @param e Action event
     */
    public void actionPerformed(ActionEvent e) {

        System.out.println("Button was pressed...");

        // Handle Add Animal button
        if (e.getSource() == addButton) {

            try {

                // Read values from input fields
                String name = nameTextField.getText();
                String species = speciesTextField.getText();
                int energy = Integer.parseInt(energyTextField.getText());

                // Get selected animal type
                String type = (String) typeComboBox.getSelectedItem();

                Animal newAnimal;

                // Create object depending on selected type
                if (type.equals("Mammal")) {

                    // Create Mammal object
                    boolean hasFur = furCheckBox.isSelected();
                    newAnimal = new Mammal(name, species, energy, hasFur);

                } else {

                    // Create Bird object
                    double wingSpan = Double.parseDouble(wingSpanField.getText());
                    boolean canFly = canFlyCheckBox.isSelected();

                    newAnimal = new Bird(name, species, energy, wingSpan, canFly);
                }

                // Add object to internal list
                animals.add(newAnimal);

                // Add object to table
                tableModel.addAnimal(newAnimal);

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Energy and Wing Span must be numbers.");
            }
        }

        /**
         * Update functionality:
         *
         * Allows modifying properties of an already created Animal object.
         * User must:
         * 1. Select a row in the table
         * 2. Change values in the input fields
         * 3. Press "Update Animal"
         *
         * The object is updated through setter methods,
         * and the table row is refreshed to reflect changes.
         */

        // Handle Update button
        if (e.getSource() == updateButton) {

            int selectedRow = table.getSelectedRow();

            if (!isRowSelected(selectedRow)) return;

            try {

                Animal selectedAnimal = animals.get(selectedRow);

                // Update common properties
                selectedAnimal.setName(nameTextField.getText());
                selectedAnimal.setSpecies(speciesTextField.getText());
                selectedAnimal.setEnergy(Integer.parseInt(energyTextField.getText()));

                // Update specific properties
                if (selectedAnimal instanceof Mammal) {

                    ((Mammal) selectedAnimal)
                            .setHasFur(furCheckBox.isSelected());

                } else if (selectedAnimal instanceof Bird) {

                    ((Bird) selectedAnimal)
                            .setWingSpan(Double.parseDouble(wingSpanField.getText()));

                    ((Bird) selectedAnimal)
                            .setCanFly(canFlyCheckBox.isSelected());
                }

                // Refresh table row
                updateRow(selectedRow);

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Energy and Wing Span must be numbers.");
            }
        }

        // Get selected row
        int selectedRow = table.getSelectedRow();

        // Handle Move button
        if (e.getSource() == moveButton && selectedRow >= 0) {

            if (!isRowSelected(selectedRow)) return;

            Animal selectedAnimal = animals.get(selectedRow);

            try {
                System.out.println("Energy before move: " + selectedAnimal.getEnergy());
                selectedAnimal.move();
                System.out.println("Energy after move: " + selectedAnimal.getEnergy());
            } catch (AnimalExceptions.NoEnergyException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }

            updateRow(selectedRow);
        }

        // Handle Feed button
        if (e.getSource() == feedButton && selectedRow >= 0) {

            if (!isRowSelected(selectedRow)) return;

            Animal selectedAnimal = animals.get(selectedRow);

            try {
                selectedAnimal.feed();
            } catch (AnimalExceptions.NotHungryException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }

            updateRow(selectedRow);
        }

        // Handle Fly button (only for Bird)
        if (e.getSource() == flyButton && selectedRow >= 0) {

            if (!isRowSelected(selectedRow)) return;

            Animal selectedAnimal = animals.get(selectedRow);

            if (selectedAnimal instanceof Bird) {

                Bird bird = (Bird) selectedAnimal;

                try {
                    bird.fly();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }

                updateRow(selectedRow);
            }
        }
    }

    /**
     * Updates selected row in the table after state change.
     *
     * @param row Selected row index
     */
    private void updateRow(int row) {

        Animal animal = animals.get(row);

        tableModel.setValueAt(animal.getName(), row, 0);
        tableModel.setValueAt(animal.getSpecies(), row, 1);
        tableModel.setValueAt(animal.getEnergy(), row, 2);
        tableModel.setValueAt(animal.isHungry(), row, 3);
        tableModel.setValueAt(animal.getClass().getSimpleName(), row, 4);
    }

    private boolean isRowSelected(int row) {
        if (row < 0) {
            JOptionPane.showMessageDialog(this,
                    "Please select an animal from the table first.");
            return false;
        }
        return true;
    }
}