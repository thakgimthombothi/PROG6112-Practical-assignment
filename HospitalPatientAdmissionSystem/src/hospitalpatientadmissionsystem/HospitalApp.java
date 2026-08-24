/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospitalpatientadmissionsystem;

/**
 *
 * @author thakg
 */
 import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class HospitalApp {

    // Patient categories
    enum PatientCategory {
        INPATIENT,
        OUTPATIENT,
        EMERGENCY
    }

    // Patient class
    static class Patient {

        private String patientId;
        private String firstName;
        private String surname;
        private int age;
        private String phoneNumber;
        private PatientCategory category;

        public Patient(String patientId, String firstName, String surname,
                       int age, String phoneNumber, PatientCategory category) {

            this.patientId = patientId;
            this.firstName = firstName;
            this.surname = surname;
            this.age = age;
            this.phoneNumber = phoneNumber;
            this.category = category;
        }

        public String getPatientId() {
            return patientId;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getSurname() {
            return surname;
        }

        public int getAge() {
            return age;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public PatientCategory getCategory() {
            return category;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public void setSurname(String surname) {
            this.surname = surname;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public void setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }

        public void setCategory(PatientCategory category) {
            this.category = category;
        }

        @Override
        public String toString() {

            return "Patient ID: " + patientId
                    + "\nName: " + firstName + " " + surname
                    + "\nAge: " + age
                    + "\nPhone: " + phoneNumber
                    + "\nCategory: " + category;
        }
    }

    // Inpatient inherits from Patient
    static class Inpatient extends Patient {

        private int wardNumber;
        private int bedNumber;

        public Inpatient(String patientId, String firstName, String surname,
                         int age, String phoneNumber,
                         int wardNumber, int bedNumber) {

            super(patientId, firstName, surname, age, phoneNumber,
                    PatientCategory.INPATIENT);

            this.wardNumber = wardNumber;
            this.bedNumber = bedNumber;
        }

        public int getWardNumber() {
            return wardNumber;
        }

        public int getBedNumber() {
            return bedNumber;
        }

        public void setBedNumber(int bedNumber) {
            this.bedNumber = bedNumber;
        }

        @Override
        public String toString() {

            return super.toString()
                    + "\nWard Number: " + wardNumber
                    + "\nBed Number: " + bedNumber;
        }
    }

    // Bed class
    static class Bed {

        private int bedNumber;
        private boolean occupied;
        private String patientId;

        public Bed(int bedNumber) {
            this.bedNumber = bedNumber;
            this.occupied = false;
            this.patientId = "";
        }

        public int getBedNumber() {
            return bedNumber;
        }

        public boolean isOccupied() {
            return occupied;
        }

        public String getPatientId() {
            return patientId;
        }

        public void occupy(String patientId) {
            occupied = true;
            this.patientId = patientId;
        }

        public void release() {
            occupied = false;
            patientId = "";
        }
    }

    // Hospital system
    static class HospitalSystem {

        private ArrayList<Patient> patients;
        private Bed[] beds;

        public HospitalSystem() {

            patients = new ArrayList<>();
            beds = new Bed[20];

            for (int i = 0; i < 20; i++) {
                beds[i] = new Bed(i + 1);
            }
        }

        // Add patient
        public boolean addPatient(Patient patient) {

            if (findPatient(patient.getPatientId()) != null) {
                return false;
            }

            patients.add(patient);
            return true;
        }

        // Find patient
        public Patient findPatient(String patientId) {

            for (Patient patient : patients) {

                if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                    return patient;
                }
            }

            return null;
        }

        // Delete patient
        public boolean deletePatient(String patientId) {

            Patient patient = findPatient(patientId);

            if (patient == null) {
                return false;
            }

            releaseBed(patientId);
            patients.remove(patient);

            return true;
        }

        // Update patient
        public boolean updatePatient(String patientId,
                                     String firstName,
                                     String surname,
                                     int age,
                                     String phoneNumber,
                                     PatientCategory category) {

            Patient patient = findPatient(patientId);

            if (patient == null) {
                return false;
            }

            patient.setFirstName(firstName);
            patient.setSurname(surname);
            patient.setAge(age);
            patient.setPhoneNumber(phoneNumber);
            patient.setCategory(category);

            return true;
        }

        // Allocate bed
        public boolean allocateBed(String patientId, int bedNumber) {

            Patient patient = findPatient(patientId);

            if (patient == null) {
                return false;
            }

            if (bedNumber < 1 || bedNumber > 20) {
                return false;
            }

            // Check if patient already has a bed
            for (Bed bed : beds) {

                if (bed.isOccupied()
                        && bed.getPatientId().equalsIgnoreCase(patientId)) {

                    return false;
                }
            }

            // Check if bed is occupied
            if (beds[bedNumber - 1].isOccupied()) {
                return false;
            }

            beds[bedNumber - 1].occupy(patientId);

            return true;
        }

        // Release bed
        public boolean releaseBed(String patientId) {

            for (Bed bed : beds) {

                if (bed.isOccupied()
                        && bed.getPatientId().equalsIgnoreCase(patientId)) {

                    bed.release();
                    return true;
                }
            }

            return false;
        }

        // Count available beds
        public int getAvailableBeds() {

            int count = 0;

            for (Bed bed : beds) {

                if (!bed.isOccupied()) {
                    count++;
                }
            }

            return count;
        }

        // Count occupied beds
        public int getOccupiedBeds() {
            return 20 - getAvailableBeds();
        }

        // Occupancy percentage
        public double getOccupancyPercentage() {

            return (getOccupiedBeds() / 20.0) * 100;
        }

        // Check if all beds are occupied
        public boolean allBedsOccupied() {
            return getAvailableBeds() == 0;
        }

        // Display patients
        public void displayPatients() {

            if (patients.isEmpty()) {
                System.out.println("\nThere are no patients.");
                return;
            }

            System.out.println("\n========== PATIENTS ==========");

            for (Patient patient : patients) {

                System.out.println("------------------------------");
                System.out.println(patient);
            }
        }

        // Display beds in a 4 x 5 layout
        public void displayBeds() {

            System.out.println("\n========== WARD BEDS ==========");

            for (int i = 0; i < 20; i++) {

                if (beds[i].isOccupied()) {

                    System.out.print("[Bed " + beds[i].getBedNumber()
                            + ": " + beds[i].getPatientId() + "]");

                } else {

                    System.out.print("[Bed "
                            + beds[i].getBedNumber()
                            + ": Available]");
                }

                if ((i + 1) % 5 == 0) {
                    System.out.println();
                } else {
                    System.out.print("   ");
                }
            }
        }

        // Sort patients by surname
        public void sortBySurname() {

            Collections.sort(patients, new Comparator<Patient>() {

                @Override
                public int compare(Patient p1, Patient p2) {

                    return p1.getSurname()
                            .compareToIgnoreCase(p2.getSurname());
                }
            });
        }

        // Sort patients by ID
        public void sortByPatientId() {

            Collections.sort(patients, new Comparator<Patient>() {

                @Override
                public int compare(Patient p1, Patient p2) {

                    return p1.getPatientId()
                            .compareToIgnoreCase(p2.getPatientId());
                }
            });
        }

        // Count category
        public int countCategory(PatientCategory category) {

            int count = 0;

            for (Patient patient : patients) {

                if (patient.getCategory() == category) {
                    count++;
                }
            }

            return count;
        }

        // Display report
        public void displayReport() {

            System.out.println("\n========== HOSPITAL REPORT ==========");

            System.out.println("Total patients: " + patients.size());
            System.out.println("Occupied beds: " + getOccupiedBeds());
            System.out.println("Available beds: " + getAvailableBeds());

            System.out.println("Ward occupancy: "
                    + String.format("%.1f", getOccupancyPercentage())
                    + "%");

            System.out.println("\nPatient Categories:");
            System.out.println("Inpatients: "
                    + countCategory(PatientCategory.INPATIENT));
            System.out.println("Outpatients: "
                    + countCategory(PatientCategory.OUTPATIENT));
            System.out.println("Emergency patients: "
                    + countCategory(PatientCategory.EMERGENCY));
        }
    }

    // Scanner and hospital system
    static Scanner input = new Scanner(System.in);
    static HospitalSystem hospital = new HospitalSystem();

    // Main method
    public static void main(String[] args) {

        int choice = -1;

        System.out.println("======================================");
        System.out.println("   HOSPITAL PATIENT ADMISSION SYSTEM");
        System.out.println("======================================");

        do {

            showMenu();

            try {

                choice = Integer.parseInt(input.nextLine());

                switch (choice) {

                    case 1:
                        registerPatient();
                        break;

                    case 2:
                        searchPatient();
                        break;

                    case 3:
                        updatePatient();
                        break;

                    case 4:
                        deletePatient();
                        break;

                    case 5:
                        hospital.displayPatients();
                        break;

                    case 6:
                        allocateBed();
                        break;

                    case 7:
                        releaseBed();
                        break;

                    case 8:
                        hospital.displayBeds();
                        break;

                    case 9:
                        hospital.displayReport();
                        break;

                    case 10:
                        hospital.sortBySurname();
                        System.out.println("\nPatients sorted by surname.");
                        hospital.displayPatients();
                        break;

                    case 11:
                        hospital.sortByPatientId();
                        System.out.println("\nPatients sorted by Patient ID.");
                        hospital.displayPatients();
                        break;

                    case 0:
                        System.out.println("\nThank you for using the system.");
                        break;

                    default:
                        System.out.println("\nInvalid option. Please try again.");
                }

            } catch (NumberFormatException e) {

                System.out.println("\nPlease enter a number.");
            }

        } while (choice != 0);

        input.close();
    }

    // Menu
    public static void showMenu() {

        System.out.println("\n");
        System.out.println("============== MENU ==============");
        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients");
        System.out.println("6. Allocate Bed");
        System.out.println("7. Release Bed");
        System.out.println("8. Display Ward Beds");
        System.out.println("9. Display Hospital Report");
        System.out.println("10. Sort Patients by Surname");
        System.out.println("11. Sort Patients by Patient ID");
        System.out.println("0. Exit");
        System.out.println("==================================");
        System.out.print("Enter your choice: ");
    }

    // Register patient
    public static void registerPatient() {

        System.out.println("\n========== REGISTER PATIENT ==========");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        if (hospital.findPatient(id) != null) {

            System.out.println("This Patient ID already exists.");
            return;
        }

        System.out.print("Enter first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter surname: ");
        String surname = input.nextLine();

        int age = readInteger("Enter age: ");

        System.out.print("Enter phone number: ");
        String phone = input.nextLine();

        System.out.println("\nChoose patient category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");

        int categoryChoice = readInteger("Enter choice: ");

        PatientCategory category;

        switch (categoryChoice) {

            case 1:
                category = PatientCategory.INPATIENT;
                break;

            case 2:
                category = PatientCategory.OUTPATIENT;
                break;

            case 3:
                category = PatientCategory.EMERGENCY;
                break;

            default:
                System.out.println("Invalid category.");
                return;
        }

        Patient patient;

        // Inpatients can be given a ward and bed later
        if (category == PatientCategory.INPATIENT) {

            patient = new Inpatient(
                    id,
                    firstName,
                    surname,
                    age,
                    phone,
                    1,
                    0
            );

        } else {

            patient = new Patient(
                    id,
                    firstName,
                    surname,
                    age,
                    phone,
                    category
            );
        }

        if (hospital.addPatient(patient)) {

            System.out.println("\nPatient registered successfully.");

        } else {

            System.out.println("\nPatient could not be registered.");
        }
    }

    // Search patient
    public static void searchPatient() {

        System.out.println("\n========== SEARCH PATIENT ==========");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        Patient patient = hospital.findPatient(id);

        if (patient == null) {

            System.out.println("Patient was not found.");

        } else {

            System.out.println("\nPatient found:");
            System.out.println("------------------------------");
            System.out.println(patient);

            // Show bed if patient has one
            for (int i = 0; i < 20; i++) {

                if (hospital.beds[i].isOccupied()
                        && hospital.beds[i].getPatientId()
                        .equalsIgnoreCase(id)) {

                    System.out.println("Bed Number: "
                            + hospital.beds[i].getBedNumber());
                }
            }
        }
    }

    // Update patient
    public static void updatePatient() {

        System.out.println("\n========== UPDATE PATIENT ==========");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        Patient patient = hospital.findPatient(id);

        if (patient == null) {

            System.out.println("Patient was not found.");
            return;
        }

        System.out.print("Enter new first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter new surname: ");
        String surname = input.nextLine();

        int age = readInteger("Enter new age: ");

        System.out.print("Enter new phone number: ");
        String phone = input.nextLine();

        System.out.println("\nChoose new category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");

        int categoryChoice = readInteger("Enter choice: ");

        PatientCategory category;

        if (categoryChoice == 1) {

            category = PatientCategory.INPATIENT;

        } else if (categoryChoice == 2) {

            category = PatientCategory.OUTPATIENT;

        } else if (categoryChoice == 3) {

            category = PatientCategory.EMERGENCY;

        } else {

            System.out.println("Invalid category.");
            return;
        }

        if (hospital.updatePatient(
                id,
                firstName,
                surname,
                age,
                phone,
                category)) {

            System.out.println("\nPatient updated successfully.");

        } else {

            System.out.println("\nPatient could not be updated.");
        }
    }

    // Delete patient
    public static void deletePatient() {

        System.out.println("\n========== DELETE PATIENT ==========");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        Patient patient = hospital.findPatient(id);

        if (patient == null) {

            System.out.println("Patient was not found.");
            return;
        }

        System.out.print("Are you sure you want to delete this patient? (Y/N): ");
        String answer = input.nextLine();

        if (answer.equalsIgnoreCase("Y")) {

            if (hospital.deletePatient(id)) {

                System.out.println("Patient deleted successfully.");

            } else {

                System.out.println("Patient could not be deleted.");
            }

        } else {

            System.out.println("Delete cancelled.");
        }
    }

    // Allocate bed
    public static void allocateBed() {

        System.out.println("\n========== ALLOCATE BED ==========");

        if (hospital.allBedsOccupied()) {

            System.out.println("All 20 beds are occupied.");
            return;
        }

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        Patient patient = hospital.findPatient(id);

        if (patient == null) {

            System.out.println("Patient was not found.");
            return;
        }

        if (patient.getCategory() != PatientCategory.INPATIENT) {

            System.out.println("Only inpatients can be allocated a ward bed.");
            return;
        }

        int bedNumber = readInteger("Enter bed number (1-20): ");

        if (hospital.allocateBed(id, bedNumber)) {

            System.out.println("Bed " + bedNumber
                    + " was allocated successfully.");

        } else {

            System.out.println("Bed could not be allocated.");
            System.out.println("The bed may already be occupied or");
            System.out.println("the patient may already have a bed.");
        }
    }

    // Release bed
    public static void releaseBed() {

        System.out.println("\n========== RELEASE BED ==========");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        if (hospital.releaseBed(id)) {

            System.out.println("Bed released successfully.");

        } else {

            System.out.println("No bed was found for this patient.");
        }
    }

    // Read integer safely
    public static int readInteger(String message) {

        while (true) {

            try {

                System.out.print(message);
                return Integer.parseInt(input.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }
}
