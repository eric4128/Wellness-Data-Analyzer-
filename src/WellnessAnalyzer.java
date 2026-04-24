import java.io.FileNotFoundException;
import java.util.*;

public class WellnessAnalyzer {
    public static void main(String[] args) throws FileNotFoundException {

        ArrayList<Person> people = new ArrayList<>();
        //TODO - fill in the following, to read data from a file, use the data to construct
        // specific Person objects (Student, Teacher, and Staff), and store in a List of Person (polymorphism)
        Scanner file = new Scanner(new java.io.File("data.csv"));  //construct Scanner object using appropriate filename (such as wellness_data.csv)
        file.nextLine(); // skip header line.

        while (file.hasNextLine()) { //add appropriate while condition here.
            String line = file.nextLine();
            String[] parts = line.split(",");

            String role = parts[0];
            String name = parts[1];
            int steps = Integer.parseInt(parts[2]);
            double sleep = Double.parseDouble(parts[3]);
            double water = Double.parseDouble(parts[4]);
            if (role.equalsIgnoreCase("student")) {
                people.add(new Student(name, steps, sleep, water));
            } else if (role.equalsIgnoreCase("teacher")) {
                people.add(new Teacher(name, steps, sleep, water));
            } else if (role.equalsIgnoreCase("staff")) {
                people.add(new Staff(name, steps, sleep, water));
            }

        }
        double totalSleep = 0;
        int totalSteps = 0;

        for (Person p : people) {
            totalSleep += p.getSleep();
            totalSteps += p.getSteps();
        }

        double avgSleep = totalSleep / people.size();
        // TODO:
        // - compute statistics
        // - print results
        System.out.println("--- Wellness Report ---");
        System.out.println("Total People: " + people.size());
        System.out.println("Average Sleep: " + avgSleep);

        for (Person p : people) {
            System.out.println(p.toString());
        }


    }
}