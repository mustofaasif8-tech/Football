package Football.Utility;

import Football.Entity.Person;
import Football.Entity.Player;
import java.io.*;

public class FileHandler {
    private static final String FILE_NAME = "player.txt";

    // Write player to file using polymorphism (Person array)
    public static void writeToFile(Person[] persons, int count) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME);
            BufferedWriter bw = new BufferedWriter(fw);

            for (int i = 0; i < count; i++) {
                Player p = (Player) persons[i]; // Downcasting
                bw.write(p.getName() + "," + p.getAge() + "," + p.getId() + "," + p.getPosition());
                bw.newLine();
            }

            bw.close();
            fw.close();
            System.out.println("Saved " + count + " player");

        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    // Read player from file
    public static Object[] readFromFile() {
        Person[] persons = new Person[20];
        int count = 0;

        try {
            FileReader fr = new FileReader(FILE_NAME);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null && count < 20) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String name = parts[0];
                    int age = Integer.parseInt(parts[1]);
                    int id = Integer.parseInt(parts[2]);
                    String position = parts[3];
                    persons[count] = new Player(name, age, id, position); // Polymorphism
                    count++;
                }
            }

            br.close();
            fr.close();
            System.out.println("Loaded " + count + " player");

        } catch (FileNotFoundException e) {
            System.out.println("No existing file found. Starting fresh.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading: " + e.getMessage());
        }

        return new Object[]{persons, count};
    }
}
