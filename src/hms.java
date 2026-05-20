import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;

// ABSTRACT CLASS
abstract class people {

    String id;
    String name;
    int age;

    people(String id, String name, int age) {

        this.id = id;
        this.name = name;
        this.age = age;
    }

    abstract void display();
}

        // PATIENT CLASS
        class patient extends people {

            String disease;

            patient(String id,
                    String name,
                    int age,
                    String disease) {

                super(id, name, age);

                this.disease = disease;
            }

            @Override
            void display() {

                System.out.println("Patient ID: " + id);
                System.out.println("Patient Name: " + name);
                System.out.println("Patient Age: " + age);
                System.out.println("Patient Disease: " + disease);
            }
        }

        // DOCTOR CLASS
        class doctor extends people {

            String specialization;

            doctor(String id,
                   String name,
                   int age,
                   String specialization) {

                super(id, name, age);

                this.specialization = specialization;
            }

            @Override
            void display() {

                System.out.println("Doctor ID: " + id);
                System.out.println("Doctor Name: " + name);
                System.out.println("Doctor Age: " + age);
                System.out.println("Specialization: " + specialization);
            }
        }

        // APPOINTMENT CLASS
        class appointments {

            patient p;
            doctor d;
            String date;

            appointments(patient p,
                         doctor d,
                         String date) {

                this.p = p;
                this.d = d;
                this.date = date;
            }

            void displayAppointment() {

                System.out.println(
                        p.name +
                                " with Dr. " +
                                d.name +
                                " on " +
                                date);
            }
        }

        // HOSPITAL CLASS
        class Hospital {

            ArrayList<patient> patients =
                    new ArrayList<>();

            ArrayList<doctor> doctors =
                    new ArrayList<>();

            ArrayList<appointments> appointments =
                    new ArrayList<>();

            // ADD PATIENT
            void addPatient(patient p) {

                patients.add(p);

                System.out.println(
                        "Patient Added Successfully");
            }

            // ADD DOCTOR
            void addDoctor(doctor d) {

                doctors.add(d);

                System.out.println(
                        "Doctor Added Successfully");
            }

            // MAKE APPOINTMENT
            void makeAppointment(patient p,
                                 doctor d,
                                 String date) {

                appointments a =
                        new appointments(p, d, date);

                appointments.add(a);

                System.out.println(
                        "Appointment Booked");
            }
        }

        // MAIN GUI CLASS
        public class hms extends Application {

            Hospital h = new Hospital();

            TextArea output = new TextArea();

            @Override
            public void start(Stage stage) {

                // ================= TITLE =================

                Label title =
                        new Label(
                                "Hospital Management System");

                title.setStyle(
                        "-fx-font-size: 24px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-text-fill: white;");

                // ================= PATIENT SECTION =================

                Label patientLabel =
                        new Label("Add Patient");

                patientLabel.setStyle(
                        "-fx-font-size:18px;" +
                                "-fx-font-weight:bold;" +
                                "-fx-text-fill:white;");

                TextField pId = new TextField();
                pId.setPromptText("Patient ID");

                TextField pName = new TextField();
                pName.setPromptText("Patient Name");

                TextField pAge = new TextField();
                pAge.setPromptText("Patient Age");

                TextField pDisease = new TextField();
                pDisease.setPromptText("Disease");

                Button addPatientBtn =
                        new Button("Add Patient");

                addPatientBtn.setStyle(
                        "-fx-background-color:#4CAF50;" +
                                "-fx-text-fill:white;" +
                                "-fx-font-weight:bold;");

                // ================= DOCTOR SECTION =================

                Label doctorLabel =
                        new Label("Add Doctor");

                doctorLabel.setStyle(
                        "-fx-font-size:18px;" +
                                "-fx-font-weight:bold;" +
                                "-fx-text-fill:white;");

                TextField dId = new TextField();
                dId.setPromptText("Doctor ID");

                TextField dName = new TextField();
                dName.setPromptText("Doctor Name");

                TextField dAge = new TextField();
                dAge.setPromptText("Doctor Age");

                TextField dSpec = new TextField();
                dSpec.setPromptText("Specialization");

                Button addDoctorBtn =
                        new Button("Add Doctor");

                addDoctorBtn.setStyle(
                        "-fx-background-color:#2196F3;" +
                                "-fx-text-fill:white;" +
                                "-fx-font-weight:bold;");

                // ================= APPOINTMENT SECTION =================

                Label appointmentLabel =
                        new Label("Book Appointment");

                appointmentLabel.setStyle(
                        "-fx-font-size:18px;" +
                                "-fx-font-weight:bold;" +
                                "-fx-text-fill:white;");

                TextField patientIndex = new TextField();
                patientIndex.setPromptText("Patient Index (0,1,2)");

                TextField doctorIndex = new TextField();
                doctorIndex.setPromptText("Doctor Index (0,1,2)");

                TextField appointmentDate = new TextField();
                appointmentDate.setPromptText("Appointment Date");

                Button appointmentBtn =
                        new Button("Book Appointment");

                appointmentBtn.setStyle(
                        "-fx-background-color:#FF9800;" +
                                "-fx-text-fill:white;" +
                                "-fx-font-weight:bold;");

                // ================= SHOW BUTTONS =================

                Button showPatientsBtn =
                        new Button("Show Patients");

                Button showDoctorsBtn =
                        new Button("Show Doctors");

                Button showAppointmentsBtn =
                        new Button("Show Appointments");

                showPatientsBtn.setStyle(
                        "-fx-background-color:#673AB7;" +
                                "-fx-text-fill:white;");

                showDoctorsBtn.setStyle(
                        "-fx-background-color:#009688;" +
                                "-fx-text-fill:white;");

                showAppointmentsBtn.setStyle(
                        "-fx-background-color:#E91E63;" +
                                "-fx-text-fill:white;");

                // ================= OUTPUT AREA =================

                output.setPrefHeight(250);

                output.setStyle(
                        "-fx-font-size:14px;" +
                                "-fx-control-inner-background:#f4f4f4;");

                // ================= BUTTON ACTIONS =================

                addPatientBtn.setOnAction(e -> {

                    patient p =
                            new patient(
                                    pId.getText(),
                                    pName.getText(),
                                    Integer.parseInt(
                                            pAge.getText()),
                                    pDisease.getText());

                    h.addPatient(p);

                    output.appendText(
                            "Patient Added: " +
                                    p.name + "\n");

                    pId.clear();
                    pName.clear();
                    pAge.clear();
                    pDisease.clear();
                });

                addDoctorBtn.setOnAction(e -> {

                    doctor d =
                            new doctor(
                                    dId.getText(),
                                    dName.getText(),
                                    Integer.parseInt(
                                            dAge.getText()),
                                    dSpec.getText());

                    h.addDoctor(d);

                    output.appendText(
                            "Doctor Added: " +
                                    d.name + "\n");

                    dId.clear();
                    dName.clear();
                    dAge.clear();
                    dSpec.clear();
                });

                appointmentBtn.setOnAction(e -> {

                    int pIndex =
                            Integer.parseInt(
                                    patientIndex.getText());

                    int dIndex =
                            Integer.parseInt(
                                    doctorIndex.getText());

                    patient p =
                            h.patients.get(pIndex);

                    doctor d =
                            h.doctors.get(dIndex);

                    h.makeAppointment(
                            p,
                            d,
                            appointmentDate.getText());

                    output.appendText(
                            "Appointment Booked: " +
                                    p.name +
                                    " with Dr. " +
                                    d.name + "\n");

                    patientIndex.clear();
                    doctorIndex.clear();
                    appointmentDate.clear();
                });

                showPatientsBtn.setOnAction(e -> {

                    output.clear();

                    output.appendText(
                            "\n--- Patients List ---\n");

                    if(h.patients.isEmpty()){

                        output.appendText(
                                "No Patients Added\n");
                    }

                    else{

                        for(patient p : h.patients){

                            output.appendText(
                                    "ID: " + p.id +
                                            " | Name: " + p.name +
                                            " | Disease: " + p.disease +
                                            "\n");
                        }
                    }
                });

                showDoctorsBtn.setOnAction(e -> {

                    output.appendText(
                            "\n--- Doctors List ---\n");

                    for (doctor d : h.doctors) {

                        output.appendText(
                                d.id +
                                        " | " +
                                        d.name +
                                        " | " +
                                        d.specialization + "\n");
                    }
                });

                showAppointmentsBtn.setOnAction(e -> {

                    output.appendText(
                            "\n--- Appointments ---\n");

                    for (appointments a : h.appointments) {

                        output.appendText(
                                a.p.name +
                                        " with Dr. " +
                                        a.d.name +
                                        " on " +
                                        a.date + "\n");
                    }
                });

                // ================= LAYOUT =================

                VBox root =
                        new VBox(
                                10,
                                title,

                                patientLabel,
                                pId,
                                pName,
                                pAge,
                                pDisease,
                                addPatientBtn,

                                doctorLabel,
                                dId,
                                dName,
                                dAge,
                                dSpec,
                                addDoctorBtn,

                                appointmentLabel,
                                patientIndex,
                                doctorIndex,
                                appointmentDate,
                                appointmentBtn,

                                showPatientsBtn,
                                showDoctorsBtn,
                                showAppointmentsBtn,

                                output);

                root.setPadding(new Insets(20));

                root.setBackground(
                        new Background(
                                new BackgroundFill(
                                        Color.web("#1E1E2F"),
                                        CornerRadii.EMPTY,
                                        Insets.EMPTY)));

                // ================= SCENE =================

                ScrollPane scroll =
                        new ScrollPane(root);

                scroll.setFitToWidth(true);

                Scene scene =
                        new Scene(scroll, 500, 700);

                stage.setScene(scene);

                stage.setTitle(
                        "Hospital Management System");

                stage.show();
            }

            public static void main(String[] args) {

                launch();
            }
        }
//        # Features Added
//
//* Add Patient
//* Add Doctor
//* Book Appointment
//* Show Patients
//* Show Doctors
//* Show Appointments
//* Styled Buttons
//* Dark Theme UI
//* Dynamic Output Area
//* Field Clearing After Submit
//
//# Styling Used
//
//* Dark background
//* Colored buttons
//* Bold headings
//* Larger fonts
//* Spacing and padding
//* Styled text area
//
//# Notes
//
//* Patients and doctors are stored in ArrayLists.
//* Appointments use patient index and doctor index.
//* Data is temporary and stored in memory only.
//        * You can later connect MySQL for permanent storage.
