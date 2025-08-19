import java.io.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PetCareScheduler {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, Pet> pets = new HashMap<>();

    public static void main(String[] args) {
        loadData();

        boolean running = true;
        while (running) {
            showMenu();

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    registerPet();
                    break;
                case "2":
                    scheduleAppointment();
                    break;
                case "3":
                    displayData();
                    break;
                case "4":
                    generateReports();
                    break;
                case "5":
                    saveData();
                    running = false;
                    System.out.println("Data saved. Good bye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-6");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== PetCare Scheduler ===");
        System.out.println("1. Register Pet");
        System.out.println("2. Schedule Appointment");
        System.out.println("3. Display Data");
        System.out.println("4. Generate Reports");
        System.out.println("5. Save and Exit");
    }

    private static void registerPet() {
        System.out.print("Enter pet ID: ");
        String id = scanner.nextLine().trim();

        if (pets.containsKey(id)) {
            System.out.println("Error: Pet ID already exists.");
            return;
        }

        System.out.print("Enter pet name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter species/breed: ");
        String species = scanner.nextLine().trim();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter owner name: ");
        String ownerName = scanner.nextLine().trim();

        System.out.print("Enter contact info: ");
        String contactInfo = scanner.nextLine().trim();

        Pet pet = new Pet(id, name, species, age, ownerName, contactInfo);
        pets.put(id, pet);

        System.out.println("Pet registered successfully on " + pet.getRegistrationDate());
    }

    private static void scheduleAppointment() {
        try {
            System.out.print("Enter pet ID: ");
            String id = scanner.nextLine().trim();

            Pet pet = pets.get(id);

            if (pet == null) {
                System.out.println("Error: Pet ID not found.");
                return;
            }

            System.out.print("Enter appointment type (vet, vaccination, grooming): ");
            String type = scanner.nextLine().trim();

            System.out.print("Enter Appointment DateTime (YYYY-MM-DDTHH:MM): ");
            LocalDateTime dateTime = LocalDateTime.parse(scanner.nextLine().trim());

            System.out.print("Enter appointment note (optional): ");
            String note = scanner.nextLine().trim();

            Appointment appointment = new Appointment(type, dateTime, note);
            pet.addAppointment(appointment);

            System.out.println("Appointment scheduled successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    private static void displayData() {
        System.out.println("\n--- Display Options ---");
        System.out.println("1. All Registered Pets");
        System.out.println("2. Appointments for a Pet");
        System.out.println("3. Upcoming Appointments");
        System.out.println("4. Past Appointment History");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                for (Pet pet : pets.values()) {
                    System.out.println(pet);
                }
                break;
            case "2":
                System.out.print("Enter Pet ID: ");
                String id = scanner.nextLine().trim();
                Pet pet = pets.get(id);
                if (pet != null) {
                    for (Appointment a : pet.getAppointments()){
                        System.out.println(a);
                    }
                } else {
                    System.out.println("Pet not found.");
                }
                break;
            case "3":
                LocalDateTime now = LocalDateTime.now();
                for (Pet p : pets.values()) {
                    for (Appointment a : p.getAppointments()) {
                        if (a.getAppointmentDateTime().isAfter(now)) {
                            System.out.println(p.getName() + " -> " + a);
                        }
                    }
                }
                break;
            case "4":
                LocalDateTime current = LocalDateTime.now();
                for (Pet p : pets.values()) {
                    for (Appointment a : p.getAppointments()) {
                        if (a.getAppointmentDateTime().isBefore(current)) {
                            System.out.println(p.getName() + " -> " + a);
                        }
                    }
                }
                break;
            default:
                System.out.println("Invalid choice. Please select 1-4");
        }
    }

    private static void generateReports() {
        if (pets.isEmpty()) {
            System.out.println("No pets registered.");
            return;
        }

        System.out.println("\n--- Reports ---");
        LocalDateTime now = LocalDateTime.now();

        System.out.println("\nPets with upcoming appointments in the next 7 days:");
        LocalDateTime nextWeek = now.plusDays(7);
        for (Pet p : pets.values()) {
            for (Appointment a : p.getAppointments()) {
                if (a.getAppointmentDateTime().isAfter(now) && a.getAppointmentDateTime().isBefore(nextWeek)) {
                    System.out.println(p.getName() + " -> " + a);
                }
            }
        }

        System.out.println("\nPets overdue for a vet visit (last 6 months):");
        LocalDateTime sixMonthsAgo = now.minusMonths(6);

        for (Pet p : pets.values()) {
            boolean hadVetVisit = false;

            for (Appointment a : p.getAppointments()) {
                if (a.getAppointmentType().equalsIgnoreCase("Vet") && a.getAppointmentDateTime().isAfter(sixMonthsAgo)) {
                    hadVetVisit = true;
                    break;
                }
            }

            if (!hadVetVisit) {
                System.out.println(p.getName() + " has no vet visit in last 6 months.");
            }
        }

    }

    private static void loadData() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("pets.ser"))) {
            pets = (Map<String, Pet>) in.readObject();
            System.out.println("Pet data loaded.");
        } catch (FileNotFoundException e) {
            System.out.println("No saved data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage()) ;
        }
    }

    private static void saveData() {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("pets.ser"));
            out.writeObject(pets);
            out.close();

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}
