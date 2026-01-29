package deeks;
import java.util.HashSet;
import java.util.Scanner;

public class Hospital {
    // A set to store unique patient IDs
    private static HashSet<String> patientIds = new HashSet<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Enter patient ID (or type 'exit' to quit):");
            String inputId = scanner.nextLine();

            if (inputId.equalsIgnoreCase("exit")) {
                break;
            }

            if (registerPatient(inputId)) {
                System.out.println("Patient with ID " + inputId + " added to the system.");
            }
        }
        System.out.println("List of unique registered patient IDs: " + patientIds);
        scanner.close();
    }

    /**
     * Attempts to register a new patient ID.
     * @param id The patient ID to register.
     * @return true if the patient was successfully registered, false if the ID already exists.
     */
    public static boolean registerPatient(String id) {
        // HashSet's add method returns false if the element is already present [9].
        if (!patientIds.add(id)) {
            System.out.println("Error: ID " + id + " is already registered.");
            return false;
        }
        return true;
    }
}
