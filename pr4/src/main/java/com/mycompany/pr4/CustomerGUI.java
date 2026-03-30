package com.mycompany.pr4;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.Files;
import java.sql.SQLException;
import java.util.List;

public class CustomerGUI extends JFrame {
    private DatabaseManager dbManager;
    private List<Customer> customers;
    private int currentIndex = 0;

    // Form fields
    private JTextField txtName, txtHomeAddr, txtHomePhone, txtBusAddr, txtBusPhone;
    private JTextField txtFax, txtCellular, txtPager, txtChildren, txtIncome;
    private JComboBox<String> cmbMarital;
    private JLabel lblPhoto;
    private byte[] photoBytes;

    public CustomerGUI() {
        setTitle("Customer Records Management");
        setSize(700, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        try {
            dbManager = new DatabaseManager();
            dbManager.initializeDatabase();
            loadCustomers();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
        }

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(14, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Home Address:"));
        txtHomeAddr = new JTextField();
        formPanel.add(txtHomeAddr);

        formPanel.add(new JLabel("Home Phone:"));
        txtHomePhone = new JTextField();
        formPanel.add(txtHomePhone);

        formPanel.add(new JLabel("Business Address:"));
        txtBusAddr = new JTextField();
        formPanel.add(txtBusAddr);

        formPanel.add(new JLabel("Business Phone:"));
        txtBusPhone = new JTextField();
        formPanel.add(txtBusPhone);

        formPanel.add(new JLabel("Fax:"));
        txtFax = new JTextField();
        formPanel.add(txtFax);

        formPanel.add(new JLabel("Cellular:"));
        txtCellular = new JTextField();
        formPanel.add(txtCellular);

        formPanel.add(new JLabel("Pager:"));
        txtPager = new JTextField();
        formPanel.add(txtPager);

        formPanel.add(new JLabel("Marital Status:"));
        cmbMarital = new JComboBox<>(new String[]{"Single", "Married", "Divorced", "Widowed"});
        formPanel.add(cmbMarital);

        formPanel.add(new JLabel("No. of Children:"));
        txtChildren = new JTextField();
        formPanel.add(txtChildren);

        formPanel.add(new JLabel("Annual Income:"));
        txtIncome = new JTextField();
        formPanel.add(txtIncome);

        formPanel.add(new JLabel("Photograph:"));
        JPanel photoPanel = new JPanel(new BorderLayout());
        lblPhoto = new JLabel("No Photo", SwingConstants.CENTER);
        lblPhoto.setPreferredSize(new Dimension(100, 100));
        lblPhoto.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JButton btnBrowse = new JButton("Browse");
        btnBrowse.addActionListener(e -> browsePhoto());
        photoPanel.add(lblPhoto, BorderLayout.CENTER);
        photoPanel.add(btnBrowse, BorderLayout.EAST);
        formPanel.add(photoPanel);

        add(formPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel btnPanel = new JPanel(new FlowLayout());
        
        JButton btnAdd = new JButton("Add");
        btnAdd.addActionListener(e -> addCustomer());
        btnPanel.add(btnAdd);

        JButton btnSave = new JButton("Save");
        btnSave.addActionListener(e -> saveCustomer());
        btnPanel.add(btnSave);

        JButton btnDelete = new JButton("Delete");
        btnDelete.addActionListener(e -> deleteCustomer());
        btnPanel.add(btnDelete);

        JButton btnFind = new JButton("Find");
        btnFind.addActionListener(e -> findCustomer());
        btnPanel.add(btnFind);

        JButton btnFirst = new JButton("First");
        btnFirst.addActionListener(e -> navigateFirst());
        btnPanel.add(btnFirst);

        JButton btnPrev = new JButton("Previous");
        btnPrev.addActionListener(e -> navigatePrevious());
        btnPanel.add(btnPrev);

        JButton btnNext = new JButton("Next");
        btnNext.addActionListener(e -> navigateNext());
        btnPanel.add(btnNext);

        JButton btnLast = new JButton("Last");
        btnLast.addActionListener(e -> navigateLast());
        btnPanel.add(btnLast);

        JButton btnAvgIncome = new JButton("Avg Married Income");
        btnAvgIncome.addActionListener(e -> showAverageIncome());
        btnPanel.add(btnAvgIncome);

        add(btnPanel, BorderLayout.SOUTH);

        displayCustomer();
    }

    private void browsePhoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Images", "jpg", "png", "gif"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                photoBytes = Files.readAllBytes(file.toPath());
                ImageIcon icon = new ImageIcon(new ImageIcon(photoBytes).getImage()
                    .getScaledInstance(100, 100, Image.SCALE_SMOOTH));
                lblPhoto.setIcon(icon);
                lblPhoto.setText("");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error loading photo: " + e.getMessage());
            }
        }
    }

    private void loadCustomers() throws SQLException {
        customers = dbManager.getAllCustomers();
        currentIndex = customers.isEmpty() ? -1 : 0;
    }

    private void displayCustomer() {
        if (customers.isEmpty() || currentIndex < 0) {
            clearForm();
            return;
        }
        
        Customer c = customers.get(currentIndex);
        txtName.setText(c.getName());
        txtHomeAddr.setText(c.getHomeAddress());
        txtHomePhone.setText(c.getHomePhone());
        txtBusAddr.setText(c.getBusinessAddress());
        txtBusPhone.setText(c.getBusinessPhone());
        txtFax.setText(c.getFax());
        txtCellular.setText(c.getCellular());
        txtPager.setText(c.getPager());
        cmbMarital.setSelectedItem(c.getMaritalStatus());
        txtChildren.setText(String.valueOf(c.getNoOfChildren()));
        txtIncome.setText(String.valueOf(c.getAnnualIncome()));
        
        photoBytes = c.getPhotograph();
        if (photoBytes != null && photoBytes.length > 0) {
            ImageIcon icon = new ImageIcon(new ImageIcon(photoBytes).getImage()
                .getScaledInstance(100, 100, Image.SCALE_SMOOTH));
            lblPhoto.setIcon(icon);
            lblPhoto.setText("");
        } else {
            lblPhoto.setIcon(null);
            lblPhoto.setText("No Photo");
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtHomeAddr.setText("");
        txtHomePhone.setText("");
        txtBusAddr.setText("");
        txtBusPhone.setText("");
        txtFax.setText("");
        txtCellular.setText("");
        txtPager.setText("");
        cmbMarital.setSelectedIndex(0);
        txtChildren.setText("");
        txtIncome.setText("");
        lblPhoto.setIcon(null);
        lblPhoto.setText("No Photo");
        photoBytes = null;
    }

    private Customer getFormData() {
        Customer c = new Customer();
        if (!customers.isEmpty() && currentIndex >= 0) {
            c.setId(customers.get(currentIndex).getId());
        }
        c.setName(txtName.getText());
        c.setHomeAddress(txtHomeAddr.getText());
        c.setHomePhone(txtHomePhone.getText());
        c.setBusinessAddress(txtBusAddr.getText());
        c.setBusinessPhone(txtBusPhone.getText());
        c.setFax(txtFax.getText());
        c.setCellular(txtCellular.getText());
        c.setPager(txtPager.getText());
        c.setMaritalStatus((String) cmbMarital.getSelectedItem());
        c.setNoOfChildren(Integer.parseInt(txtChildren.getText().isEmpty() ? "0" : txtChildren.getText()));
        c.setAnnualIncome(Double.parseDouble(txtIncome.getText().isEmpty() ? "0" : txtIncome.getText()));
        c.setPhotograph(photoBytes);
        return c;
    }

    private void addCustomer() {
        try {
            Customer c = getFormData();
            dbManager.addCustomer(c);
            loadCustomers();
            currentIndex = customers.size() - 1;
            displayCustomer();
            JOptionPane.showMessageDialog(this, "Customer added successfully!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void saveCustomer() {
        if (customers.isEmpty() || currentIndex < 0) {
            JOptionPane.showMessageDialog(this, "No customer to save!");
            return;
        }
        try {
            Customer c = getFormData();
            dbManager.updateCustomer(c);
            customers.set(currentIndex, c);
            JOptionPane.showMessageDialog(this, "Customer updated successfully!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void deleteCustomer() {
        if (customers.isEmpty() || currentIndex < 0) {
            JOptionPane.showMessageDialog(this, "No customer to delete!");
            return;
        }
        try {
            int confirm = JOptionPane.showConfirmDialog(this, "Delete this customer?");
            if (confirm == JOptionPane.YES_OPTION) {
                dbManager.deleteCustomer(customers.get(currentIndex).getId());
                loadCustomers();
                if (currentIndex >= customers.size()) currentIndex = customers.size() - 1;
                displayCustomer();
                JOptionPane.showMessageDialog(this, "Customer deleted!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void findCustomer() {
        String name = JOptionPane.showInputDialog(this, "Enter customer name:");
        if (name != null && !name.isEmpty()) {
            try {
                Customer c = dbManager.findCustomerByName(name);
                if (c != null) {
                    for (int i = 0; i < customers.size(); i++) {
                        if (customers.get(i).getId() == c.getId()) {
                            currentIndex = i;
                            displayCustomer();
                            return;
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Customer not found!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
    }

    private void navigateFirst() {
        if (!customers.isEmpty()) {
            currentIndex = 0;
            displayCustomer();
        }
    }

    private void navigatePrevious() {
        if (!customers.isEmpty() && currentIndex > 0) {
            currentIndex--;
            displayCustomer();
        }
    }

    private void navigateNext() {
        if (!customers.isEmpty() && currentIndex < customers.size() - 1) {
            currentIndex++;
            displayCustomer();
        }
    }

    private void navigateLast() {
        if (!customers.isEmpty()) {
            currentIndex = customers.size() - 1;
            displayCustomer();
        }
    }

    private void showAverageIncome() {
        try {
            double avg = dbManager.getAverageMarriedIncome();
            JOptionPane.showMessageDialog(this, 
                String.format("Average Annual Income of Married Customers: $%.2f", avg));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CustomerGUI gui = new CustomerGUI();
            gui.setVisible(true);
        });
    }
}
