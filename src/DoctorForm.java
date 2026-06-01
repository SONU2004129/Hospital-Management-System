import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DoctorForm {
    public DoctorForm() {
        JFrame frame = new JFrame("Add Doctor");
        frame.setSize(300, 250);
        frame.setLayout(new GridLayout(5, 2));

        JTextField nameField = new JTextField();
        JTextField specField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();
        JButton submitBtn = new JButton("Submit");

        frame.add(new JLabel("Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Specialization:"));
        frame.add(specField);
        frame.add(new JLabel("Phone:"));
        frame.add(phoneField);
        frame.add(new JLabel("Email:"));
        frame.add(emailField);
        frame.add(new JLabel(""));
        frame.add(submitBtn);

        submitBtn.addActionListener(e -> {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO doctor (name, specialization, phone, email) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, nameField.getText());
                ps.setString(2, specField.getText());
                ps.setString(3, phoneField.getText());
                ps.setString(4, emailField.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Doctor added successfully!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        frame.setVisible(true);
    }
}
