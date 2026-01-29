package deeks;

import java.util.TreeMap;
import java.util.Map;

// 1. Patient Class to hold records
class Patient {
    private int id;
    private String name;
    private String disease;

    public Patient(int id, String name, String disease) {
        this.id = id;
        this.name = name;
        this.disease = disease;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Disease: " + disease;
    }
}

// 2. Main System using TreeMap
public class HospitalRecordSystem {
    public static void main(String[] args) {
        // TreeMap sorts by Key (Patient ID)
        TreeMap<Integer, Patient> patientRecords = new TreeMap<>();

        // Add Patients
        patientRecords.put(103, new Patient(103, "Arna", "Flu"));
        patientRecords.put(101, new Patient(101, "Bantu", "Broken Arm"));
        patientRecords.put(102, new Patient(102, "Charlie", "Fever"));

        // Display all records (sorted by ID)
        System.out.println("--- All Patient Records (Sorted) ---");
        for (Map.Entry<Integer, Patient> entry : patientRecords.entrySet()) {
            System.out.println(entry.getValue());
        }

        // Search for a patient
        int searchId = 102;
        System.out.println("\n--- Searching for ID: " + searchId + " ---");
        if (patientRecords.containsKey(searchId)) {
            System.out.println(patientRecords.get(searchId));
        } else {
            System.out.println("Patient not found.");
        }

        // Remove a patient
        patientRecords.remove(101);
        System.out.println("\n--- After Removing ID 101 ---");
        System.out.println(patientRecords);
    }
}