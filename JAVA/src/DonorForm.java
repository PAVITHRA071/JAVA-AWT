import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DonorForm extends JFrame {
    private JTextField txtName, txtAge, txtBloodGroup, txtDate;
    private JComboBox<String> comboGender;
    private JTable table;
    private DefaultTableModel model;

    public DonorForm() {
        setTitle("Blood Donation System");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(230, 240, 255)); // light sky background

        // 🔴 Title Label
        JLabel lblTitle = new JLabel("🩸 BLOOD DONATION SYSTEM 🩸", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setForeground(new Color(200, 0, 0));
        lblTitle.setBounds(150, 10, 550, 40);
        add(lblTitle);

        // 🧍 Name
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(100, 70, 100, 30);
        add(lblName);
        txtName = new JTextField();
        txtName.setBounds(160, 70, 150, 25);
        add(txtName);

        // 🎂 Age
        JLabel lblAge = new JLabel("Age:");
        lblAge.setBounds(340, 70, 80, 30);
        add(lblAge);
        txtAge = new JTextField();
        txtAge.setBounds(380, 70, 50, 25);
        add(txtAge);

        // ⚧ Gender
        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(450, 70, 70, 30);
        add(lblGender);
        comboGender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        comboGender.setBounds(510, 70, 90, 25);
        add(comboGender);

        // 🩸 Blood Group
        JLabel lblBlood = new JLabel("Blood Group:");
        lblBlood.setBounds(100, 110, 100, 30);
        add(lblBlood);
        txtBloodGroup = new JTextField();
        txtBloodGroup.setBounds(190, 110, 80, 25);
        add(txtBloodGroup);

        // 📅 Date
        JLabel lblDate = new JLabel("Date:");
        lblDate.setBounds(300, 110, 50, 30);
        add(lblDate);
        txtDate = new JTextField("YYYY-MM-DD");
        txtDate.setBounds(340, 110, 100, 25);
        add(txtDate);

        // 💾 Save Donor Button
        JButton btnSave = new JButton("Save Donor");
        btnSave.setBackground(new Color(0, 120, 255));
        btnSave.setForeground(Color.white);
        btnSave.setBounds(480, 110, 120, 30);
        add(btnSave);

        // 👀 View Donors Button
        JButton btnView = new JButton("View Donors");
        btnView.setBackground(new Color(0, 150, 0));
        btnView.setForeground(Color.white);
        btnView.setBounds(620, 110, 120, 30);
        add(btnView);

        // 🧾 Table
        String[] columns = {"ID", "Name", "Age", "Gender", "Blood Group", "Date"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(80, 160, 700, 250);
        add(scrollPane);

        // 💾 Save Donor Action
        btnSave.addActionListener(e -> saveDonor());

        // 👀 View Donors Action
        btnView.addActionListener(e -> loadDonors());
    }

    private void saveDonor() {
        String name = txtName.getText();
        String age = txtAge.getText();
        String gender = (String) comboGender.getSelectedItem();
        String blood = txtBloodGroup.getText();
        String date = txtDate.getText();

        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO donors (name, age, gender, blood_group, date) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setInt(2, Integer.parseInt(age));
            pst.setString(3, gender);
            pst.setString(4, blood);
            pst.setString(5, date);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Donor saved successfully!");
            txtName.setText(""); txtAge.setText(""); txtBloodGroup.setText(""); txtDate.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void loadDonors() {
        model.setRowCount(0);
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM donors");
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("blood_group"),
                        rs.getString("date")
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DonorForm app = new DonorForm();
            app.setLocationRelativeTo(null);
            app.setVisible(true);
        });
    }
}
