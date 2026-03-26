import java.util.Scanner;

// Class to represent a Patient
class Patient {  
    private int id; // Patient's unique ID
    private String name; // Patient's name
    private char gender; // Patient's gender (M/F)
    private int age; // Patient's age
    private String contactNumber; // Patient's contact number
    private String medicalHistory; // Patient's medical history

    // Constructor to initialize Patient object
    public Patient(int id, String name, char gender, int age, String contactNumber, String medicalHistory) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.contactNumber = contactNumber;
        this.medicalHistory = medicalHistory;
    }

    // Getters and Setters for the Patient class attributes
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    // Method to display the Patient details in a readable format
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Gender: " + gender + ", Age: " + age +
                ", Contact: " + contactNumber + ", Medical History: " + medicalHistory;
    }
}

// Class to represent a Doctor
class Doctor {  
    private int id; // Doctor's unique ID
    private String name; // Doctor's name
    private String contactNumber; // Doctor's contact number
    private char gender; // Doctor's gender (M/F)
    private String specialty; // Doctor's medical specialty

    // Constructor to initialize Doctor object
    public Doctor(int id, String name, String contactNumber, char gender, String specialty) {
        this.id = id;
        this.name = name;
        this.contactNumber = contactNumber;
        this.gender = gender;
        this.specialty = specialty;
    }

    // Getters and Setters for the Doctor class attributes
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    // Method to display the Doctor details in a readable format
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Gender: " + gender +
                ", Contact: " + contactNumber + ", Specialty: " + specialty;
    }
}

// Class to represent an Appointment
class Appointment {  
    private int appointmentId; // Appointment's unique ID
    private int patientId; // Patient's ID for this appointment
    private int doctorId; // Doctor's ID for this appointment
    private String date; // Appointment date (YYYY-MM-DD)
    private String time; // Appointment time (HH:MM)

    // Constructor to initialize Appointment object
    public Appointment(int appointmentId, int patientId, int doctorId, String date, String time) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
    }

    // Getters and Setters for the Appointment class attributes
    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    // Method to display the Appointment details in a readable format
    @Override
    public String toString() {
        return "Appointment ID: " + appointmentId + ", Patient ID: " + patientId +
                ", Doctor ID: " + doctorId + ", Date: " + date + ", Time: " + time;
    }
}

// Main class for the Hospital Management System
public class SimpleHospitalManagementSystem {  
    static Patient[] patients = new Patient[100];  // Array to hold patients
    static Doctor[] doctors = new Doctor[50];  // Array to hold doctors
    static Appointment[] appointments = new Appointment[200];  // Array to hold appointments
    static int patientCount = 0;  // To keep track of the number of patients
    static int doctorCount = 0;  // To keep track of the number of doctors
    static int appointmentCount = 0;  // To keep track of the number of appointments
    static Scanner scanner = new Scanner(System.in);  // Scanner object for user input

    // Main menu where the user can select different options
    public static void main(String[] args) {
        while (true) {
            System.out.println("\nArbaminch Hospital: Centralized Management for Patients and Doctors");
            System.out.println("1. Manage Patients");
            System.out.println("2. Manage Doctors");
            System.out.println("3. Manage Appointments");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            try {
                int choice = scanner.nextInt();  // Take user's choice
                scanner.nextLine();  // Consume newline character
                switch (choice) {
                    case 1 -> managePatients();  // Go to Patient management
                    case 2 -> manageDoctors();  // Go to Doctor management
                    case 3 -> manageAppointments();  // Go to Appointment management
                    case 4 -> {
                        System.out.println("Exiting system. Goodbye!");  // Exit the program
                        scanner.close();  // Close the scanner
                        return;
                    }
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");  // Catch any invalid inputs
                scanner.nextLine();  // Consume invalid input
            }
        }
    }

    // Method to manage patients
    private static void managePatients() {
        while (true) {
            System.out.println("\nPatient Management:");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Return to Main Menu");
            System.out.print("Choose an option: ");
            try {
                int choice = scanner.nextInt();  // Take user's choice
                scanner.nextLine();  // Consume newline character
                switch (choice) {
                    case 1 -> addPatient();  // Add new patient
                    case 2 -> viewPatients();  // View existing patients
                    case 3 -> searchPatient();  // Search a patient by ID
                    case 4 -> {
                        return;  // Return to main menu
                    }
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");  // Handle invalid input
                scanner.nextLine();  // Consume invalid input
            }
        }
    }

    // Method to add a new patient
    private static void addPatient() {
        try {
            if (patientCount >= patients.length) {
                System.out.println("Patient list is full. Cannot add more patients.");  // Check if array is full
                return;  
            }
            // Collect patient details
            System.out.print("Enter Patient ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();  
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            char gender = ' ';
            boolean validGender = false;
            // Validate gender input (only 'M' or 'F')
            while (!validGender) {
                try {
                    System.out.print("Enter Gender (M/F): ");
                    String genderInput = scanner.nextLine().toUpperCase();
                    if (genderInput.length() == 1 && (genderInput.charAt(0) == 'M' || genderInput.charAt(0) == 'F')) {
                        gender = genderInput.charAt(0);
                        validGender = true;
                    } else {
                        throw new IllegalArgumentException("Invalid gender input. Please enter 'M' or 'F'.");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());  // Print error message for invalid gender input
                }
            }
            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();  
            System.out.print("Enter Contact Number: ");
            String contactNumber = scanner.nextLine();
            System.out.print("Enter Medical History: ");
            String medicalHistory = scanner.nextLine();
            
            // Create a new patient object and add it to the array
            Patient newPatient = new Patient(id, name, gender, age, contactNumber, medicalHistory);
            patients[patientCount] = newPatient;
            patientCount++;  
            System.out.println("Patient added successfully.");
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter valid details.");  // Handle invalid inputs
            scanner.nextLine();  
        }
    }

    // Method to view all patients
    private static void viewPatients() {
        if (patientCount == 0) {
            System.out.println("No patients to display.");  // If no patients exist
        } else {
            for (int i = 0; i < patientCount; i++) {
                System.out.println(patients[i]);  // Display each patient details
            }
        }
    }

    // Method to search a patient by ID
    private static void searchPatient() {
        try {
            System.out.print("Enter Patient ID to search: ");
            int id = scanner.nextInt();
            scanner.nextLine();  
            // Search through the patients array for the given ID
            for (int i = 0; i < patientCount; i++) {
                if (patients[i].getId() == id) {
                    System.out.println(patients[i]);  // Print patient details if found
                    return;
                }
            }
            System.out.println("Patient not found.");  // If patient ID doesn't exist
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid ID.");  // Handle invalid input
            scanner.nextLine();  
        }
    }

    // Method to manage doctors
    private static void manageDoctors() {
        while (true) {
            System.out.println("\nDoctor Management:");
            System.out.println("1. Add Doctor");
            System.out.println("2. View Doctors");
            System.out.println("3. Search Doctor");
            System.out.println("4. Return to Main Menu");
            System.out.print("Choose an option: ");
            try {
                int choice = scanner.nextInt();  // Take user's choice
                scanner.nextLine();  
                switch (choice) {
                    case 1 -> addDoctor();  // Add new doctor
                    case 2 -> viewDoctors();  // View existing doctors
                    case 3 -> searchDoctor();  // Search doctor by ID
                    case 4 -> {
                        return;  // Return to main menu
                    }
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");  // Handle invalid input
                scanner.nextLine();  
            }
        }
    }

    // Method to add a new doctor
    private static void addDoctor() {
        try {
            if (doctorCount >= doctors.length) {
                System.out.println("Doctor list is full. Cannot add more doctors.");  // Check if array is full
                return;  
            }
            // Collect doctor details
            System.out.print("Enter Doctor ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();  
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Contact Number: ");
            String contactNumber = scanner.nextLine();
            char gender = ' ';
            boolean validGender = false;
            // Validate gender input (only 'M' or 'F')
            while (!validGender) {
                try {
                    System.out.print("Enter Gender (M/F): ");
                    String genderInput = scanner.nextLine().toUpperCase();
                    if (genderInput.length() == 1 && (genderInput.charAt(0) == 'M' || genderInput.charAt(0) == 'F')) {
                        gender = genderInput.charAt(0);
                        validGender = true;
                    } else {
                        throw new IllegalArgumentException("Invalid gender input. Please enter 'M' or 'F'.");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());  // Print error message for invalid gender input
                }
            }
            System.out.print("Enter Specialty: ");
            String specialty = scanner.nextLine();
            
            // Create a new doctor object and add it to the array
            Doctor newDoctor = new Doctor(id, name, contactNumber, gender, specialty);
            doctors[doctorCount] = newDoctor;
            doctorCount++;  
            System.out.println("Doctor added successfully.");
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter valid details.");  // Handle invalid inputs
            scanner.nextLine();  
        }
    }

    // Method to view all doctors
    private static void viewDoctors() {
        if (doctorCount == 0) {
            System.out.println("No doctors to display.");  // If no doctors exist
        } else {
            for (int i = 0; i < doctorCount; i++) {
                System.out.println(doctors[i]);  // Display each doctor details
            }
        }
    }

    // Method to search a doctor by ID
    private static void searchDoctor() {
        try {
            System.out.print("Enter Doctor ID to search: ");
            int id = scanner.nextInt();
            scanner.nextLine();  
            // Search through the doctors array for the given ID
            for (int i = 0; i < doctorCount; i++) {
                if (doctors[i].getId() == id) {
                    System.out.println(doctors[i]);  // Print doctor details if found
                    return;
                }
            }
            System.out.println("Doctor not found.");  // If doctor ID doesn't exist
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid ID.");  // Handle invalid input
            scanner.nextLine();  
        }
    }

    // Method to manage appointments
    private static void manageAppointments() {
        while (true) {
            System.out.println("\nAppointment Management:");
            System.out.println("1. Add Appointment");
            System.out.println("2. View Appointments");
            System.out.println("3. Search Appointment");
            System.out.println("4. Return to Main Menu");
            System.out.print("Choose an option: ");
            try {
                int choice = scanner.nextInt();  // Take user's choice
                scanner.nextLine();  
                switch (choice) {
                    case 1 -> addAppointment();  // Add new appointment
                    case 2 -> viewAppointments();  // View existing appointments
                    case 3 -> searchAppointment();  // Search appointment by ID
                    case 4 -> {
                        return;  // Return to main menu
                    }
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");  // Handle invalid input
                scanner.nextLine();  
            }
        }
    }

    // Method to add a new appointment
    private static void addAppointment() {
        try {
            if (appointmentCount >= appointments.length) {
                System.out.println("Appointment list is full. Cannot add more appointments.");  // Check if array is full
                return;  
            }
            // Collect appointment details
            System.out.print("Enter Appointment ID: ");
            int appointmentId = scanner.nextInt();
            System.out.print("Enter Patient ID: ");
            int patientId = scanner.nextInt();
            System.out.print("Enter Doctor ID: ");
            int doctorId = scanner.nextInt();
            scanner.nextLine();  
            System.out.print("Enter Date (YYYY-MM-DD): ");
            String date = scanner.nextLine();
            System.out.print("Enter Time (HH:MM): ");
            String time = scanner.nextLine();
            
            // Create a new appointment object and add it to the array
            Appointment newAppointment = new Appointment(appointmentId, patientId, doctorId, date, time);
            appointments[appointmentCount] = newAppointment;
            appointmentCount++;  
            System.out.println("Appointment added successfully.");
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter valid details.");  // Handle invalid inputs
            scanner.nextLine();  
        }
    }

    // Method to view all appointments
    private static void viewAppointments() {
        if (appointmentCount == 0) {
            System.out.println("No appointments to display.");  // If no appointments exist
        } else {
            for (int i = 0; i < appointmentCount; i++) {
                System.out.println(appointments[i]);  // Display each appointment details
            }
        }
    }

    // Method to search an appointment by ID
    private static void searchAppointment() {
        try {
            System.out.print("Enter Appointment ID to search: ");
            int appointmentId = scanner.nextInt();
            scanner.nextLine();  
            // Search through the appointments array for the given ID
            for (int i = 0; i < appointmentCount; i++) {
                if (appointments[i].getAppointmentId() == appointmentId) {
                    System.out.println(appointments[i]);  // Print appointment details if found
                    return;
                }
            }
            System.out.println("Appointment not found.");  // If appointment ID doesn't exist
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid Appointment ID.");  // Handle invalid input
            scanner.nextLine();  
        }
    }
}  
