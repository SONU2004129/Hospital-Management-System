import javax.swing.*;
import java.awt.event.*;

public class MainMenu {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Hospital Management - Main Menu");
        frame.setSize(1366, 768);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JButton addPatientBtn = new JButton("Add Patient");
        JButton addDoctorBtn  = new JButton("Add Doctor");
        

        addPatientBtn.setBounds(500, 200, 150, 30);
        addDoctorBtn.setBounds(500, 300, 150, 30);

        frame.add(addPatientBtn);
        frame.add(addDoctorBtn);

        addPatientBtn.addActionListener(e -> {
            new PatientForm(); // opens the patient form
        });

        addDoctorBtn.addActionListener(e -> {
            new DoctorForm(); // opens the doctor form
        });

        frame.setVisible(true);
    }
}
