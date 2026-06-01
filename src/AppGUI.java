import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class AppGUI {
    public static void main(String[] args) {
        new AppGUI().startApp();
    }

    void startApp() {
        JFrame frame = new JFrame("Hospital Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        CardLayout cardLayout = new CardLayout();
        JPanel mainPanel = new JPanel(cardLayout);

        // -------------------- Main Menu --------------------
        JPanel menuPanel = new JPanel(new GridLayout(3, 1, 20, 20)); // Increased gaps
        JButton patientBtn = new JButton("Add Patient");
        JButton doctorBtn = new JButton("Add Doctor");
        JButton viewBtn = new JButton("Manage Records");
        menuPanel.add(patientBtn);
        menuPanel.add(doctorBtn);
        menuPanel.add(viewBtn);

        // Set font sizes
        patientBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        doctorBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        viewBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        patientBtn.setPreferredSize(new Dimension(250, 60)); // Larger button size
        doctorBtn.setPreferredSize(new Dimension(250, 60));
        viewBtn.setPreferredSize(new Dimension(250, 60));

        // -------------------- Add Patient Panel --------------------
        JPanel patientPanel = new JPanel(new GridLayout(3, 2, 20, 20));
        JLabel pNameLabel = new JLabel("Name:");
        JTextField pName = new JTextField();
        JLabel pAgeLabel = new JLabel("Age:");
        JTextField pAge = new JTextField();
        JButton pSubmit = new JButton("Submit");
        JButton pBack = new JButton("Back");
        patientPanel.add(pNameLabel);
        patientPanel.add(pName);
        patientPanel.add(pAgeLabel);
        patientPanel.add(pAge);
        patientPanel.add(pSubmit);
        patientPanel.add(pBack);

        // Set font sizes
        pNameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        pAgeLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        pName.setFont(new Font("Arial", Font.PLAIN, 16));
        pAge.setFont(new Font("Arial", Font.PLAIN, 16));
        pSubmit.setFont(new Font("Arial", Font.PLAIN, 18));
        pBack.setFont(new Font("Arial", Font.PLAIN, 18));
        pName.setPreferredSize(new Dimension(250, 40)); // Larger text field
        pAge.setPreferredSize(new Dimension(250, 40));

        // -------------------- Add Doctor Panel --------------------
        JPanel doctorPanel = new JPanel(new GridLayout(5, 2, 20, 20));
        JLabel dNameLabel = new JLabel("Name:");
        JTextField dName = new JTextField();
        JLabel dSpecLabel = new JLabel("Specialization:");
        JTextField dSpec = new JTextField();
        JLabel dPhoneLabel = new JLabel("Phone:");
        JTextField dPhone = new JTextField();
        JLabel dEmailLabel = new JLabel("Email:");
        JTextField dEmail = new JTextField();
        JButton dSubmit = new JButton("Submit");
        JButton dBack = new JButton("Back");
        doctorPanel.add(dNameLabel);
        doctorPanel.add(dName);
        doctorPanel.add(dSpecLabel);
        doctorPanel.add(dSpec);
        doctorPanel.add(dPhoneLabel);
        doctorPanel.add(dPhone);
        doctorPanel.add(dEmailLabel);
        doctorPanel.add(dEmail);
        doctorPanel.add(dSubmit);
        doctorPanel.add(dBack);

        // Set font sizes
        dNameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        dSpecLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        dPhoneLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        dEmailLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        dName.setFont(new Font("Arial", Font.PLAIN, 16));
        dSpec.setFont(new Font("Arial", Font.PLAIN, 16));
        dPhone.setFont(new Font("Arial", Font.PLAIN, 16));
        dEmail.setFont(new Font("Arial", Font.PLAIN, 16));
        dSubmit.setFont(new Font("Arial", Font.PLAIN, 18));
        dBack.setFont(new Font("Arial", Font.PLAIN, 18));
        dName.setPreferredSize(new Dimension(250, 40));
        dSpec.setPreferredSize(new Dimension(250, 40));
        dPhone.setPreferredSize(new Dimension(250, 40));
        dEmail.setPreferredSize(new Dimension(250, 40));

        // -------------------- View/Edit/Delete Panel --------------------
        JPanel viewPanel = new JPanel(new BorderLayout(20, 20));
        DefaultTableModel patientModel = new DefaultTableModel(new String[]{"ID", "Name", "Age"}, 0);
        DefaultTableModel doctorModel = new DefaultTableModel(new String[]{"ID", "Name", "Specialization", "Phone", "Email"}, 0);
        JTable patientTable = new JTable(patientModel);
        JTable doctorTable = new JTable(doctorModel);

        // Set font sizes for tables
        patientTable.setFont(new Font("Arial", Font.PLAIN, 16));
        doctorTable.setFont(new Font("Arial", Font.PLAIN, 16));
        patientTable.getTableHeader().setFont(new Font("Arial", Font.PLAIN, 18));
        doctorTable.getTableHeader().setFont(new Font("Arial", Font.PLAIN, 18));

        // Adjust column widths for better visibility
        patientTable.getColumnModel().getColumn(0).setPreferredWidth(50); // ID
        patientTable.getColumnModel().getColumn(1).setPreferredWidth(150); // Name
        patientTable.getColumnModel().getColumn(2).setPreferredWidth(100); // Age
        doctorTable.getColumnModel().getColumn(0).setPreferredWidth(50); // ID
        doctorTable.getColumnModel().getColumn(1).setPreferredWidth(150); // Name
        doctorTable.getColumnModel().getColumn(2).setPreferredWidth(150); // Specialization
        doctorTable.getColumnModel().getColumn(3).setPreferredWidth(120); // Phone
        doctorTable.getColumnModel().getColumn(4).setPreferredWidth(150); // Email

        JScrollPane patientScroll = new JScrollPane(patientTable);
        patientScroll.setBorder(BorderFactory.createTitledBorder("Patient Details"));
        JScrollPane doctorScroll = new JScrollPane(doctorTable);
        doctorScroll.setBorder(BorderFactory.createTitledBorder("Doctor Details"));

        JPanel tablesPanel = new JPanel(new GridLayout(1, 2, 20, 20));
        tablesPanel.add(patientScroll);
        tablesPanel.add(doctorScroll);

        JPanel viewButtonPanel = new JPanel(new FlowLayout());
        JButton loadBtn = new JButton("Load");
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");
        JButton viewBackBtn = new JButton("Back");
        viewButtonPanel.add(loadBtn);
        viewButtonPanel.add(editBtn);
        viewButtonPanel.add(deleteBtn);
        viewButtonPanel.add(viewBackBtn);

        // Set font sizes for view panel buttons
        loadBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        editBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        deleteBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        viewBackBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        loadBtn.setPreferredSize(new Dimension(120, 50));
        editBtn.setPreferredSize(new Dimension(120, 50));
        deleteBtn.setPreferredSize(new Dimension(120, 50));
        viewBackBtn.setPreferredSize(new Dimension(120, 50));

        viewPanel.add(tablesPanel, BorderLayout.CENTER);
        viewPanel.add(viewButtonPanel, BorderLayout.SOUTH);

        // -------------------- Add Panels to Main Panel --------------------
        mainPanel.add(menuPanel, "menu");
        mainPanel.add(patientPanel, "patient");
        mainPanel.add(doctorPanel, "doctor");
        mainPanel.add(viewPanel, "view");

        frame.add(mainPanel);
        frame.setVisible(true);

        // -------------------- Navigation --------------------
        patientBtn.addActionListener(e -> cardLayout.show(mainPanel, "patient"));
        doctorBtn.addActionListener(e -> cardLayout.show(mainPanel, "doctor"));
        viewBtn.addActionListener(e -> cardLayout.show(mainPanel, "view"));
        pBack.addActionListener(e -> cardLayout.show(mainPanel, "menu"));
        dBack.addActionListener(e -> cardLayout.show(mainPanel, "menu"));
        viewBackBtn.addActionListener(e -> cardLayout.show(mainPanel, "menu"));

        // -------------------- Submit Patient --------------------
        pSubmit.addActionListener(e -> {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO patient (name, age) VALUES (?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, pName.getText());
                ps.setInt(2, Integer.parseInt(pAge.getText()));
                ps.executeUpdate();
                JOptionPane.showMessageDialog(frame, "✅ Patient added!");
                pName.setText("");
                pAge.setText("");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // -------------------- Submit Doctor --------------------
        dSubmit.addActionListener(e -> {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO doctor (name, specialization, phone, email) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, dName.getText());
                ps.setString(2, dSpec.getText());
                ps.setString(3, dPhone.getText());
                ps.setString(4, dEmail.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(frame, "✅ Doctor added!");
                dName.setText("");
                dSpec.setText("");
                dPhone.setText("");
                dEmail.setText("");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // -------------------- Load Records --------------------
        loadBtn.addActionListener(e -> {
            patientModel.setRowCount(0);
            doctorModel.setRowCount(0);
            try (Connection conn = DatabaseConnection.getConnection()) {
                Statement stmt = conn.createStatement();
                ResultSet rs1 = stmt.executeQuery("SELECT * FROM patient");
                while (rs1.next()) {
                    patientModel.addRow(new Object[]{
                        rs1.getInt("id"), rs1.getString("name"), rs1.getInt("age")
                    });
                }
                ResultSet rs2 = stmt.executeQuery("SELECT * FROM doctor");
                while (rs2.next()) {
                    doctorModel.addRow(new Object[]{
                        rs2.getInt("id"), rs2.getString("name"),
                        rs2.getString("specialization"),
                        rs2.getString("phone"),
                        rs2.getString("email")
                    });
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // -------------------- Delete Selected --------------------
        deleteBtn.addActionListener(e -> {
            try (Connection conn = DatabaseConnection.getConnection()) {
                int patientRow = patientTable.getSelectedRow();
                int doctorRow = doctorTable.getSelectedRow();

                if (patientRow != -1) {
                    int id = (int) patientModel.getValueAt(patientRow, 0);
                    PreparedStatement ps = conn.prepareStatement("DELETE FROM patient WHERE id = ?");
                    ps.setInt(1, id);
                    ps.executeUpdate();
                    patientModel.removeRow(patientRow);
                    JOptionPane.showMessageDialog(frame, "✅ Patient deleted.");
                } else if (doctorRow != -1) {
                    int id = (int) doctorModel.getValueAt(doctorRow, 0);
                    PreparedStatement ps = conn.prepareStatement("DELETE FROM doctor WHERE id = ?");
                    ps.setInt(1, id);
                    ps.executeUpdate();
                    doctorModel.removeRow(doctorRow);
                    JOptionPane.showMessageDialog(frame, "✅ Doctor deleted.");
                } else {
                    JOptionPane.showMessageDialog(frame, "⚠️ Please select a row to delete.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // -------------------- Edit Selected --------------------
        editBtn.addActionListener(e -> {
            try (Connection conn = DatabaseConnection.getConnection()) {
                int patientRow = patientTable.getSelectedRow();
                int doctorRow = doctorTable.getSelectedRow();

                if (patientRow != -1) {
                    int id = (int) patientModel.getValueAt(patientRow, 0);
                    String name = JOptionPane.showInputDialog(frame, "New Name:", patientModel.getValueAt(patientRow, 1));
                    int age = Integer.parseInt(JOptionPane.showInputDialog(frame, "New Age:", patientModel.getValueAt(patientRow, 2)));
                    PreparedStatement ps = conn.prepareStatement("UPDATE patient SET name=?, age=? WHERE id=?");
                    ps.setString(1, name);
                    ps.setInt(2, age);
                    ps.setInt(3, id);
                    ps.executeUpdate();
                    patientModel.setValueAt(name, patientRow, 1);
                    patientModel.setValueAt(age, patientRow, 2);
                    JOptionPane.showMessageDialog(frame, "✅ Patient updated!");
                } else if (doctorRow != -1) {
                    int id = (int) doctorModel.getValueAt(doctorRow, 0);
                    String name = JOptionPane.showInputDialog(frame, "New Name:", doctorModel.getValueAt(doctorRow, 1));
                    String spec = JOptionPane.showInputDialog(frame, "New Specialization:", doctorModel.getValueAt(doctorRow, 2));
                    String phone = JOptionPane.showInputDialog(frame, "New Phone:", doctorModel.getValueAt(doctorRow, 3));
                    String email = JOptionPane.showInputDialog(frame, "New Email:", doctorModel.getValueAt(doctorRow, 4));
                    PreparedStatement ps = conn.prepareStatement(
                        "UPDATE doctor SET name=?, specialization=?, phone=?, email=? WHERE id=?");
                    ps.setString(1, name);
                    ps.setString(2, spec);
                    ps.setString(3, phone);
                    ps.setString(4, email);
                    ps.setInt(5, id);
                    ps.executeUpdate();
                    doctorModel.setValueAt(name, doctorRow, 1);
                    doctorModel.setValueAt(spec, doctorRow, 2);
                    doctorModel.setValueAt(phone, doctorRow, 3);
                    doctorModel.setValueAt(email, doctorRow, 4);
                    JOptionPane.showMessageDialog(frame, "✅ Doctor updated!");
                } else {
                    JOptionPane.showMessageDialog(frame, "⚠️ Please select a row to edit.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }
}