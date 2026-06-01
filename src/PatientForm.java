import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class PatientForm {
    public PatientForm() {
        JFrame frame = new JFrame("Add Patient");
        frame.setSize(300, 200);
        frame.setLayout(new GridLayout(3, 2));

        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JButton submitBtn = new JButton("Submit");

        frame.add(new JLabel("Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Age:"));
        frame.add(ageField);
        frame.add(new JLabel(""));
        frame.add(submitBtn);

        submitBtn.addActionListener(e -> {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO patient (name, age) VALUES (?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, nameField.getText());
                ps.setInt(2, Integer.parseInt(ageField.getText()));
                ps.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Patient added successfully!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        frame.setVisible(true);
    }
}
