package com.medbook.bridge;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.Optional;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        List<Patient> patientList = new ArrayList<>();
        List<Patient> empty = List.of();
        patientList.add(new Patient("Dat", LocalDate.of(2000, 8, 19)));
        patientList.add(new Patient("Long", LocalDate.of(1990, 8, 19)));
        patientList.add(new Patient("Ann", LocalDate.of(1955, 8, 19)));

        System.out.println(App.oldestPatientName(patientList));
        System.out.println(App.oldestPatientName(new ArrayList<>()));
    }

    public static Optional<String> oldestPatientName(List<Patient> patientList) {
        Optional<String> oldestPatient = patientList.stream().min(Comparator.comparing(Patient::dob)).map(Patient::name);

        return oldestPatient;
    }
}
