package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import controller.CandidateController;

public class MainView extends JFrame {
    private CandidateController controller;
    
    // Components
    private JTextField txtName;
    private JComboBox<String> cmbPath;
    private JTextField txtWriting;
    private JTextField txtCoding;
    private JTextField txtInterview;    
    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JTable tableCandidates;
    private DefaultTableModel tableModel;
    
    public MainView() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Sistem Rekrutmen PT. OOP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Panel Input (Kiri)
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(6, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Komponen input
        inputPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);
        
        inputPanel.add(new JLabel("Path:"));
        cmbPath = new JComboBox<>(new String[]{"Android Developer", "Web Developer"});
        inputPanel.add(cmbPath);
        
        inputPanel.add(new JLabel("Writing:"));
        txtWriting = new JTextField();
        inputPanel.add(txtWriting);
        
        inputPanel.add(new JLabel("Coding:"));
        txtCoding = new JTextField();
        inputPanel.add(txtCoding);
        
        inputPanel.add(new JLabel("Interview:"));
        txtInterview = new JTextField();
        inputPanel.add(txtInterview);
        
        // Panel Button
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");
        
        // Set warna button
        btnAdd.setBackground(new Color(76, 175, 80));
        btnAdd.setForeground(Color.WHITE);
        btnUpdate.setBackground(new Color(33, 150, 243));
        btnUpdate.setForeground(Color.WHITE);
        btnDelete.setBackground(new Color(244, 67, 54));
        btnDelete.setForeground(Color.WHITE);
        btnClear.setBackground(new Color(158, 158, 158));
        btnClear.setForeground(Color.WHITE);
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        
        // Panel kiri (input + button)
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(inputPanel, BorderLayout.CENTER);
        leftPanel.add(buttonPanel, BorderLayout.SOUTH);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        leftPanel.setPreferredSize(new Dimension(300, 400));
        
        // Panel Kanan (Table) - Pastikan kolom sudah benar
        String[] columns = {"ID", "Name", "Path", "Writing", "Coding", "Interview", "Score", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableCandidates = new JTable(tableModel);
        tableCandidates.setRowHeight(25);
        tableCandidates.getTableHeader().setBackground(new Color(33, 150, 243));
        tableCandidates.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(tableCandidates);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Daftar Kandidat"));
        
        // Add ke frame utama
        add(leftPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);
        
        setSize(1000, 500);
        setLocationRelativeTo(null);
    }
    
    public void setController(CandidateController controller) {
        this.controller = controller;
    }
    
    // Getters
    public JTextField getTxtName() { return txtName; }
    public JComboBox<String> getCmbPath() { return cmbPath; }
    public JTextField getTxtWriting() { return txtWriting; }
    public JTextField getTxtCoding() { return txtCoding; }
    public JTextField getTxtInterview() { return txtInterview; }
    public JButton getBtnAdd() { return btnAdd; }
    public JButton getBtnUpdate() { return btnUpdate; }
    public JButton getBtnDelete() { return btnDelete; }
    public JButton getBtnClear() { return btnClear; }
    public JTable getTableCandidates() { return tableCandidates; }
    public DefaultTableModel getTableModel() { return tableModel; }
    
    public void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }
    
    public void clearForm() {
        txtName.setText("");
        cmbPath.setSelectedIndex(0);
        txtWriting.setText("");
        txtCoding.setText("");
        txtInterview.setText("");
        txtName.requestFocus();
    }
    
    public int getSelectedCandidateId() {
        int selectedRow = tableCandidates.getSelectedRow();
        if (selectedRow != -1) {
            return (int) tableModel.getValueAt(selectedRow, 0);
        }
        return -1;
    }
}