import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class GUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Hospital Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JTabbedPane tabbedPane = new JTabbedPane();

        // ----------------- Patient Panel -----------------
        JPanel patientPanel = new JPanel(new GridLayout(3, 2));
        JTextField patientNameField = new JTextField();
        JTextField patientAgeField = new JTextField();
        JButton addPatientButton = new JButton("Add Patient");

        patientPanel.add(new JLabel("Name:"));
        patientPanel.add(patientNameField);
        patientPanel.add(new JLabel("Age:"));
        patientPanel.add(patientAgeField);
        patientPanel.add(new JLabel(""));
        patientPanel.add(addPatientButton);

        addPatientButton.addActionListener(e -> {
            String name = patientNameField.getText();
            int age = Integer.parseInt(patientAgeField.getText());
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO patient (name, age) VALUES (?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, name);
                stmt.setInt(2, age);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(frame, "✅ Patient added!");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "❌ Failed to add patient.");
            }
        });

        
     // ----------------- Doctor Panel -----------------
        JPanel doctorPanel = new JPanel(new GridLayout(5, 2));
        JTextField doctorNameField = new JTextField();
        JTextField specializationField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();
        JButton addDoctorButton = new JButton("Add Doctor");

        doctorPanel.add(new JLabel("Name:"));
        doctorPanel.add(doctorNameField);
        doctorPanel.add(new JLabel("Specialization:"));
        doctorPanel.add(specializationField);
        doctorPanel.add(new JLabel("Phone:"));
        doctorPanel.add(phoneField);
        doctorPanel.add(new JLabel("Email:"));
        doctorPanel.add(emailField);
        doctorPanel.add(new JLabel(""));
        doctorPanel.add(addDoctorButton);

        addDoctorButton.addActionListener(e -> {
            String name = doctorNameField.getText();
            String specialization = specializationField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();

            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO doctor (name, specialization, phone, email) VALUES (?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, name);
                stmt.setString(2, specialization);
                stmt.setString(3, phone);
                stmt.setString(4, email);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "✅ Doctor added!");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "❌ Failed to add doctor.");
            }
        });


        // Add both panels to tabs
        tabbedPane.addTab("Add Patient", patientPanel);
        tabbedPane.addTab("Add Doctor", doctorPanel);

        frame.add(tabbedPane);
        frame.setVisible(true);
    }
}
