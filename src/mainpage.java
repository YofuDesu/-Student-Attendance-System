import java.sql.*;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import java.util.Date;
import javax.swing.JOptionPane;
import java.awt.print.PrinterJob;
import java.awt.print.PrinterException;
import javax.swing.JTable;



public class mainpage extends javax.swing.JFrame {

  
    public mainpage() {     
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
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        bsit2b = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        bsit2a = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jButton4 = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jButton5 = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        jButton6 = new javax.swing.JButton();
        jPanel10 = new javax.swing.JPanel();
        jButton7 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        attable = new javax.swing.JTable();
        jPanel13 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jPanel24 = new javax.swing.JPanel();
        statustxt = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        studentidtxt = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(750, 450));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(800, 450));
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
        jLabel1.setText("Student");
        jPanel3.add(jLabel1);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel2.setText("Attendance");
        jPanel3.add(jLabel2);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel3.setText("System");
        jPanel3.add(jLabel3);

        jPanel1.add(jPanel3);

        jPanel4.setPreferredSize(new java.awt.Dimension(170, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Select Class");
        jLabel4.setPreferredSize(new java.awt.Dimension(73, 16));
        jPanel4.add(jLabel4);

        jPanel1.add(jPanel4);

        jPanel5.setPreferredSize(new java.awt.Dimension(200, 50));

        bsit2b.setText("BSIT 2 B");
        bsit2b.setPreferredSize(new java.awt.Dimension(140, 40));
        bsit2b.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bsit2bActionPerformed(evt);
            }
        });
        jPanel5.add(bsit2b);

        jPanel1.add(jPanel5);

        jPanel6.setPreferredSize(new java.awt.Dimension(200, 50));

        bsit2a.setText("BSIT 2 A");
        bsit2a.setPreferredSize(new java.awt.Dimension(140, 40));
        bsit2a.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bsit2aActionPerformed(evt);
            }
        });
        jPanel6.add(bsit2a);

        jPanel1.add(jPanel6);

        jPanel7.setPreferredSize(new java.awt.Dimension(200, 50));

        jButton4.setText("BSIT 3");
        jButton4.setPreferredSize(new java.awt.Dimension(140, 40));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel7.add(jButton4);

        jPanel1.add(jPanel7);

        jPanel8.setPreferredSize(new java.awt.Dimension(200, 50));

        jButton5.setText("BSIT 1");
        jButton5.setPreferredSize(new java.awt.Dimension(140, 40));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel8.add(jButton5);

        jPanel1.add(jPanel8);

        jPanel9.setPreferredSize(new java.awt.Dimension(200, 30));
        jPanel9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 2));

        jButton6.setBackground(new java.awt.Color(204, 204, 204));
        jButton6.setText("Login as Admin");
        jButton6.setPreferredSize(new java.awt.Dimension(140, 25));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel9.add(jButton6);

        jPanel1.add(jPanel9);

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

        attable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Last Name", "First Name", "Year", "Section", "Status", "Date"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        attable.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                attableAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        attable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                attableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(attable);
        if (attable.getColumnModel().getColumnCount() > 0) {
            attable.getColumnModel().getColumn(0).setPreferredWidth(20);
            attable.getColumnModel().getColumn(3).setPreferredWidth(15);
            attable.getColumnModel().getColumn(4).setPreferredWidth(15);
        }

        jPanel12.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, 510, 230));

        jPanel13.setLayout(new java.awt.BorderLayout());

        jPanel15.setPreferredSize(new java.awt.Dimension(250, 200));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/New folder/smcbilogo.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("-");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
                .addContainerGap(53, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(27, 27, 27)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel6)
                .addContainerGap(31, Short.MAX_VALUE))
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel13.add(jPanel15, java.awt.BorderLayout.EAST);

        jPanel14.setPreferredSize(new java.awt.Dimension(250, 200));
        jPanel14.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 0));

        jPanel16.setPreferredSize(new java.awt.Dimension(250, 49));
        jPanel16.setLayout(new java.awt.BorderLayout());
        jPanel14.add(jPanel16);

        jPanel17.setPreferredSize(new java.awt.Dimension(250, 49));

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 250, Short.MAX_VALUE)
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 49, Short.MAX_VALUE)
        );

        jPanel14.add(jPanel17);

        jPanel18.setPreferredSize(new java.awt.Dimension(250, 49));

        jPanel24.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel24.setLayout(new java.awt.BorderLayout());

        statustxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                statustxtActionPerformed(evt);
            }
        });
        jPanel24.add(statustxt, java.awt.BorderLayout.PAGE_END);

        jLabel12.setText("Status");
        jPanel24.add(jLabel12, java.awt.BorderLayout.LINE_START);

        jPanel25.setPreferredSize(new java.awt.Dimension(120, 40));

        jPanel21.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel21.setLayout(new java.awt.BorderLayout());

        studentidtxt.setMinimumSize(new java.awt.Dimension(40, 22));
        studentidtxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentidtxtActionPerformed(evt);
            }
        });
        jPanel21.add(studentidtxt, java.awt.BorderLayout.PAGE_END);

        jLabel7.setText("StudentID");
        jPanel21.add(jLabel7, java.awt.BorderLayout.LINE_START);

        javax.swing.GroupLayout jPanel25Layout = new javax.swing.GroupLayout(jPanel25);
        jPanel25.setLayout(jPanel25Layout);
        jPanel25Layout.setHorizontalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
            .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel25Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        jPanel25Layout.setVerticalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 49, Short.MAX_VALUE)
            .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel25Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel21, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 250, Short.MAX_VALUE)
            .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel18Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel25, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10)
                    .addComponent(jPanel24, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 49, Short.MAX_VALUE)
            .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel18Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel25, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jPanel24, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        jPanel14.add(jPanel18);

        jPanel19.setPreferredSize(new java.awt.Dimension(250, 49));
        jPanel19.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 32, 21));

        jButton1.setText("Enter");
        jButton1.setPreferredSize(new java.awt.Dimension(78, 23));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel19.add(jButton1);

        jButton8.setText("Print");
        jButton8.setPreferredSize(new java.awt.Dimension(78, 23));
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel19.add(jButton8);

        jPanel14.add(jPanel19);

        jPanel13.add(jPanel14, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 510, 200));

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("x");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 0, 20, 30));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 550, 450));

        setSize(new java.awt.Dimension(742, 488));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void statustxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_statustxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_statustxtActionPerformed

    private void bsit2bActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bsit2bActionPerformed
        
      
        Connection conn =  null;
        
        try{
            conn = DriverManager.getConnection ("jdbc:mysql://localhost:3306/attendance?autoReconnect=true&useSSL=false","Joe Neil","1288121055");
           
            Statement st = conn.createStatement();
            
            String sql = ("Select "
                    + "st.StudentId, "
                    + "st.LastName, "
                    + "st.FirstName, "
                    + "st.CollegeYear, "
                    + "st.Section, "
                    + "att.Status, "
                    + "att.Date "
                    + "FROM student st "
                    + "LEFT JOIN attendance att ON st.StudentID = att.StudentID "
                    + "LEFT JOIN course c ON st.CourseID = c.CourseID "
                    + "WHERE c.CourseID = '3'");
            
             DefaultTableModel tatable = (DefaultTableModel) attable.getModel();
             tatable.setRowCount(0);
            
            
            ResultSet rs = st.executeQuery(sql);
            
        while (rs.next()) {
                String studentId = String.valueOf(rs.getInt("st.StudentId"));
                String lastName = rs.getString("st.LastName");
                String firstName = rs.getString("st.FirstName");
                String collegeYear = String.valueOf(rs.getInt("st.CollegeYear"));
                String section = rs.getString("st.Section");
                String status = rs.getString("att.Status");
                Date date = rs.getDate("Date");
                
                String dateString = (date != null) ? date.toString() : "";

                String[] table = {studentId, lastName, firstName, collegeYear, section, status, dateString};
   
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
        
    }//GEN-LAST:event_bsit2bActionPerformed

    private void bsit2aActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bsit2aActionPerformed
                
        
            
                Connection conn =  null;
        
        try{
            conn = DriverManager.getConnection ("jdbc:mysql://localhost:3306/attendance?autoReconnect=true&useSSL=false","Joe Neil","1288121055");
           
            Statement st = conn.createStatement();
            
            String sql = ("Select "
                    + "st.StudentId, "
                    + "st.LastName, "
                    + "st.FirstName, "
                    + "st.CollegeYear, "
                    + "st.Section, "
                    + "att.Status, "
                    + "att.Date "
                    + "FROM student st "
                    + "LEFT JOIN attendance att ON st.StudentID = att.StudentID "
                    + "LEFT JOIN course c ON st.CourseID = c.CourseID "
                    + "WHERE st.Section = 'a'");
            
             DefaultTableModel tatable = (DefaultTableModel) attable.getModel();
             tatable.setRowCount(0);
            
            
            ResultSet rs = st.executeQuery(sql);
            
        while (rs.next()) {
                String studentId = String.valueOf(rs.getInt("st.StudentId"));
                String lastName = rs.getString("st.LastName");
                String firstName = rs.getString("st.FirstName");
                String collegeYear = String.valueOf(rs.getInt("st.CollegeYear"));
                String section = rs.getString("st.Section");
                String status = rs.getString("att.Status");
                Date date = rs.getDate("Date");
                
                String dateString = (date != null) ? date.toString() : "";

                String[] table = {studentId, lastName, firstName, collegeYear, section, status, dateString};
   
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

        
    }//GEN-LAST:event_bsit2aActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        
                Connection conn =  null;
        
        try{
            conn = DriverManager.getConnection ("jdbc:mysql://localhost:3306/attendance?autoReconnect=true&useSSL=false","Joe Neil","1288121055");
           
            Statement st = conn.createStatement();
            
            String sql = ("Select "
                    + "st.StudentId, "
                    + "st.LastName, "
                    + "st.FirstName, "
                    + "st.CollegeYear, "
                    + "st.Section, "
                    + "att.Status, "
                    + "att.Date "
                    + "FROM student st "
                    + "LEFT JOIN attendance att ON st.StudentID = att.StudentID "
                    + "LEFT JOIN course c ON st.CourseID = c.CourseID "
                    + "WHERE CollegeYear = '3'");
            
             DefaultTableModel tatable = (DefaultTableModel) attable.getModel();
             tatable.setRowCount(0);
            
            
            ResultSet rs = st.executeQuery(sql);
            
        while (rs.next()) {
                String studentId = String.valueOf(rs.getInt("st.StudentId"));
                String lastName = rs.getString("st.LastName");
                String firstName = rs.getString("st.FirstName");
                String collegeYear = String.valueOf(rs.getInt("st.CollegeYear"));
                String section = rs.getString("st.Section");
                String status = rs.getString("att.Status");
                Date date = rs.getDate("Date");
                
                String dateString = (date != null) ? date.toString() : "";

                String[] table = {studentId, lastName, firstName, collegeYear, section, status, dateString};
   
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

        
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        
        Connection conn =  null;
        
        try{
            conn = DriverManager.getConnection ("jdbc:mysql://localhost:3306/attendance?autoReconnect=true&useSSL=false","Joe Neil","1288121055");
           
            Statement st = conn.createStatement();
            
            String sql = ("Select "
                    + "st.StudentId, "
                    + "st.LastName, "
                    + "st.FirstName, "
                    + "st.CollegeYear, "
                    + "st.Section, "
                    + "att.Status, "
                    + "att.Date "
                    + "FROM student st "
                    + "LEFT JOIN attendance att ON st.StudentID = att.StudentID "
                    + "LEFT JOIN course c ON st.CourseID = c.CourseID "
                    + "WHERE st.CollegeYear = '1'");
            
             DefaultTableModel tatable = (DefaultTableModel) attable.getModel();
             tatable.setRowCount(0);
            
            
            ResultSet rs = st.executeQuery(sql);
            
        while (rs.next()) {
                String studentId = String.valueOf(rs.getInt("st.StudentId"));
                String lastName = rs.getString("st.LastName");
                String firstName = rs.getString("st.FirstName");
                String collegeYear = String.valueOf(rs.getInt("st.CollegeYear"));
                String section = rs.getString("st.Section");
                String status = rs.getString("att.Status");
                Date date = rs.getDate("Date");
                
                String dateString = (date != null) ? date.toString() : "";

                String[] table = {studentId, lastName, firstName, collegeYear, section, status, dateString};
   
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
        
        
    }//GEN-LAST:event_jButton5ActionPerformed

    private void attableAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_attableAncestorAdded
       
    }//GEN-LAST:event_attableAncestorAdded

    private void attableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_attableMouseClicked
       
    
    int row = attable.getSelectedRow();
    int col = attable.getSelectedColumn();

    Object cellValue = attable.getValueAt(row, col);

    System.out.println("Selected Row: " + row);
    System.out.println("Selected Column: " + col);
    System.out.println("Cell Value: " + cellValue);
    


    }//GEN-LAST:event_attableMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
                    Connection conn = null;

                    String id = studentidtxt.getText();
                    String Status = statustxt.getText();

                    try {
                        try {
                            Integer.parseInt(id);
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Please enter a StudentID");
                            return;
                        }

                        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/attendance?autoReconnect=true&useSSL=false",
                                "Joe Neil", "1288121055");

                        if (studentIDExists(conn, id)) {

                            int option = JOptionPane.showConfirmDialog(null, "The status of this "
                                    + "'" + id + "' already exists. Do you want to update the record?", "Warning"
                                    , JOptionPane.YES_NO_OPTION);
                            if (option == JOptionPane.YES_OPTION) {
                                updateAttendanceRecord(conn, id, Status);
                                System.out.println("Data updated successfully");
                            } else {
                                System.out.println("Update canceled by user");
                            }
                        } else {

                            insertNewAttendanceRecord(conn, id, Status);
                        }

                    } catch (SQLIntegrityConstraintViolationException ex) {

                        JOptionPane.showMessageDialog(null, "This ID '" +id+"'  does not exist in this SECTION");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        System.out.println("Connection to database failed");
                    } finally {
                        try {
                            if (conn != null) {
                                conn.close();
                            }
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                    }
    }//GEN-LAST:event_jButton1ActionPerformed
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

    
    private void studentidtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studentidtxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_studentidtxtActionPerformed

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

  
    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
       
        
        adminlogin admin1 = new adminlogin();
        admin1.show();
        
        

    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setPrintable(attable.getPrintable(
            JTable.PrintMode.NORMAL, null, null));
        if (job.printDialog()) {
            try {
                job.print();
            } catch (PrinterException ex) {
                ex.printStackTrace();
            }
        }
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked

        this.setState(ICONIFIED);
    }//GEN-LAST:event_jLabel8MouseClicked

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        this.setVisible(false);
    }//GEN-LAST:event_jLabel5MouseClicked
    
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
    private javax.swing.JTable attable;
    private javax.swing.JButton bsit2a;
    private javax.swing.JButton bsit2b;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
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
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField statustxt;
    private javax.swing.JTextField studentidtxt;
    // End of variables declaration//GEN-END:variables
}
