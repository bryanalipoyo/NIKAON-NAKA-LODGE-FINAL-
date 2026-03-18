
import config.config;
import static config.config.connectDB;
import config.session;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author bryan
 */
public class addguest extends javax.swing.JDialog {

    
    
    private int roomId;
    private boolean checkInSuccessful = false;
    private double roomPrice = 0;
    private double totalAmount = 0.0;
    private String checkInTime;
    private String checkOutTime;
    private String receiptNumber;
    
    public addguest(java.awt.Frame parent, boolean modal, int roomId) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null); 
        this.roomId = roomId;
        
        String dbRoomType = getRoomTypeFromDB(this.roomId);
        jTextField1.setText(dbRoomType);
        jTextField1.setEditable(false);
        updateTotalAmount(); 

        jLabel8.setText("₱0");
        
        
    }
    
  private String getRoomTypeFromDB(int roomId) {
    String roomType = "";
    try (Connection conn = connectDB();
         PreparedStatement pst = conn.prepareStatement("SELECT room_type FROM rooms WHERE room_id = ?")) {
        pst.setInt(1, roomId);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            roomType = rs.getString("room_type"); // now matches your database
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return roomType;
}
    
    public boolean isCheckInSuccessful(int guestId, int roomId, int durationHours, double totalAmount) {

    String sql = "INSERT INTO stay (guest_id, room_id, check_in_time, duration_hours, total_amount, status) " +
                 "VALUES (?, ?, NOW(), ?, ?, 'Checked-in')";

    try (Connection conn = connectDB();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, guestId);
        pst.setInt(2, roomId);
        pst.setInt(3, durationHours);
        pst.setDouble(4, totalAmount);

        int rowsInserted = pst.executeUpdate();

        return rowsInserted > 0;  // true if inserted

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
  
  public double getRoomPrice(int roomId) {

    String sql = "SELECT price FROM rooms WHERE room_id = ?";
    double price = 0;

    try (Connection conn = connectDB();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, roomId);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            price = rs.getDouble("price");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return price;
}
  
  private double[] getRoomRates(int roomId) {
    double[] rates = new double[3]; // index 0 = 3hrs, 1 = 12hrs, 2 = 24hrs
    try (Connection conn = connectDB();
         PreparedStatement pst = conn.prepareStatement("SELECT rate_3hrs, rate_12hrs, rate_24hrs FROM rooms WHERE room_id = ?")) {
        pst.setInt(1, roomId);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            rates[0] = rs.getDouble("rate_3hrs");
            rates[1] = rs.getDouble("rate_12hrs");
            rates[2] = rs.getDouble("rate_24hrs");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return rates;
}
  
  private String getRoomNumberFromDB(int roomId) {
    String roomNumber = "";
    try (Connection conn = connectDB();
         PreparedStatement pst = conn.prepareStatement("SELECT room_number FROM rooms WHERE room_id = ?")) {
        pst.setInt(1, roomId);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            roomNumber = rs.getString("room_number");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return roomNumber;
}
  
    
private void updateTotalAmount() {
    totalAmount = 0;
    String duration = ((String) jComboBox1.getSelectedItem()).trim();

    double[] rates = getRoomRates(roomId);  // get rates for this room

    if (duration.equals("3 Hours")) {
        totalAmount = rates[0];
    } else if (duration.equals("12 Hours")) {
        totalAmount = rates[1];
    } else if (duration.equals("24 Hours")) {
        totalAmount = rates[2];
    } else {
        totalAmount = 0;
    }

    String roomType = jTextField1.getText();

    if (jCheckBox1.isSelected()) {
        totalAmount += 50; // Extra Pillow / Blanket
    }

    if (jCheckBox2.isSelected()) {
        totalAmount += 30; // Towel
    }

    jLabel8.setText("₱" + totalAmount);
}

public String getReceiptNo() {
    return this.receiptNumber;
}

public String getGuestName() {
    return guestname.getText();
}

public int getRoomNumber() {
    return Integer.parseInt(getRoomNumberFromDB(roomId));
}

public String getDuration() {
    return jComboBox1.getSelectedItem().toString().replace("Hours", "hrs");
}

public double getAdditionalFees() {
    double fees = 0;
    if (jCheckBox1.isSelected()) {
        fees += 50;
    }
    if (jCheckBox2.isSelected()) {
        fees += 30;
    }
    return fees;
}

public String getCheckInTime() {
    return checkInTime;
}

public String getCheckOutTime() {
    return checkOutTime;
}
  
  
    
    public double getTotalAmount() {
    return totalAmount;
}
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        guestname = new javax.swing.JTextField();
        validID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jCheckBox1 = new javax.swing.JCheckBox();
        jCheckBox2 = new javax.swing.JCheckBox();
        jLabel5 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Guest Name");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(51, 107, -1, -1));
        jPanel1.add(guestname, new org.netbeans.lib.awtextra.AbsoluteConstraints(51, 136, 462, 42));

        validID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                validIDActionPerformed(evt);
            }
        });
        jPanel1.add(validID, new org.netbeans.lib.awtextra.AbsoluteConstraints(51, 223, 462, 43));

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Valid ID Number");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(51, 194, -1, -1));

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Stay Duration");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 300, -1, -1));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "3 Hours", "12 Hours ", "24 Hours " }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel1.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 330, 214, 40));

        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Add-ons (Optional)");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 390, -1, -1));

        jCheckBox1.setBackground(new java.awt.Color(51, 51, 51));
        jCheckBox1.setForeground(new java.awt.Color(255, 255, 255));
        jCheckBox1.setText("Extra Pillow / Blanket");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        jPanel1.add(jCheckBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 420, -1, -1));

        jCheckBox2.setBackground(new java.awt.Color(51, 51, 51));
        jCheckBox2.setForeground(new java.awt.Color(255, 255, 255));
        jCheckBox2.setText("Towel ");
        jCheckBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox2ActionPerformed(evt);
            }
        });
        jPanel1.add(jCheckBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 450, -1, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("CHECK IN FORM");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 45, 571, -1));

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("CHECK IN GUEST");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 530, -1, -1));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 160, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 490, 160, 0));

        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("TOTAL AMOUNT:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 490, -1, -1));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 460, 110, 40));

        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Room Type");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 300, -1, -1));
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 330, 200, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 612, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        String selected = (String) jComboBox1.getSelectedItem();
     updateTotalAmount();
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jCheckBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox2ActionPerformed
         updateTotalAmount();        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox2ActionPerformed

    private void validIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_validIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_validIDActionPerformed

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
       try {
           
        

        config con = new config();

        String name = guestname.getText().trim();
        String idNumber = validID.getText().trim();

        if (name.isEmpty() || idNumber.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

                if (!idNumber.matches("^[a-zA-Z0-9-]{6,20}$")) {
            JOptionPane.showMessageDialog(this,
                "Invalid ID format!\n\n" +
                "• Use letters and numbers only\n" +
                "• Minimum 6 characters\n" +
                "• Example: A123456 or ID-99821",
                "Invalid ID",
                JOptionPane.WARNING_MESSAGE
            );
            validID.requestFocus();
            return;
        }

        // Get selected duration
        String selectedDuration = jComboBox1.getSelectedItem().toString().trim();

        int durationId = -1;
        int durationHours = 0;

        if (selectedDuration.startsWith("3")) {
            durationId = 1;
            durationHours = 3;
        } 
        else if (selectedDuration.startsWith("12")) {
            durationId = 2;
            durationHours = 12;
        } 
        else if (selectedDuration.startsWith("24")) {
            durationId = 3;
            durationHours = 24;
        } 
        else {
            JOptionPane.showMessageDialog(this, "Invalid duration selected!");
            return;
        }

        // Insert guest
        int guestId = con.insertGuestAndGetID(name, idNumber);

        if (guestId == -1) {
            JOptionPane.showMessageDialog(this, "Failed to insert guest.");
            return;
        }

        // Insert stay record
        int stayId = con.insertStayAndGetID(guestId, roomId, durationId, totalAmount);

        if (stayId == -1) {
            JOptionPane.showMessageDialog(this, "Error creating stay record.");
            return;
        }

        // Generate receipt number
       receiptNumber = "#" + (1000 + stayId);
        
        String roomNumber = getRoomNumberFromDB(roomId);

        // Set check-in and check-out time
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        java.time.format.DateTimeFormatter format =
        java.time.format.DateTimeFormatter.ofPattern("MMM dd yyyy hh:mm a");

    checkInTime = now.format(format);
    checkOutTime = now.plusHours(durationHours).format(format);

        // Get guest name
        String guest = getGuestName();
        checkInSuccessful = true;
        roomPrice = totalAmount;
        
        this.dispose();
        
        JOptionPane.showMessageDialog(this, "Guest Checked In Successfully!");

        // Open receipt
        receipt r = new receipt(null, true);

        r.setReceiptData(
                receiptNumber,
                session.getFullname(),
                guest,
                roomNumber,
                getDuration(),
                checkInTime,
                checkOutTime,
                totalAmount - getAdditionalFees(),
                getAdditionalFees(),
                totalAmount
        );

        r.setVisible(true);

        // Update room status
        con.updateRoomStatus(roomId, "OCCUPIED");
        checkInSuccessful = true;
        roomPrice = totalAmount;
        
     

        // Reset fields
        guestname.setText("");
        validID.setText("");
        jComboBox1.setSelectedIndex(0);
        jCheckBox1.setSelected(false);
        jCheckBox2.setSelected(false);

        updateTotalAmount();

      

    } catch (Exception e) {

        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        e.printStackTrace();
    }
    }//GEN-LAST:event_jLabel6MouseClicked

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
         updateTotalAmount();        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(addguest.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(addguest.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(addguest.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(addguest.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
              addguest dialog = new addguest(new javax.swing.JFrame(), true, 1);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField guestname;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JCheckBox jCheckBox2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField validID;
    // End of variables declaration//GEN-END:variables

   public boolean isCheckInSuccessful() {
    return checkInSuccessful;
}
   public double getRoomPrice() {
    return roomPrice;
}
}
