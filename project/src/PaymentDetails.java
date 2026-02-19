

import javax.swing.*;
import java.awt.event.*;

public class PaymentDetails {

    JPanel paymentPanel;
    static JTextField txtRoomCharges;
    static JTextField txtNoDays;
    static JTextField txtTotalRoomCharges;
    static JTextField txtServiceCharges;
    static JTextField txtBillingDate;
    static JTextField txtPaymentModeDetails;
    static JTextField txtTotalCharges;
    static JTextField txtBillNo;
    static JComboBox<String> comboBox; // Declare comboBox here
    static int billNoCounter = 100;  // หมายเลขบิลเริ่มต้น

    public PaymentDetails() {
        paymentPanel = new JPanel();
        paymentPanel.setLayout(null);
        paymentPanel.setBorder(BorderFactory.createTitledBorder("Payment Details"));
        paymentPanel.setBounds(10, 10, 750, 300); // Adjusted size for a better fit

        // Payment Details
        JLabel lblRoomCharges = new JLabel("Room Charges");
        lblRoomCharges.setBounds(20, 30, 100, 20);
        paymentPanel.add(lblRoomCharges);
        txtRoomCharges = new JTextField(10);
        txtRoomCharges.setBounds(120, 30, 140, 20);
        paymentPanel.add(txtRoomCharges);

        JLabel lblNoDays = new JLabel("No. Of Days");
        lblNoDays.setBounds(270, 30, 100, 20);
        paymentPanel.add(lblNoDays);
        txtNoDays = new JTextField(10);
        txtNoDays.setBounds(350, 30, 100, 20);
        paymentPanel.add(txtNoDays);

        JLabel lblTotalRoomCharges = new JLabel("Total Room Charges");
        lblTotalRoomCharges.setBounds(460, 30, 150, 20);
        paymentPanel.add(lblTotalRoomCharges);
        txtTotalRoomCharges = new JTextField(10);
        txtTotalRoomCharges.setBounds(590, 30, 120, 20);
        paymentPanel.add(txtTotalRoomCharges);

        JLabel lblServiceCharges = new JLabel("Service Charges");
        lblServiceCharges.setBounds(20, 60, 150, 20);
        paymentPanel.add(lblServiceCharges);
        txtServiceCharges = new JTextField(10);
        txtServiceCharges.setBounds(130, 60, 120, 20);
        paymentPanel.add(txtServiceCharges);

        JLabel lblBillingDate = new JLabel("Billing Date");
        lblBillingDate.setBounds(270, 60, 150, 20);
        paymentPanel.add(lblBillingDate);
        txtBillingDate = new JTextField(10);
        txtBillingDate.setBounds(350, 60, 120, 20);
        paymentPanel.add(txtBillingDate);
        JLabel lblBDate = new JLabel("(YYYY/MM/DD)");
        lblBDate.setBounds(490, 60, 150, 20);
        paymentPanel.add(lblBDate);

        JLabel lblPaymentMode = new JLabel("Payment Mode");
        lblPaymentMode.setBounds(20, 90, 150, 20);
        paymentPanel.add(lblPaymentMode);

        String[] paymentModes = {" ", "Cash", "Credit Card", "Insurance", "Online Payment"};
        comboBox = new JComboBox<>(paymentModes); // Initialize comboBox here
        comboBox.setBounds(130, 90, 130, 20);
        paymentPanel.add(comboBox);

        JLabel lblPaymentModeDetails = new JLabel("Payment Mode Details");
        lblPaymentModeDetails.setBounds(20, 120, 150, 20);
        paymentPanel.add(lblPaymentModeDetails);
        txtPaymentModeDetails = new JTextField(10);
        txtPaymentModeDetails.setBounds(160, 120, 300, 20);
        paymentPanel.add(txtPaymentModeDetails);

        JLabel lblTotalCharges = new JLabel("Total Charges");
        lblTotalCharges.setBounds(20, 150, 150, 20);
        paymentPanel.add(lblTotalCharges);
        txtTotalCharges = new JTextField(10);
        txtTotalCharges.setBounds(120, 150, 120, 20);
        paymentPanel.add(txtTotalCharges);

        JLabel lblBillNo = new JLabel("Bill No:");
        lblBillNo.setBounds(280, 150, 150, 20);
        paymentPanel.add(lblBillNo);
        txtBillNo = new JTextField(10);
        txtBillNo.setBounds(330, 150, 150, 20);
        paymentPanel.add(txtBillNo);

        // Add Calculate button
        JButton btnCalculate = new JButton("Calculate Result");
        btnCalculate.setBounds(500, 150, 150, 20);
        paymentPanel.add(btnCalculate);
        btnCalculate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateTotalCharges();
                String randomBillNo = generateRandomBillNo();
                txtBillNo.setText(randomBillNo);  // แสดงในช่องหมายเลขบิล

            }
        });
    }
    private void calculateTotalCharges() {
        try {
            double roomCharges = Double.parseDouble(txtRoomCharges.getText());
            int noDays = Integer.parseInt(txtNoDays.getText());
            double serviceCharges = Double.parseDouble(txtServiceCharges.getText());

            // Calculate Total Room Charges
            double totalRoomCharges = roomCharges * noDays;
            txtTotalRoomCharges.setText(String.valueOf(totalRoomCharges));

            // Calculate Total Charges
            double totalCharges = totalRoomCharges + serviceCharges;
            txtTotalCharges.setText(String.valueOf(totalCharges));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please fill in the correct numeric information.");
        }
    }
    private String generateRandomBillNo() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"; // ตัวอักษร A-Z
        StringBuilder billNo = new StringBuilder();

        // สุ่มตัวอักษร 1 ตัวจาก A-Z
        char randomChar = letters.charAt((int) (Math.random() * letters.length()));
        billNo.append(randomChar);

        // เพิ่มหมายเลขบิล (รูปแบบ B001, B002, ...)
        billNo.append(String.format("%03d", billNoCounter));  // สร้างหมายเลขบิลในรูปแบบ B001, B002, ...

        billNoCounter++;  // เพิ่มหมายเลขบิลทีละ 1

        return billNo.toString();
    }

    // Getter methods for all fields
    public String getTxtRoomCharges() {
        return txtRoomCharges.getText();
    }

    public String getTxtNoDays() {
        return txtNoDays.getText();
    }

    public String getTxtTotalRoomCharges() {
        return txtTotalRoomCharges.getText();
    }

    public String getTxtServiceCharges() {
        return txtServiceCharges.getText();
    }

    public String getTxtBillingDate() {
        return txtBillingDate.getText();
    }

    public String getTxtPaymentModeDetails() {
        return txtPaymentModeDetails.getText();
    }

    public String getTxtTotalCharges() {
        return txtTotalCharges.getText();
    }

    public String getTxtBillNo() {
        return txtBillNo.getText();
    }

    public JComboBox<String> getComboBox() {
        return comboBox;
    }

    public JPanel getPaymentPanel() {
        return paymentPanel;
    }

    // Setter methods for all fields
    public void setTxtRoomCharges(String roomCharges) {
        txtRoomCharges.setText(roomCharges);
    }

    public void setTxtNoDays(String noDays) {
        txtNoDays.setText(noDays);
    }

    public void setTxtTotalRoomCharges(String totalRoomCharges) {
        txtTotalRoomCharges.setText(totalRoomCharges);
    }

    public void setTxtServiceCharges(String serviceCharges) {
        txtServiceCharges.setText(serviceCharges);
    }

    public void setTxtBillingDate(String billingDate) {
        txtBillingDate.setText(billingDate);
    }

    public void setTxtPaymentModeDetails(String paymentModeDetails) {
        txtPaymentModeDetails.setText(paymentModeDetails);
    }

    public void setTxtTotalCharges(String totalCharges) {
        txtTotalCharges.setText(totalCharges);
    }

    public void setTxtBillNo(String billNo) {
        txtBillNo.setText(billNo);
    }

    public void setComboBox(String paymentMode) {
        comboBox.setSelectedItem(paymentMode);
    }

    public static void clearFields() {
        // Clear all fields
        txtRoomCharges.setText("");
        txtNoDays.setText("");
        txtTotalRoomCharges.setText("");
        txtServiceCharges.setText("");
        txtBillingDate.setText("");
        txtPaymentModeDetails.setText("");
        txtTotalCharges.setText("");
        txtBillNo.setText("");
        comboBox.setSelectedIndex(0); // Reset comboBox
    }
}
