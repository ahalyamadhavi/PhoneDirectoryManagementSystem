import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PhoneDirectoryGUI extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    private JTextField txtName;
    private JTextField txtPhone;
    private JTextField txtCompany;
    private JTextArea txtArea;

    private ContactManager manager = new ContactManager();

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    PhoneDirectoryGUI frame = new PhoneDirectoryGUI();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public PhoneDirectoryGUI() {

        setTitle("Phone Directory");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 450);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // Name Label
        JLabel lblName = new JLabel("Name");
        lblName.setBounds(30, 20, 70, 25);
        contentPane.add(lblName);

        // Name TextField
        txtName = new JTextField();
        txtName.setBounds(110, 20, 250, 25);
        contentPane.add(txtName);

        // Phone Label
        JLabel lblPhone = new JLabel("Phone");
        lblPhone.setBounds(30, 60, 70, 25);
        contentPane.add(lblPhone);

        // Phone TextField
        txtPhone = new JTextField();
        txtPhone.setBounds(110, 60, 250, 25);
        contentPane.add(txtPhone);

        // Company Label
        JLabel lblCompany = new JLabel("Company");
        lblCompany.setBounds(30, 100, 70, 25);
        contentPane.add(lblCompany);

        // Company TextField
        txtCompany = new JTextField();
        txtCompany.setBounds(110, 100, 250, 25);
        contentPane.add(txtCompany);

        // Add Button
        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(30, 150, 100, 30);
        contentPane.add(btnAdd);

        // Search Button
        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(150, 150, 100, 30);
        contentPane.add(btnSearch);

        // Delete Button
        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(270, 150, 100, 30);
        contentPane.add(btnDelete);

        // Display Button
        JButton btnDisplay = new JButton("Display All");
        btnDisplay.setBounds(150, 190, 120, 30);
        contentPane.add(btnDisplay);

        // ScrollPane
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(30, 240, 420, 140);
        contentPane.add(scrollPane);

        // TextArea
        txtArea = new JTextArea();
        scrollPane.setViewportView(txtArea);

        // ADD BUTTON
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String name = txtName.getText();
                String phone = txtPhone.getText();
                String company = txtCompany.getText();

                if (company.isEmpty()) {
                    txtArea.setText(
                            manager.addContact(
                                    new PersonalContact(name, phone)));
                } else {
                    txtArea.setText(
                            manager.addContact(
                                    new BusinessContact(name, phone, company)));
                }

                txtName.setText("");
                txtPhone.setText("");
                txtCompany.setText("");
            }
        });

        // SEARCH BUTTON
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                txtArea.setText(
                        manager.searchByPhone(txtPhone.getText()));

            }
        });

        // DELETE BUTTON
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                txtArea.setText(
                        manager.deleteContact(txtPhone.getText()));

            }
        });

        // DISPLAY BUTTON
        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                txtArea.setText(
                        manager.displayAll());

            }
        });

    }
}