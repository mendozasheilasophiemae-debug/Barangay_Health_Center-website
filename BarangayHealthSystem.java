
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.io.*;
import java.nio.file.*;

public class BarangayHealthSystem extends JFrame {



    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();

    private int patientCounter = 1001;
    private int appointmentCounter = 1;

    private JTextArea outputArea;
    private JButton saveReceiptButton;

    private String lastReceipt = "";

    private final Color DARK_GREEN = new Color(25, 76, 57);
    private final Color GREEN = new Color(39, 115, 79);
    private final Color LIGHT_GREEN = new Color(232, 243, 235);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT_COLOR = new Color(45, 55, 50);

    private String[] doctors = {
        "Dr. Maria Santos",
        "Dr. Juan Reyes",
        "Dr. Ana Cruz"
    };

   
    private String[] availableTimes = {
        "8:00 AM",
        "8:30 AM",
        "9:00 AM",
        "9:30 AM",
        "10:00 AM",
        "10:30 AM",
        "11:00 AM",
        "12:30 PM",
        "1:00 PM",
        "1:30 PM",
        "2:00 PM",
        "2:30 PM",
        "3:00 PM",
        "3:30 PM",
        "4:00 PM"
    };

    private DateTimeFormatter dateFormatter =
        DateTimeFormatter.ofPattern("MMMM dd, yyyy");

    private DateTimeFormatter timeFormatter =
        DateTimeFormatter.ofPattern("hh:mm a");

    

    public BarangayHealthSystem() {

        setTitle("Barangay Health Center Appointment and Medical Record System");

        setSize(1050, 700);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

       
        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(DARK_GREEN);
        header.setBorder(
            new EmptyBorder(18, 25, 18, 25)
        );

        JLabel title = new JLabel(
            "BARANGAY HEALTH CENTER"
        );

        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
            "Appointment and Medical Record Management System"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(new Color(220, 235, 225));

        JPanel headerText = new JPanel(new GridLayout(2, 1));
        headerText.setOpaque(false);

        headerText.add(title);
        headerText.add(subtitle);

        JLabel headerIcon = new JLabel("+");
        headerIcon.setFont(new Font("Arial", Font.BOLD, 30));
        headerIcon.setForeground(WHITE);
        headerIcon.setBorder(
            new EmptyBorder(0, 0, 0, 20)
        );

        header.add(headerIcon, BorderLayout.WEST);
        header.add(headerText, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

       
        JPanel sidebar = new JPanel();

        sidebar.setLayout(new GridLayout(9, 1, 5, 10));
        sidebar.setBackground(LIGHT_GREEN);

        sidebar.setBorder(
            new EmptyBorder(20, 12, 20, 12)
        );

        sidebar.setPreferredSize(new Dimension(220, 0));

        JLabel menuTitle = new JLabel("   MAIN MENU");

        menuTitle.setFont(new Font("Arial", Font.BOLD, 13));
        menuTitle.setForeground(DARK_GREEN);

        sidebar.add(menuTitle);

        addMenuButton(sidebar, "HOME   Dashboard", "dashboard");
        addMenuButton(sidebar, "ADD   Register Patient", "register");
        addMenuButton(sidebar, "BOOK   Book Appointment", "appointment");
        addMenuButton(sidebar, "LIST   View Patients", "patients");
        addMenuButton(sidebar, "RECORDS   View Appointments", "appointments");
        addMenuButton(sidebar, "FIND   Search Patient", "search");

        sidebar.add(new JLabel(" "));

        addMenuButton(sidebar, "EXIT   Exit System", "exit");

        add(sidebar, BorderLayout.WEST);

       
        outputArea = new JTextArea();

        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);

        outputArea.setFont(
            new Font("Monospaced", Font.PLAIN, 14)
        );

        outputArea.setForeground(TEXT_COLOR);
        outputArea.setBackground(WHITE);

        outputArea.setMargin(
            new Insets(20, 20, 20, 20)
        );

        JScrollPane scrollPane = new JScrollPane(outputArea);

        scrollPane.setBorder(
            new EmptyBorder(15, 15, 5, 15)
        );

        
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        bottomPanel.setBackground(WHITE);
        bottomPanel.setBorder(
            new EmptyBorder(5, 15, 15, 20)
        );

        saveReceiptButton = new JButton("[SAVE] Save Receipt");

        saveReceiptButton.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        saveReceiptButton.setForeground(WHITE);
        saveReceiptButton.setBackground(GREEN);
        saveReceiptButton.setFocusPainted(false);
        saveReceiptButton.setEnabled(false);

        saveReceiptButton.setBorder(
            new EmptyBorder(12, 20, 12, 20)
        );

        saveReceiptButton.addActionListener(
            e -> saveReceipt()
        );

        bottomPanel.add(saveReceiptButton);

        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.setBackground(WHITE);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        showDashboard();
    }

   

    private void addMenuButton(
        JPanel sidebar,
        String buttonText,
        String action
    ) {

        JButton button = new JButton(buttonText);

        button.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        button.setForeground(DARK_GREEN);
        button.setBackground(WHITE);

        button.setHorizontalAlignment(
            SwingConstants.LEFT
        );

        button.setFocusPainted(false);

        button.setBorder(
            new EmptyBorder(12, 12, 12, 5)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.addActionListener(e -> {

            switch (action) {

                case "dashboard":
                    showDashboard();
                    break;

                case "register":
                    registerPatient();
                    break;

                case "appointment":
                    bookAppointment();
                    break;

                case "patients":
                    viewPatients();
                    break;

                case "appointments":
                    viewAppointments();
                    break;

                case "search":
                    searchPatient();
                    break;

                case "exit":

                    int choice = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to exit?",
                        "Exit Confirmation",
                        JOptionPane.YES_NO_OPTION
                    );

                    if (choice == JOptionPane.YES_OPTION) {
                        dispose();
                    }

                    break;
            }
        });

        sidebar.add(button);
    }

    

    private void displayOutput(String text) {

        outputArea.setText(text);

      
        saveReceiptButton.setEnabled(false);
    }

    

    private void showDashboard() {

        String result = "";

        result += "====================================================\n";
        result += "                 HEALTH CENTER DASHBOARD\n";
        result += "====================================================\n\n";

        result += "Welcome to Barangay Health Center!\n\n";

        result += "Manage patient information and appointments\n";
        result += "using the menu on the left side.\n\n";

        result += "----------------------------------------------------\n";
        result += "                  SYSTEM OVERVIEW\n";
        result += "----------------------------------------------------\n\n";

        result += "Total Registered Patients: " + patients.size() + "\n\n";
        result += "Total Appointments: " + appointments.size() + "\n\n";

        result += "----------------------------------------------------\n";
        result += "                DOCTOR AVAILABILITY\n";
        result += "----------------------------------------------------\n\n";

        result += "Monday, Wednesday, Friday\n";
        result += "Morning: 8:00 AM - 11:00 AM\n";
        result += "Lunch Break: 11:30 AM - 12:30 PM\n";
        result += "Afternoon: 12:30 PM - 4:00 PM\n\n";

        result += "====================================================\n";

        displayOutput(result);
    }

   

    abstract class User {

        private String name;
        private int age;
        private String address;

        public User(
            String name,
            int age,
            String address
        ) {

            this.name = name;
            this.age = age;
            this.address = address;
        }

        // Encapsulation: Getter methods

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getAddress() {
            return address;
        }


        public abstract String displayInfo();

        public abstract double calculateFee();
    }

   

    class Patient extends User {

        private String patientID;
        private String medicalConcern;

        public Patient(
            String patientID,
            String name,
            int age,
            String address,
            String medicalConcern
        ) {

            super(name, age, address);

            this.patientID = patientID;
            this.medicalConcern = medicalConcern;
        }

        public String getPatientID() {
            return patientID;
        }

        public String getMedicalConcern() {
            return medicalConcern;
        }

       

        @Override
        public String displayInfo() {

            return
                "Patient ID       : " + patientID +
                "\nFull Name        : " + getName() +
                "\nAge              : " + getAge() +
                "\nAddress          : " + getAddress() +
                "\nMedical Concern  : " + medicalConcern +
                "\nPatient Category : " +
                (getAge() >= 60 ? "Senior Citizen" : "Regular Patient") +
                "\nConsultation Fee : P" +
                String.format("%.2f", calculateFee());
        }

        @Override
        public double calculateFee() {

            if (getAge() >= 60) {
                return 0.00;
            }

            return 50.00;
        }
    }

    

    class Appointment {

        private String appointmentID;
        private Patient patient;
        private String doctor;

        private LocalDate appointmentDate;
        private LocalTime appointmentTime;

        private LocalDateTime bookingDate;

        public Appointment(
            String appointmentID,
            Patient patient,
            String doctor,
            LocalDate appointmentDate,
            LocalTime appointmentTime
        ) {

            this.appointmentID = appointmentID;
            this.patient = patient;
            this.doctor = doctor;

            this.appointmentDate = appointmentDate;
            this.appointmentTime = appointmentTime;

            this.bookingDate = LocalDateTime.now();
        }

        public String getAppointmentID() {
            return appointmentID;
        }

        public Patient getPatient() {
            return patient;
        }

        public String getDoctor() {
            return doctor;
        }

        public LocalDate getAppointmentDate() {
            return appointmentDate;
        }

        public LocalTime getAppointmentTime() {
            return appointmentTime;
        }

        public LocalDateTime getBookingDate() {
            return bookingDate;
        }

        public String displayAppointment() {

            return
                "Appointment ID : " + appointmentID +
                "\nPatient ID     : " + patient.getPatientID() +
                "\nPatient Name   : " + patient.getName() +
                "\nDoctor         : " + doctor +
                "\nConsultation Date: " +
                appointmentDate.format(dateFormatter) +
                "\nConsultation Time: " +
                appointmentTime.format(timeFormatter) +
                "\nBooking Date   : " +
                bookingDate.format(
                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
                );
        }
    }

   
    public void addRecord(Patient patient) {
        patients.add(patient);
    }

    public void addRecord(Appointment appointment) {
        appointments.add(appointment);
    }

    
    private void registerPatient() {

        JPanel form = new JPanel(
            new GridLayout(4, 2, 12, 15)
        );

        form.setBorder(
            new EmptyBorder(15, 15, 15, 15)
        );

        JTextField nameField = new JTextField(20);
        JTextField ageField = new JTextField(20);
        JTextField addressField = new JTextField(20);
        JTextField concernField = new JTextField(20);

        form.add(new JLabel("Full Name:"));
        form.add(nameField);

        form.add(new JLabel("Age:"));
        form.add(ageField);

        form.add(new JLabel("Complete Address:"));
        form.add(addressField);

        form.add(new JLabel("Medical Concern:"));
        form.add(concernField);

        int result = JOptionPane.showConfirmDialog(
            this,
            form,
            "PATIENT REGISTRATION",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String address = addressField.getText().trim();
        String concern = concernField.getText().trim();

        if (
            name.isEmpty() ||
            ageText.isEmpty() ||
            address.isEmpty() ||
            concern.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                this,
                "Please complete all patient information.",
                "Incomplete Information",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int age;

        try {

            age = Integer.parseInt(ageText);

            if (age < 0 || age > 120) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter an age between 0 and 120.",
                    "Invalid Age",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid age! Please enter numbers only.",
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String patientID = "PAT-" + patientCounter++;

        Patient patient = new Patient(
            patientID,
            name,
            age,
            address,
            concern
        );

        addRecord(patient);

        String output =
            "====================================================\n" +
            "                 PATIENT REGISTRATION\n" +
            "====================================================\n\n" +
            patient.displayInfo() +
            "\n\n====================================================\n" +
            "Patient successfully registered!\n";

        displayOutput(output);

        JOptionPane.showMessageDialog(
            this,
            "Patient registered successfully!\n\nPatient ID: " + patientID,
            "Registration Successful",
            JOptionPane.INFORMATION_MESSAGE
        );
    }


    private LocalTime convertTime(String time) {

        return LocalTime.parse(
            time,
            DateTimeFormatter.ofPattern("h:mm a")
        );
    }

    private boolean isDoctorAvailable(
        String doctor,
        LocalDate date,
        LocalTime time
    ) {

        for (Appointment appointment : appointments) {

            if (
                appointment.getDoctor().equals(doctor) &&
                appointment.getAppointmentDate().equals(date) &&
                appointment.getAppointmentTime().equals(time)
            ) {

                return false;
            }
        }

        return true;
    }

    private void bookAppointment() {

        if (patients.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please register a patient first.",
                "No Patient Records",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        JPanel form = new JPanel(
            new GridLayout(4, 2, 12, 15)
        );

        form.setBorder(
            new EmptyBorder(15, 15, 15, 15)
        );

        JTextField patientIDField = new JTextField(20);

        JTextField dateField = new JTextField(20);

        dateField.setText(
            LocalDate.now().toString()
        );

        JComboBox<String> doctorBox =
            new JComboBox<>(doctors);

        JComboBox<String> timeBox =
            new JComboBox<>(availableTimes);

        form.add(new JLabel("Patient ID:"));
        form.add(patientIDField);

        form.add(new JLabel("Appointment Date:"));
        form.add(dateField);

        form.add(new JLabel("Select Doctor:"));
        form.add(doctorBox);

        form.add(new JLabel("Available Time:"));
        form.add(timeBox);

        JPanel appointmentPanel = new JPanel(new BorderLayout(5, 10));

        appointmentPanel.add(form, BorderLayout.CENTER);

        JLabel instruction = new JLabel(
            "<html>Date format: YYYY-MM-DD<br>" +
            "Doctor schedule: Monday, Wednesday, Friday<br>" +
            "Lunch break: 11:30 AM - 12:30 PM</html>"
        );

        instruction.setForeground(DARK_GREEN);
        instruction.setBorder(new EmptyBorder(5, 15, 5, 15));

        appointmentPanel.add(instruction, BorderLayout.SOUTH);

        int result = JOptionPane.showConfirmDialog(
            this,
            appointmentPanel,
            "BOOK APPOINTMENT",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String patientID = patientIDField.getText().trim();
        String dateText = dateField.getText().trim();

        if (patientID.isEmpty() || dateText.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please complete all appointment information.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Patient selectedPatient = null;

        for (Patient patient : patients) {

            if (
                patient.getPatientID().equalsIgnoreCase(patientID)
            ) {

                selectedPatient = patient;
                break;
            }
        }

        if (selectedPatient == null) {

            JOptionPane.showMessageDialog(
                this,
                "Patient ID not found!",
                "Patient Not Found",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }


        LocalDate selectedDate;

        try {

            selectedDate = LocalDate.parse(dateText);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid date format!\nUse YYYY-MM-DD.\nExample: 2026-12-14",
                "Invalid Date",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        if (selectedDate.isBefore(LocalDate.now())) {

            JOptionPane.showMessageDialog(
                this,
                "You cannot book an appointment on a past date.",
                "Invalid Date",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        DayOfWeek day = selectedDate.getDayOfWeek();

        if (
            day != DayOfWeek.MONDAY &&
            day != DayOfWeek.WEDNESDAY &&
            day != DayOfWeek.FRIDAY
        ) {

            JOptionPane.showMessageDialog(
                this,
                "Doctors are only available on:\n\n" +
                "MONDAY\nWEDNESDAY\nFRIDAY\n\n" +
                "Please select another date.",
                "Doctor Unavailable",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String doctor = (String) doctorBox.getSelectedItem();
        String selectedTimeText = (String) timeBox.getSelectedItem();

        LocalTime selectedTime = convertTime(selectedTimeText);



        LocalTime lunchStart = LocalTime.of(11, 30);
        LocalTime lunchEnd = LocalTime.of(12, 30);

        if (
            !selectedTime.isBefore(lunchStart) &&
            selectedTime.isBefore(lunchEnd)
        ) {

            JOptionPane.showMessageDialog(
                this,
                "The doctor is on lunch break from 11:30 AM to 12:30 PM.",
                "Lunch Break",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        if (
            selectedDate.equals(LocalDate.now()) &&
            !selectedTime.isAfter(LocalTime.now())
        ) {

            JOptionPane.showMessageDialog(
                this,
                "This appointment time has already passed.\n" +
                "Please choose a later time.",
                "Time Unavailable",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (
            !isDoctorAvailable(
                doctor,
                selectedDate,
                selectedTime
            )
        ) {

            JOptionPane.showMessageDialog(
                this,
                "This doctor already has an appointment at " +
                selectedTimeText + ".\n\n" +
                "Please choose another available time.",
                "Time Slot Unavailable",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        String appointmentID = "APT-" + appointmentCounter++;

        Appointment appointment = new Appointment(
            appointmentID,
            selectedPatient,
            doctor,
            selectedDate,
            selectedTime
        );

        addRecord(appointment);

        DateTimeFormatter bookingFormatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        lastReceipt =
            "====================================================\n" +
            "              BARANGAY HEALTH CENTER\n" +
            "                 APPOINTMENT SLIP\n" +
            "====================================================\n\n" +

            "APPOINTMENT INFORMATION\n" +
            "----------------------------------------------------\n" +
            "Appointment ID   : " + appointmentID + "\n" +
            "Patient ID       : " + selectedPatient.getPatientID() + "\n" +
            "Patient Name     : " + selectedPatient.getName() + "\n" +
            "Age              : " + selectedPatient.getAge() + "\n" +
            "Address          : " + selectedPatient.getAddress() + "\n" +
            "Medical Concern  : " + selectedPatient.getMedicalConcern() + "\n\n" +

            "DOCTOR INFORMATION\n" +
            "----------------------------------------------------\n" +
            "Assigned Doctor  : " + doctor + "\n\n" +

            "SCHEDULE INFORMATION\n" +
            "----------------------------------------------------\n" +
            "Appointment Date : " +
            selectedDate.format(dateFormatter) + "\n" +

            "Appointment Day  : " +
            selectedDate.getDayOfWeek() + "\n" +

            "Appointment Time : " +
            selectedTime.format(timeFormatter) + "\n\n" +

            "PAYMENT INFORMATION\n" +
            "----------------------------------------------------\n" +
            "Patient Category : " +
            (selectedPatient.getAge() >= 60 ?
            "Senior Citizen" : "Regular Patient") + "\n" +

            "Consultation Fee : P" +
            String.format("%.2f", selectedPatient.calculateFee()) +

            "\n\nBOOKING INFORMATION\n" +
            "----------------------------------------------------\n" +
            "Date Booked      : " +
            appointment.getBookingDate().format(bookingFormatter) +

            "\n\n====================================================\n" +
            "IMPORTANT REMINDERS:\n" +
            "1. Please arrive before your appointment time.\n" +
            "2. Bring this appointment slip to the health center.\n" +
            "3. Present this receipt to your assigned doctor.\n" +
            "4. Contact the health center if you need to reschedule.\n" +
            "====================================================\n" +
            "          THANK YOU FOR YOUR COOPERATION!\n" +
            "====================================================";

        outputArea.setText(lastReceipt);

        saveReceiptButton.setEnabled(true);

        JOptionPane.showMessageDialog(
            this,
            "Appointment successfully booked!\n\n" +
            "Appointment ID: " + appointmentID +
            "\nDate: " + selectedDate.format(dateFormatter) +
            "\nTime: " + selectedTime.format(timeFormatter) +
            "\nDoctor: " + doctor +
            "\n\nClick SAVE RECEIPT below the receipt to save your copy.",
            "Booking Successful",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void saveReceipt() {

        if (lastReceipt.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "There is no appointment receipt to save.",
                "No Receipt",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setDialogTitle("Save Appointment Receipt");

        fileChooser.setSelectedFile(
            new File("Appointment_Receipt.txt")
        );

        int choice = fileChooser.showSaveDialog(this);

        if (choice == JFileChooser.APPROVE_OPTION) {

            File selectedFile = fileChooser.getSelectedFile();


            if (!selectedFile.getName().toLowerCase().endsWith(".txt")) {

                selectedFile = new File(
                    selectedFile.getAbsolutePath() + ".txt"
                );
            }


            if (selectedFile.exists()) {

                int overwrite = JOptionPane.showConfirmDialog(
                    this,
                    "This file already exists.\nDo you want to replace it?",
                    "Confirm Overwrite",
                    JOptionPane.YES_NO_OPTION
                );

                if (overwrite != JOptionPane.YES_OPTION) {
                    return;
                }
            }

            try {

                Files.write(
                    selectedFile.toPath(),
                    lastReceipt.getBytes("UTF-8")
                );

                JOptionPane.showMessageDialog(
                    this,
                    "Appointment receipt successfully saved!\n\n" +
                    "File: " + selectedFile.getAbsolutePath() +
                    "\n\nYou can open and print this receipt or show it to the doctor.",
                    "Receipt Saved",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Unable to save receipt.\n" + ex.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void viewPatients() {

        if (patients.isEmpty()) {

            displayOutput(
                "No registered patient records available."
            );

            return;
        }

        StringBuilder result = new StringBuilder();

        result.append(
            "====================================================\n"
        );

        result.append(
            "                  REGISTERED PATIENTS\n"
        );

        result.append(
            "====================================================\n\n"
        );

        for (Patient patient : patients) {

            result.append(patient.displayInfo());

            result.append(
                "\n\n----------------------------------------------------\n\n"
            );
        }

        result.append(
            "Total Patients: " + patients.size()
        );

        displayOutput(result.toString());
    }


    private void viewAppointments() {

        if (appointments.isEmpty()) {

            displayOutput(
                "No appointment records available."
            );

            return;
        }

        StringBuilder result = new StringBuilder();

        result.append(
            "====================================================\n"
        );

        result.append(
            "                  APPOINTMENT RECORDS\n"
        );

        result.append(
            "====================================================\n\n"
        );

        for (Appointment appointment : appointments) {

            result.append(
                appointment.displayAppointment()
            );

            result.append(
                "\n\n----------------------------------------------------\n\n"
            );
        }

        result.append(
            "Total Appointments: " + appointments.size()
        );

        displayOutput(result.toString());
    }


    private void searchPatient() {

        if (patients.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No patient records available."
            );

            return;
        }

        String keyword = JOptionPane.showInputDialog(
            this,
            "Enter Patient ID or Patient Name:",
            "SEARCH PATIENT",
            JOptionPane.QUESTION_MESSAGE
        );

        if (keyword == null || keyword.trim().isEmpty()) {
            return;
        }

        keyword = keyword.trim();

        StringBuilder result = new StringBuilder();

        boolean found = false;

        for (Patient patient : patients) {

            if (
                patient.getPatientID().equalsIgnoreCase(keyword) ||
                patient.getName().toLowerCase().contains(
                    keyword.toLowerCase()
                )
            ) {

                result.append(patient.displayInfo());

                result.append(
                    "\n\n----------------------------------------------------\n\n"
                );

                found = true;
            }
        }

        if (found) {

            displayOutput(
                "================ SEARCH RESULTS ================\n\n" +
                result.toString()
            );

        } else {

            displayOutput(
                "No matching patient found.\n\n" +
                "Search keyword: " + keyword
            );
        }
    }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            BarangayHealthSystem system =
                new BarangayHealthSystem();

            system.setVisible(true);
        });
    }
}
