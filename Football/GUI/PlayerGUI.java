package Football.GUI;

import Football.Entity.Person;
import Football.Entity.Player;
import Football.Utility.FileHandler;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PlayerGUI extends JFrame implements ActionListener {

    JTextField nameField, ageField, idField, positionField;
    JTextArea outputArea;
    JLabel nameLabel, ageLabel, idLabel, positionLabel;

    Font largeFont = new Font("SansSerif", Font.BOLD, 25);
    Font smallFont = new Font("SansSerif", Font.BOLD, 20);

    Person[] list = new Person[20]; 
    int count = 0;

    public PlayerGUI() {

        super(" AIUB Football Club Management System");

        // Load existing data with Null Check
        Object[] loadedData = FileHandler.readFromFile();
        if (loadedData != null && loadedData.length >= 2) {
            list = (Person[]) loadedData[0];
            count = (int) loadedData[1];
        }

        this.setSize(1260, 750);
        this.setLayout(null);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.getContentPane().setBackground(new Color(135, 206, 235));
        this.setLayout(null);

        JLabel title = new JLabel("AIUB Football Club");
        title.setFont(new Font("SansSerif", Font.BOLD, 30));
        title.setBounds(130, 35, 500, 50);
        add(title);

        ImageIcon logoIcon = new ImageIcon("Logo/logo.png"); // লোগোর নাম সঠিক দিবেন
        Image img = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(img));
        logoLabel.setBounds(25, 15, 100, 100);
        add(logoLabel);


        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                FileHandler.writeToFile(list, count);
                System.exit(0);
            }
        });

        // UI Components
        setupLabelsAndFields();
        setupButtons();

        // Output area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 20));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBounds(55, 140, 780, 510);
        add(scrollPane);

        setVisible(true);
    }

    private void setupLabelsAndFields() {
        // Name
        nameLabel = new JLabel("Player Name : ");
        nameLabel.setBounds(900, 50, 300, 40);
        nameLabel.setFont(largeFont);
        nameLabel.setForeground(new Color(50, 60, 65));
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(900, 90, 300, 40);
        add(nameField);

        // Age
        ageLabel = new JLabel("Age : ");
        ageLabel.setBounds(900, 130, 300, 40);
        ageLabel.setFont(largeFont);
        ageLabel.setForeground(new Color(50, 60, 65));
        add(ageLabel);

        ageField = new JTextField();
        ageField.setBounds(900, 170, 300, 40);
        add(ageField);

        // ID
        idLabel = new JLabel("ID : ");
        idLabel.setBounds(900, 210, 300, 40);
        idLabel.setFont(largeFont);
        idLabel.setForeground(new Color(50, 60, 65));
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(900, 250, 300, 40);
        add(idField);

        // position
        positionLabel = new JLabel("Player Position : ");
        positionLabel.setBounds(900, 290, 300, 40);
        positionLabel.setFont(largeFont);
        positionLabel.setForeground(new Color(50, 60, 65));
        add(positionLabel);

        positionField = new JTextField();
        positionField.setBounds(900, 330, 300, 40);
        add(positionField);
    }

    private void setupButtons() {
        String[] btnNames = {"Search", "Display", "Add", "Update", "Delete", };
        int[] btnY = {390, 445, 500, 555, 610, 665};
        Color blue = new Color(26, 95, 168);

        for (int i = 0; i < btnNames.length; i++) {
            JButton btn = new JButton(btnNames[i]);
            btn.setBounds(900, btnY[i], 300, 40);
            btn.setForeground(Color.WHITE);
            btn.setFocusable(false);
            btn.setFont(smallFont);
            
            // Color logic
            if (btnNames[i].equals("Delete")) btn.setBackground(new Color(204, 34, 34));
            else if (btnNames[i].equals("Update")) btn.setBackground(new Color(36, 140, 32));
            else if (btnNames[i].equals("Save to File")) btn.setBackground(Color.GRAY);
            else btn.setBackground(blue);

            btn.addActionListener(this);
            add(btn);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        String name = nameField.getText();
        String position = positionField.getText();
        int id = 0, age = 0;

        try {
            if (!idField.getText().isEmpty()) id = Integer.parseInt(idField.getText());
            if (!ageField.getText().isEmpty()) age = Integer.parseInt(ageField.getText());
        } catch (NumberFormatException ex) {
            outputArea.setText("Error: ID and Age must be numbers!");
            return;
        }

        if (command.equals("Add")) {
            if (count < list.length) {
                list[count] = new Player(name, age, id, position);
                outputArea.setText("Added Successfully:\n" + list[count].getInfo());
                count++;
                FileHandler.writeToFile(list, count);
            } else {
                outputArea.setText("System Full!");
            }
        } 
        
        else if (command.equals("Search")) {
            boolean found = false;
            for (int i = 0; i < count; i++) {
                if (list[i].getId() == id) {
                    outputArea.setText("Search Result:\n" + list[i].getInfo());
                    found = true;
                    break;
                }
            }
            if (!found) outputArea.setText("ID " + id + " not found.");
        } 
        
        else if (command.equals("Update")) {
            boolean found = false;
            for (int i = 0; i < count; i++) {
                if (list[i].getId() == id) {
                    list[i].setName(name);
                    list[i].setAge(age);
                    if (list[i] instanceof Player) {
                        ((Player) list[i]).setPosition(position); // Safe casting
                    }
                    outputArea.setText("Updated Successfully:\n" + list[i].getInfo());
                    found = true;
                    FileHandler.writeToFile(list, count);
                    break;
                }
            }
            if (!found) outputArea.setText("ID " + id + " not found.");
        } 
        
        else if (command.equals("Delete")) {
            boolean found = false;
            for (int i = 0; i < count; i++) {
                if (list[i].getId() == id) {
                    for (int j = i; j < count - 1; j++) {
                        list[j] = list[j + 1];
                    }
                    list[count - 1] = null; // Clear last element
                    count--;
                    outputArea.setText("Player ID " + id + " deleted.");
                    found = true;
                    FileHandler.writeToFile(list, count);
                    break;
                }
            }
            if (!found) outputArea.setText("ID " + id + " not found.");
        } 
        
        else if (command.equals("Display")) {
            if (count == 0) {
                outputArea.setText("No records found.");
            } else {
                StringBuilder sb = new StringBuilder("--- Current Player ---\n");
                for (int i = 0; i < count; i++) {
                    sb.append(list[i].getInfo()).append("\n");
                }
                outputArea.setText(sb.toString());
            }
        } 
        
        else if (command.equals("Save to File")) {
            FileHandler.writeToFile(list, count);
            outputArea.setText("Data saved to file.");
        }
    }

    public static void main(String[] args) {
        new PlayerGUI();
    }
}