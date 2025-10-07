import javax.swing.SwingUtilities;
import java.lang.reflect.InvocationTargetException;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class login extends javax.swing.JFrame {
    public login() {
        initComponents();
        
    }
   @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPasswordField1 = new javax.swing.JPasswordField();
        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        panel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        loginadmin = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        ema = new javax.swing.JTextField();
        jPanel36 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        pasword = new javax.swing.JPasswordField();
        jPanel5 = new javax.swing.JPanel();
        remember = new javax.swing.JCheckBox();
        jLabel2 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        warning = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        loginbtton = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        signupbutton = new javax.swing.JButton();
        PANEL3 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel22 = new javax.swing.JPanel();
        jPanel23 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        usernametxt = new javax.swing.JTextField();
        jPanel35 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        warning1 = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        ema3 = new javax.swing.JTextField();
        jPanel26 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        emailtxt = new javax.swing.JTextField();
        jPanel34 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        warning2 = new javax.swing.JLabel();
        jPanel24 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        passwordtxt = new javax.swing.JPasswordField();
        jPanel33 = new javax.swing.JPanel();
        showpassword = new javax.swing.JCheckBox();
        warning3 = new javax.swing.JLabel();
        jPanel30 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        confpasswordtxt = new javax.swing.JPasswordField();
        jPanel31 = new javax.swing.JPanel();
        showconfpassword = new javax.swing.JCheckBox();
        jLabel18 = new javax.swing.JLabel();
        warning4 = new javax.swing.JLabel();
        jPanel27 = new javax.swing.JPanel();
        jPanel38 = new javax.swing.JPanel();
        warning5 = new javax.swing.JLabel();
        jPanel28 = new javax.swing.JPanel();
        jButton4 = new javax.swing.JButton();
        jPanel32 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jPanel29 = new javax.swing.JPanel();
        loginbtton2 = new javax.swing.JButton();

        jPasswordField1.setText("jPasswordField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridLayout(1, 0));

        jPanel2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 0));

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Sitka Display", 0, 20)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Student Attendance System");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 380, 230, 50));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/New folder/smcbilogo.png"))); // NOI18N
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 190, -1, -1));

        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/New folder/BACKGROUND.jpg"))); // NOI18N
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 560));

        jPanel2.add(jPanel1);

        getContentPane().add(jPanel2);

        panel1.setPreferredSize(new java.awt.Dimension(400, 0));

        jPanel4.setPreferredSize(new java.awt.Dimension(300, 105));

        jPanel14.setPreferredSize(new java.awt.Dimension(500, 20));
        jPanel14.setLayout(new java.awt.BorderLayout());

        jPanel15.setPreferredSize(new java.awt.Dimension(220, 100));
        jPanel14.add(jPanel15, java.awt.BorderLayout.LINE_START);

        jPanel9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, -10));
        jPanel14.add(jPanel9, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel14);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Welcome Back");
        jPanel4.add(jLabel1);

        panel1.add(jPanel4);

        jPanel3.setPreferredSize(new java.awt.Dimension(400, 40));

        loginadmin.setBackground(new java.awt.Color(204, 204, 204));
        loginadmin.setText("Login as an Admin");
        loginadmin.setPreferredSize(new java.awt.Dimension(250, 30));
        loginadmin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginadminActionPerformed(evt);
            }
        });
        jPanel3.add(loginadmin);

        panel1.add(jPanel3);

        jPanel6.setPreferredSize(new java.awt.Dimension(400, 160));
        jPanel6.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 4, 4));

        jPanel7.setPreferredSize(new java.awt.Dimension(250, 50));
        jPanel7.setLayout(new java.awt.BorderLayout(4, 4));

        jLabel3.setText("Email");
        jPanel7.add(jLabel3, java.awt.BorderLayout.PAGE_START);

        ema.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emaActionPerformed(evt);
            }
        });
        jPanel7.add(ema, java.awt.BorderLayout.CENTER);

        jPanel6.add(jPanel7);

        jPanel36.setPreferredSize(new java.awt.Dimension(250, 21));
        jPanel36.setLayout(new java.awt.BorderLayout());

        jLabel22.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jPanel36.add(jLabel22, java.awt.BorderLayout.EAST);

        jPanel6.add(jPanel36);

        jPanel11.setPreferredSize(new java.awt.Dimension(250, 50));
        jPanel11.setLayout(new java.awt.BorderLayout(4, 4));

        jLabel6.setText("Password");
        jPanel11.add(jLabel6, java.awt.BorderLayout.PAGE_START);

        pasword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paswordActionPerformed(evt);
            }
        });
        jPanel11.add(pasword, java.awt.BorderLayout.CENTER);

        jPanel6.add(jPanel11);

        jPanel5.setPreferredSize(new java.awt.Dimension(250, 21));
        jPanel5.setLayout(new java.awt.BorderLayout());

        remember.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        remember.setText("Show Password");
        remember.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rememberActionPerformed(evt);
            }
        });
        jPanel5.add(remember, java.awt.BorderLayout.WEST);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel2.setText("Forgot your password?");
        jPanel5.add(jLabel2, java.awt.BorderLayout.EAST);

        jPanel6.add(jPanel5);

        panel1.add(jPanel6);

        jPanel10.setPreferredSize(new java.awt.Dimension(400, 20));

        warning.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        warning.setForeground(new java.awt.Color(204, 0, 0));
        jPanel10.add(warning);

        panel1.add(jPanel10);

        jPanel12.setPreferredSize(new java.awt.Dimension(400, 40));

        loginbtton.setBackground(new java.awt.Color(0, 0, 255));
        loginbtton.setForeground(new java.awt.Color(255, 255, 255));
        loginbtton.setText("Login");
        loginbtton.setPreferredSize(new java.awt.Dimension(250, 30));
        loginbtton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginbttonActionPerformed(evt);
            }
        });
        jPanel12.add(loginbtton);

        panel1.add(jPanel12);

        jPanel8.setPreferredSize(new java.awt.Dimension(400, 40));

        signupbutton.setBackground(new java.awt.Color(255, 255, 51));
        signupbutton.setText("Sign up");
        signupbutton.setPreferredSize(new java.awt.Dimension(250, 30));
        signupbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signupbuttonActionPerformed(evt);
            }
        });
        jPanel8.add(signupbutton);

        panel1.add(jPanel8);

        getContentPane().add(panel1);

        PANEL3.setPreferredSize(new java.awt.Dimension(400, 0));

        jPanel13.setPreferredSize(new java.awt.Dimension(400, 55));
        jPanel13.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 2));

        jPanel16.setPreferredSize(new java.awt.Dimension(500, 20));
        jPanel16.setLayout(new java.awt.BorderLayout());

        jPanel17.setPreferredSize(new java.awt.Dimension(220, 100));
        jPanel16.add(jPanel17, java.awt.BorderLayout.LINE_START);

        jPanel18.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, -10));
        jPanel16.add(jPanel18, java.awt.BorderLayout.CENTER);

        jPanel13.add(jPanel16);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Create Account");
        jPanel13.add(jLabel4);

        PANEL3.add(jPanel13);

        jPanel22.setPreferredSize(new java.awt.Dimension(400, 320));
        jPanel22.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 4, 4));

        jPanel23.setPreferredSize(new java.awt.Dimension(250, 50));
        jPanel23.setLayout(new java.awt.BorderLayout(4, 4));

        jLabel12.setText("Username");
        jPanel23.add(jLabel12, java.awt.BorderLayout.PAGE_START);

        usernametxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usernametxtActionPerformed(evt);
            }
        });
        jPanel23.add(usernametxt, java.awt.BorderLayout.CENTER);

        jPanel22.add(jPanel23);

        jPanel35.setPreferredSize(new java.awt.Dimension(250, 21));
        jPanel35.setLayout(new java.awt.BorderLayout());

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jPanel35.add(jLabel21, java.awt.BorderLayout.EAST);

        warning1.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        warning1.setForeground(new java.awt.Color(204, 0, 0));
        jPanel35.add(warning1, java.awt.BorderLayout.EAST);

        jPanel22.add(jPanel35);

        jPanel25.setPreferredSize(new java.awt.Dimension(250, 50));
        jPanel25.setLayout(new java.awt.BorderLayout(4, 4));

        jLabel14.setText("Email");
        jPanel25.add(jLabel14, java.awt.BorderLayout.PAGE_START);

        ema3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ema3ActionPerformed(evt);
            }
        });
        jPanel25.add(ema3, java.awt.BorderLayout.CENTER);

        jPanel26.setPreferredSize(new java.awt.Dimension(250, 50));
        jPanel26.setLayout(new java.awt.BorderLayout(4, 4));

        jLabel15.setText("Email");
        jPanel26.add(jLabel15, java.awt.BorderLayout.PAGE_START);

        emailtxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailtxtActionPerformed(evt);
            }
        });
        jPanel26.add(emailtxt, java.awt.BorderLayout.CENTER);

        jPanel25.add(jPanel26, java.awt.BorderLayout.PAGE_END);

        jPanel22.add(jPanel25);

        jPanel34.setPreferredSize(new java.awt.Dimension(250, 21));
        jPanel34.setLayout(new java.awt.BorderLayout());

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jPanel34.add(jLabel20, java.awt.BorderLayout.EAST);

        warning2.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        warning2.setForeground(new java.awt.Color(204, 0, 0));
        jPanel34.add(warning2, java.awt.BorderLayout.EAST);

        jPanel22.add(jPanel34);

        jPanel24.setPreferredSize(new java.awt.Dimension(250, 50));
        jPanel24.setLayout(new java.awt.BorderLayout(4, 4));

        jLabel13.setText("Password");
        jPanel24.add(jLabel13, java.awt.BorderLayout.PAGE_START);
        jPanel24.add(passwordtxt, java.awt.BorderLayout.CENTER);

        jPanel22.add(jPanel24);

        jPanel33.setPreferredSize(new java.awt.Dimension(250, 21));
        jPanel33.setLayout(new java.awt.BorderLayout());

        showpassword.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        showpassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpasswordActionPerformed(evt);
            }
        });
        jPanel33.add(showpassword, java.awt.BorderLayout.WEST);

        warning3.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        warning3.setForeground(new java.awt.Color(204, 0, 0));
        jPanel33.add(warning3, java.awt.BorderLayout.EAST);

        jPanel22.add(jPanel33);

        jPanel30.setPreferredSize(new java.awt.Dimension(250, 50));
        jPanel30.setLayout(new java.awt.BorderLayout(4, 4));

        jLabel16.setText("Confirm Password");
        jPanel30.add(jLabel16, java.awt.BorderLayout.PAGE_START);

        confpasswordtxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                confpasswordtxtActionPerformed(evt);
            }
        });
        jPanel30.add(confpasswordtxt, java.awt.BorderLayout.CENTER);

        jPanel22.add(jPanel30);

        jPanel31.setPreferredSize(new java.awt.Dimension(250, 21));
        jPanel31.setLayout(new java.awt.BorderLayout());

        showconfpassword.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        showconfpassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showconfpasswordActionPerformed(evt);
            }
        });
        jPanel31.add(showconfpassword, java.awt.BorderLayout.WEST);

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jPanel31.add(jLabel18, java.awt.BorderLayout.EAST);

        warning4.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        warning4.setForeground(new java.awt.Color(204, 0, 0));
        jPanel31.add(warning4, java.awt.BorderLayout.EAST);

        jPanel22.add(jPanel31);

        PANEL3.add(jPanel22);

        jPanel27.setPreferredSize(new java.awt.Dimension(400, 105));
        jPanel27.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, -5));

        jPanel38.setPreferredSize(new java.awt.Dimension(400, 20));
        jPanel38.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 1));

        warning5.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        warning5.setForeground(new java.awt.Color(204, 0, 0));
        jPanel38.add(warning5);

        jPanel27.add(jPanel38);

        jPanel28.setPreferredSize(new java.awt.Dimension(400, 40));

        jButton4.setBackground(new java.awt.Color(255, 255, 51));
        jButton4.setText("Sign up");
        jButton4.setPreferredSize(new java.awt.Dimension(250, 30));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel28.add(jButton4);

        jPanel27.add(jPanel28);

        jPanel32.setPreferredSize(new java.awt.Dimension(400, 20));
        jPanel32.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 2));

        jLabel17.setText("Or");
        jPanel32.add(jLabel17);

        jPanel27.add(jPanel32);

        jPanel29.setPreferredSize(new java.awt.Dimension(400, 40));

        loginbtton2.setBackground(new java.awt.Color(0, 0, 255));
        loginbtton2.setForeground(new java.awt.Color(255, 255, 255));
        loginbtton2.setText("Login using an existing account");
        loginbtton2.setPreferredSize(new java.awt.Dimension(250, 30));
        loginbtton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginbtton2ActionPerformed(evt);
            }
        });
        jPanel29.add(loginbtton2);

        jPanel27.add(jPanel29);

        PANEL3.add(jPanel27);

        getContentPane().add(PANEL3);

        setSize(new java.awt.Dimension(750, 573));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void emaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emaActionPerformed

    }//GEN-LAST:event_emaActionPerformed

    private void loginadminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginadminActionPerformed
        
        adminlogin admin = new adminlogin();
        admin.show();
        
        
    }//GEN-LAST:event_loginadminActionPerformed

    private void loginbttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginbttonActionPerformed
        Connection conn = null;
        
        try{
            conn = DriverManager.getConnection ("jdbc:mysql://localhost:3306/attendance?useSSL=false","Joe Neil","1288121055");
            
          String user = ema.getText();
          String pass = pasword.getText();
          
          Statement state = conn.createStatement();
          ResultSet rs = state.executeQuery("select * from users where email='"+user+"' and password='"+pass+"'");
        
      
        if(rs.next()){
                dispose ();
                mainpage mp= new mainpage();
                mp.show();
            }else {
                warning.setText("Incorrect Credentials");
                ema.setText("");
                pasword.setText("");
            }
            conn.close();
            
        }catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }
        
        
    }//GEN-LAST:event_loginbttonActionPerformed

    private void rememberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rememberActionPerformed
            if(remember.isSelected()){
            pasword.setEchoChar((char)0);
        }else {
            pasword.setEchoChar('*');
        }        
    }//GEN-LAST:event_rememberActionPerformed

    private void restorepanel1() {
   
    getContentPane().add(panel1);
    revalidate();
    repaint();
}
    private void restorePANEL3() {
   
    getContentPane().add(PANEL3);
    revalidate();
    repaint();  
}
    
    private void removePANEL3(){
        getContentPane().remove(PANEL3);
        revalidate();
        repaint();
    }
    
    private void removepanel1(){
        getContentPane().remove(panel1);
        revalidate();
        repaint();
    }
    
    private void signupbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signupbuttonActionPerformed
    removepanel1();
    restorePANEL3();  
    }//GEN-LAST:event_signupbuttonActionPerformed

    private void usernametxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernametxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_usernametxtActionPerformed

    private void ema3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ema3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ema3ActionPerformed

    private void emailtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailtxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailtxtActionPerformed
    private boolean usernameExists(Connection conn, String username, String email) throws SQLException {
                    String query = "SELECT COUNT(*) FROM users WHERE username = ? OR email = ?";
                    try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
                        preparedStatement.setString(1, username);
                        preparedStatement.setString(2, email);
                        try (ResultSet resultSet = preparedStatement.executeQuery()) {
                            if (resultSet.next()) {
                                int count = resultSet.getInt(1);
                                return count > 0;
                            }
                        }
                    }
                    return false;
                }
            
     private boolean passwordMatch(char[] password, char[] confirmPassword) {
        return new String(password).equals(new String(confirmPassword));
    }
     
    
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        
        warning1.setText("");
        warning2.setText("");
        warning3.setText("");
        warning4.setText("");
        warning5.setText("");
    Connection conn = null;
    try {
        String username = usernametxt.getText();
        String email = emailtxt.getText();
        
        char[] password = passwordtxt.getPassword();
        char[] confirmPassword = confpasswordtxt.getPassword();
        
            if (username.isEmpty()&&username.isBlank()&&email.isEmpty()&&email.isBlank()&&password.length == 0&&confirmPassword.length == 0){
            warning5.setText("Fill the sign up first");
            return;
            
        }


            conn = DriverManager.getConnection ("jdbc:mysql://localhost:3306/attendance?autoReconnect=true&useSSL=false","Joe Neil","1288121055");

        try {
            if (username.isEmpty()||username.isBlank()) {
                warning1.setText("Please enter a username");
                return;
            }
            if (email.isEmpty()||email.isBlank()) {
                warning2.setText("Please enter an email");
                return;
            }
            
            EmailValidator evalidator = new EmailValidator();
            evalidator.validateEmail(email);

            if (!evalidator.getIsValidEmail()){
                warning2.setText("Invalid email address");
                return;
            }
            
            

        if (password.length == 0){
            
            warning3.setText("Please enter a password");
            return;
        }
        if (confirmPassword.length == 0){
            
            warning4.setText("Fill in the confirm password");
            return;
        }if (password.length <= 9){
            warning3.setText("Password too short");
            return;
        }
        if (!passwordMatch(password, confirmPassword)) {
            
            warning5.setText("Password do not match");
            passwordtxt.setText("");
            confpasswordtxt.setText("");
            return; 
        }
            if (usernameExists(conn, username, email)) {
                warning5.setText("Either username or email already exists");
                return;
            } else {
                String insertQuery = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";
                try (PreparedStatement preparedStatement = conn.prepareStatement(insertQuery)) {
                    preparedStatement.setString(1, username);
                    preparedStatement.setString(2, email);
                    preparedStatement.setString(3, new String(password)); 

                    int rowsAffected = preparedStatement.executeUpdate();
                    
                    if (rowsAffected > 0) {
                        
                       
                        
                        JOptionPane.showMessageDialog(null,"Successfully created account");
                        
                        
                    int option =
             JOptionPane.showConfirmDialog(null, "Continue without reconfirming account ?", "Information"
                                    , JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION){
                        dispose();
                        mainpage mp = new mainpage();
                        mp.show();
            }
            
            if (option == JOptionPane.NO_OPTION){
                        removePANEL3();
                        restorepanel1();
            }


                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error during database operation");
            e.printStackTrace();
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

    }//GEN-LAST:event_jButton4ActionPerformed
    
    private void loginbtton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginbtton2ActionPerformed
        removePANEL3();
        restorepanel1();
    }//GEN-LAST:event_loginbtton2ActionPerformed

    private void showconfpasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showconfpasswordActionPerformed
        if (showconfpassword.isSelected()){
            confpasswordtxt.setEchoChar((char)0);
        }else {
            confpasswordtxt.setEchoChar('*');
        }
    }//GEN-LAST:event_showconfpasswordActionPerformed

    private void showpasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpasswordActionPerformed
                 if(showpassword.isSelected()){
            passwordtxt.setEchoChar((char)0);
        }else {
            passwordtxt.setEchoChar('*');
        }       
    }//GEN-LAST:event_showpasswordActionPerformed

    private void confpasswordtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confpasswordtxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_confpasswordtxtActionPerformed

    private void paswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_paswordActionPerformed
 public static void main(String args[]) {
    try {
        SwingUtilities.invokeAndWait(() -> {
            login log = new login();
            log.show();
            log.removePANEL3();
        });
    } catch (InterruptedException | InvocationTargetException ex) {
    }
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PANEL3;
    private javax.swing.JPasswordField confpasswordtxt;
    private javax.swing.JTextField ema;
    private javax.swing.JTextField ema3;
    private javax.swing.JTextField emailtxt;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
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
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel33;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel38;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JButton loginadmin;
    private javax.swing.JButton loginbtton;
    private javax.swing.JButton loginbtton2;
    private javax.swing.JPanel panel1;
    private javax.swing.JPasswordField passwordtxt;
    private javax.swing.JPasswordField pasword;
    private javax.swing.JCheckBox remember;
    private javax.swing.JCheckBox showconfpassword;
    private javax.swing.JCheckBox showpassword;
    private javax.swing.JButton signupbutton;
    private javax.swing.JTextField usernametxt;
    private javax.swing.JLabel warning;
    private javax.swing.JLabel warning1;
    private javax.swing.JLabel warning2;
    private javax.swing.JLabel warning3;
    private javax.swing.JLabel warning4;
    private javax.swing.JLabel warning5;
    // End of variables declaration//GEN-END:variables
}
