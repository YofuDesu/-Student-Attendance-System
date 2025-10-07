import java.sql.*;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.util.logging.Level;
import java.util.logging.Logger;



public class addnewstudent extends javax.swing.JFrame {

  
    public addnewstudent() {     
        initComponents();
        
    }


    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel34 = new javax.swing.JPanel();
        lastnametxt = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel35 = new javax.swing.JPanel();
        firstnametxt = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jPanel36 = new javax.swing.JPanel();
        birthdaytxt = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jPanel39 = new javax.swing.JPanel();
        courseidtxt = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jButton7 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtable = new javax.swing.JTable();
        jPanel13 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        jPanel42 = new javax.swing.JPanel();
        emailtxt = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jPanel41 = new javax.swing.JPanel();
        addresstxt = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        enter = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        enter1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(750, 450));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 0));

        jPanel11.setPreferredSize(new java.awt.Dimension(100, 20));

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 20, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel11);

        jPanel3.setPreferredSize(new java.awt.Dimension(200, 70));
        jPanel3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 6));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("Add");
        jPanel3.add(jLabel1);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel2.setText("New");
        jPanel3.add(jLabel2);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel3.setText("Student");
        jPanel3.add(jLabel3);

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("Page");
        jLabel15.setMinimumSize(new java.awt.Dimension(40, 22));
        jLabel15.setPreferredSize(new java.awt.Dimension(60, 22));
        jPanel3.add(jLabel15);

        jPanel1.add(jPanel3);

        jPanel4.setPreferredSize(new java.awt.Dimension(200, 50));

        jPanel34.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel34.setLayout(new java.awt.BorderLayout());

        lastnametxt.setMinimumSize(new java.awt.Dimension(40, 22));
        lastnametxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lastnametxtActionPerformed(evt);
            }
        });
        jPanel34.add(lastnametxt, java.awt.BorderLayout.PAGE_END);

        jLabel16.setText("Last Name");
        jPanel34.add(jLabel16, java.awt.BorderLayout.LINE_START);

        jPanel4.add(jPanel34);

        jPanel1.add(jPanel4);

        jPanel5.setPreferredSize(new java.awt.Dimension(200, 50));

        jPanel35.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel35.setLayout(new java.awt.BorderLayout());

        firstnametxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                firstnametxtActionPerformed(evt);
            }
        });
        jPanel35.add(firstnametxt, java.awt.BorderLayout.PAGE_END);

        jLabel17.setText("First Name");
        jPanel35.add(jLabel17, java.awt.BorderLayout.LINE_START);

        jPanel5.add(jPanel35);

        jPanel1.add(jPanel5);

        jPanel6.setPreferredSize(new java.awt.Dimension(200, 50));

        jPanel36.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel36.setLayout(new java.awt.BorderLayout());

        birthdaytxt.setMinimumSize(new java.awt.Dimension(40, 22));
        birthdaytxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                birthdaytxtActionPerformed(evt);
            }
        });
        jPanel36.add(birthdaytxt, java.awt.BorderLayout.PAGE_END);

        jLabel18.setText("Birthday");
        jPanel36.add(jLabel18, java.awt.BorderLayout.LINE_START);

        jPanel6.add(jPanel36);

        jPanel1.add(jPanel6);

        jPanel9.setPreferredSize(new java.awt.Dimension(200, 50));
        jPanel9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 2));

        jPanel39.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel39.setLayout(new java.awt.BorderLayout());

        courseidtxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                courseidtxtActionPerformed(evt);
            }
        });
        jPanel39.add(courseidtxt, java.awt.BorderLayout.PAGE_END);

        jLabel21.setText("CourseID");
        jPanel39.add(jLabel21, java.awt.BorderLayout.LINE_START);

        jPanel9.add(jPanel39);

        jPanel1.add(jPanel9);

        jPanel7.setPreferredSize(new java.awt.Dimension(200, 50));
        jPanel1.add(jPanel7);

        jPanel10.setPreferredSize(new java.awt.Dimension(200, 30));
        jPanel10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 2));

        jButton7.setBackground(new java.awt.Color(0, 0, 146));
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Sign out");
        jButton7.setPreferredSize(new java.awt.Dimension(140, 25));
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel10.add(jButton7);

        jPanel1.add(jPanel10);

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 450));

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel12.setLayout(new java.awt.BorderLayout());

        jtable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Last Name", "First Name", "Birthday", "Address", "Email", "CourseID"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jtable.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jtableAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jtable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jtableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jtable);
        if (jtable.getColumnModel().getColumnCount() > 0) {
            jtable.getColumnModel().getColumn(0).setPreferredWidth(15);
        }

        jPanel12.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 510, 230));

        jPanel13.setLayout(new java.awt.BorderLayout());

        jPanel15.setPreferredSize(new java.awt.Dimension(250, 200));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/New folder/smcbilogo.png"))); // NOI18N

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
                .addContainerGap(53, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(47, 47, 47))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel13.add(jPanel15, java.awt.BorderLayout.EAST);

        jPanel14.setPreferredSize(new java.awt.Dimension(250, 200));

        jPanel16.setPreferredSize(new java.awt.Dimension(250, 49));
        jPanel16.setLayout(new java.awt.BorderLayout());

        jPanel42.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel42.setLayout(new java.awt.BorderLayout());

        emailtxt.setMinimumSize(new java.awt.Dimension(40, 22));
        emailtxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailtxtActionPerformed(evt);
            }
        });
        jPanel42.add(emailtxt, java.awt.BorderLayout.PAGE_END);

        jLabel24.setText("Email");
        jPanel42.add(jLabel24, java.awt.BorderLayout.LINE_START);

        jPanel16.add(jPanel42, java.awt.BorderLayout.CENTER);

        jPanel14.add(jPanel16);

        jPanel18.setPreferredSize(new java.awt.Dimension(250, 49));
        jPanel18.setLayout(new java.awt.BorderLayout());

        jPanel41.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel41.setLayout(new java.awt.BorderLayout());

        addresstxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addresstxtActionPerformed(evt);
            }
        });
        jPanel41.add(addresstxt, java.awt.BorderLayout.PAGE_END);

        jLabel23.setText("Address");
        jPanel41.add(jLabel23, java.awt.BorderLayout.LINE_START);

        jPanel18.add(jPanel41, java.awt.BorderLayout.CENTER);

        jPanel14.add(jPanel18);

        jPanel19.setPreferredSize(new java.awt.Dimension(250, 49));
        jPanel19.setLayout(new java.awt.BorderLayout());

        jPanel17.setPreferredSize(new java.awt.Dimension(200, 50));
        jPanel17.setLayout(new java.awt.BorderLayout());

        jPanel21.setPreferredSize(new java.awt.Dimension(250, 49));
        jPanel21.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 3, 20));

        enter.setText("Enter");
        enter.setPreferredSize(new java.awt.Dimension(78, 23));
        enter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enterActionPerformed(evt);
            }
        });
        jPanel21.add(enter);

        jButton9.setText("Print");
        jButton9.setPreferredSize(new java.awt.Dimension(78, 23));
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        jPanel21.add(jButton9);

        enter1.setText("Refresh");
        enter1.setPreferredSize(new java.awt.Dimension(78, 23));
        enter1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enter1ActionPerformed(evt);
            }
        });
        jPanel21.add(enter1);

        jPanel17.add(jPanel21, java.awt.BorderLayout.SOUTH);

        jPanel19.add(jPanel17, java.awt.BorderLayout.CENTER);

        jPanel14.add(jPanel19);

        jPanel13.add(jPanel14, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 510, 180));

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("x");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 0, 20, 30));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("-");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 0, 20, 30));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 540, 460));

        setSize(new java.awt.Dimension(742, 488));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jtableAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jtableAncestorAdded
       
    }//GEN-LAST:event_jtableAncestorAdded

    private void jtableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jtableMouseClicked
       
    
    int row = jtable.getSelectedRow();
    int col = jtable.getSelectedColumn();

    Object cellValue = jtable.getValueAt(row, col);

    System.out.println("Selected Row: " + row);
    System.out.println("Selected Column: " + col);
    System.out.println("Cell Value: " + cellValue);
    


    }//GEN-LAST:event_jtableMouseClicked
    private void insertNewAttendanceRecord(Connection conn, String studentID, String status) throws SQLException {
    String sql = "INSERT INTO attendance (StudentID, Status) VALUES (?, ?)";
    try (PreparedStatement preparedStatement = conn.prepareStatement(sql)) {
        preparedStatement.setString(1, studentID);
        preparedStatement.setString(2, status);

        int rowsAffected = preparedStatement.executeUpdate();
        
        if (rowsAffected > 0) {
            System.out.println("Data inserted successfully");
        } else {
            JOptionPane.showMessageDialog(null, "Failed to insert data. "
                    + "Please check the values and try again.");
        }
    }
}

private void updateAttendanceRecord(Connection conn, String studentID, String status) throws SQLException {
    String sql = "UPDATE attendance SET Status = ? WHERE StudentID = ?";
    try (PreparedStatement preparedStatement = conn.prepareStatement(sql)) {
        preparedStatement.setString(1, status);
        preparedStatement.setString(2, studentID);

        int rowsAffected = preparedStatement.executeUpdate();

        if (rowsAffected > 0) {
            System.out.println("Data updated successfully");
        } else {
            JOptionPane.showMessageDialog(null, "Failed to update data. "
                    + "Please check the values and try again.");
        }
    }
}
    
    private boolean studentIDExists(Connection conn, String studentID) throws SQLException {
                    String query = "SELECT COUNT(*) FROM attendance att JOIN student st "
                            + "USING (studentID) WHERE st.StudentID = ?";
                    try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
                        preparedStatement.setString(1, studentID);
                        try (ResultSet resultSet = preparedStatement.executeQuery()) {
                            if (resultSet.next()) {
                                int count = resultSet.getInt(1);
                                return count > 0;
                            }
                        }
                    }
                    return false;
                }

    
    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
       
        
        Connection conn = null;

        try {
            
            
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/attendance?autoReconnect=true&useSSL=false","Joe Neil","1288121055");
            
        if (conn!=null){
            
            int option =
             JOptionPane.showConfirmDialog(null, "Are you sure you want to sign out?", "Warning"
                                    , JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION){
                System.exit(0);
            }
            
            
        } 
        }  catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Connection Failed");
        }
        
        
        
        
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
     
        this.setState(ICONIFIED);
    }//GEN-LAST:event_jLabel8MouseClicked

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        this.setVisible(false);
    }//GEN-LAST:event_jLabel5MouseClicked

    private void firstnametxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_firstnametxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_firstnametxtActionPerformed

    private void birthdaytxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_birthdaytxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_birthdaytxtActionPerformed

    private void lastnametxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lastnametxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lastnametxtActionPerformed

    private void courseidtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_courseidtxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_courseidtxtActionPerformed

    private void emailtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailtxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailtxtActionPerformed

    private void addresstxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addresstxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_addresstxtActionPerformed

    private void enterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enterActionPerformed
            Connection conn = null;
    
        String lname = lastnametxt.getText();
        String fname = firstnametxt.getText();
        String bday = birthdaytxt.getText();
        String courseid = courseidtxt.getText();
        String email = emailtxt.getText();
        String address = addresstxt.getText();
        
        
try {

            conn = DriverManager.getConnection ("jdbc:mysql://localhost:3306/attendance?autoReconnect=true&useSSL=false","Joe Neil","1288121055");

        String insertQuery = "INSERT INTO student (LastName, FirstName, Birthday, CourseID, Email, Address) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = conn.prepareStatement(insertQuery)) {
            preparedStatement.setString(1, lname);
            preparedStatement.setString(2, fname);
            preparedStatement.setString(3, bday);
            preparedStatement.setString(4, courseid);
            preparedStatement.setString(5, email);
            preparedStatement.setString(6, address);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Successfully added student");
            }
        } catch (SQLException e) {
            System.out.println("Failed to create account due to a connection error");
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
            }   catch (SQLException ex) {
                    Logger.getLogger(addnewstudent.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_enterActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton9ActionPerformed

    private void enter1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enter1ActionPerformed
               
      
        Connection conn =  null;
        
        try{
            conn = DriverManager.getConnection ("jdbc:mysql://localhost:3306/attendance?autoReconnect=true&useSSL=false","Joe Neil","1288121055");
           
            Statement st = conn.createStatement();
            
            String sql = ("Select "
                    + "st.StudentId, "
                    + "st.LastName, "
                    + "st.FirstName, "
                    + "st.Birthday, "
                    + "st.Address, "
                    + "st.Email, "
                    + "st.CourseID, "
                    + "att.Date "
                    + "FROM student st "
                    + "LEFT JOIN attendance att ON st.StudentID = att.StudentID "
                    + "LEFT JOIN course c ON st.CourseID = c.CourseID "
                    + "ORDER BY st.Birthday DESC");
            
             DefaultTableModel tatable = (DefaultTableModel) jtable.getModel();
             tatable.setRowCount(0);
            
            
            ResultSet rs = st.executeQuery(sql);
            
        while (rs.next()) {
                String studentId = String.valueOf(rs.getInt("st.StudentId"));
                String lastName = rs.getString("st.LastName");
                String firstName = rs.getString("st.FirstName");
                String bday = rs.getString("st.Birthday");
                String address = rs.getString("st.Address");
                String email = rs.getString("st.Email");
                String courseid = String.valueOf(rs.getInt("st.CourseID"));
                        

                String[] table = {studentId, lastName, firstName, bday, address, email, courseid};
   
                  tatable.addRow(table);
} 
            
            
            
            if(conn!=null)
            {
                System.out.println("connected to the database succesfully");
            }
        } catch (Exception e) {
                e.printStackTrace();
                System.out.println("You are not connected to the database");
}

    }//GEN-LAST:event_enter1ActionPerformed
    
    private void removepanel2() {
    
    getContentPane().remove(jPanel2);
    revalidate();
    repaint();
    }
    private void restorepanel2() {
    
    getContentPane().add(jPanel2);
    revalidate();
    repaint();
    }    

    
    public static void main(String args[]) {
        
        
    mainpage mp = new mainpage();
    mp.show();
       
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField addresstxt;
    private javax.swing.JTextField birthdaytxt;
    private javax.swing.JTextField courseidtxt;
    private javax.swing.JTextField emailtxt;
    private javax.swing.JButton enter;
    private javax.swing.JButton enter1;
    private javax.swing.JTextField firstnametxt;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel39;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel41;
    private javax.swing.JPanel jPanel42;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jtable;
    private javax.swing.JTextField lastnametxt;
    // End of variables declaration//GEN-END:variables
}
