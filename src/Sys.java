import java.awt.*;  

import javax.swing.*;  

import javax.swing.border.*;  

import javax.swing.text.SimpleAttributeSet;  

import javax.swing.text.MutableAttributeSet; 

import javax.swing.text.StyleConstants;  

import javax.swing.text.StyledDocument;  

import java.awt.event.*;  

import java.awt.geom.Path2D; import java.io.*;  

import java.text.SimpleDateFormat;  

import java.util.Date; import java.awt.event.*; 

public class Sys extends JFrame { 

private UserAccount doctorSelectedUser = null;  

private UserAccount doctorSelectedUser2 = null;  

private UserAccount doctorSelectedUser3 = null;  

private UserAccount doctorSelectedUser4 = null; 

private JButton confirmappt; 
private JButton confirmappt2; 
private JButton confirmappt3; 
private JButton confirmappt4; 
JButton readReasonDoctorBtn; 
JButton readReasonDoctorBtn2; 
JButton readReasonDoctorBtn3; 
JButton readReasonDoctorBtn4; 
 
private static final long serialVersionUID = 1L; 
private CardLayout cardLayout; 
private JPanel mainPanel; 
private JPanel contentPane; 
private JPanel dashboardPanel; 
private JPanel doctorPanel;  
private JPanel patientPanel; 
private JPanel CreateAcc; 
private JPanel userPanel; 
private JPanel appointmentPanel; 
private JLabel userLabel; 
private JLabel doctorNameLabel; 
private JLabel patientTotalAppt;  
private JLabel doctorNextPatient2, DoctorNextMobile2, DoctorNextStatus2; 
private JLabel doctorNextPatient3, DoctorNextMobile3, DoctorNextStatus3; 
private JLabel doctorNextPatient4, DoctorNextMobile4, DoctorNextStatus4; 
private JLabel doctorNextAppt; 
private JLabel doctorNextTime; 
private JLabel doctorNextType; 
private JLabel doctorNextPatient; 
private JLabel DoctorNextMobile; 
private JLabel DoctorNextStatus; 
private JPanel adminDashboard;  
private JLabel apptDoctor; 
private JLabel apptType; 
private JLabel apptDate; 
private JLabel apptTime; 
private JLabel apptStatus; 
private String currentDoctorName = ""; 
private String storedReason = ""; 
private JLabel apptDoctor2; 
private JLabel apptType2; 
private JLabel apptDate2; 
private JLabel apptTime2; 
private JLabel apptStatus2;  
private String storedReason2 = "";    
private JLabel apptDoctor3; 
private JLabel apptType3; 
private JLabel apptDate3; 
private JLabel apptTime3; 
private JLabel apptStatus3;  
private String storedReason3 = "";    
private JLabel apptDoctor4; 
private JLabel apptType4; 
private JLabel apptDate4; 
private JLabel apptTime4; 
private JLabel apptStatus4;    
private String storedReason4 = "";  
 
 
private java.util.List<UserAccount> accounts = new java.util.ArrayList<>(); 
private UserAccount loggedInUser = null;  
private final JButton Doctor_login = new JButton(); 
private final JButton Admin_login = new JButton(); 
private final JButton createacc = new JButton(); 
 
public static void main(String[] args) { 
    EventQueue.invokeLater(() -> { 
        try { 
            Sys frame = new Sys(); 
            frame.setVisible(true); 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    }); 
} 
 
public Sys() { 
    setResizable(false); 
 
    cardLayout = new CardLayout(); 
    mainPanel = new JPanel(cardLayout); 
    setContentPane(mainPanel); 
 
    setExtendedState(JFrame.MAXIMIZED_BOTH); 
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 

    // Initialize database and load existing accounts
    DBHelper.init();
    try {
        java.util.List<UserAccount> loaded = DBHelper.loadAccounts();
        if (loaded != null) accounts.addAll(loaded);
    } catch (Exception ex) { System.err.println("Failed to load accounts from DB: " + ex); }

    
    
    // FIRST PANEL (home) 
    contentPane = new JPanel(); 
    contentPane.setLayout(null); 
    mainPanel.add(contentPane, "home"); 
 
    JLabel lblNewLabel = new JLabel(""); 
    lblNewLabel.setIcon(new ImageIcon("BG1.png")); 
    lblNewLabel.setBounds(0, -91, 1393, 889); 
 
    ImageIcon bookIcon = new ImageIcon("C:\\Users\\Ryan Gosling\\Downloads\\"); 
     
    
    
     
    JButton btnNewButton = new JButton(); 
    btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 11)); 
    
    btnNewButton.setBounds(80, 506, 349, 72); 
     
    btnNewButton.setOpaque(false);  
    btnNewButton.setContentAreaFilled(false); 
    btnNewButton.setFocusPainted(false); 
    btnNewButton.setBorder(new CapsuleBorder(new Color(0, 51, 102)));       
    btnNewButton.setBorderPainted(false); 
     
     
     
    // Add hover effect 
    btnNewButton.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            btnNewButton.setBorderPainted(true);  
        } 
         
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            btnNewButton.setBorderPainted(false);  
        } 
    }); 
     
    contentPane.add(btnNewButton); 
    contentPane.add(lblNewLabel); 
     
     
 
 
    // SECOND PANEL (dashboard)  
    dashboardPanel = new JPanel() { 
        private Image bg = new ImageIcon("BG(2).png").getImage(); 
        @Override 
        protected void paintComponent(Graphics g) { 
            super.paintComponent(g); 
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
        } 
    }; 
    dashboardPanel.setLayout(null); 
    mainPanel.add(dashboardPanel, "dashboard"); 
 
// Email field 
    JTextField emailField = new JTextField("Email/Username");  
    emailField.setFont(new Font("Times New Roman", Font.BOLD, 16)); 
    emailField.setForeground(Color.GRAY); 
    emailField.setBounds(182, 367, 302, 36); 
    //emailField.setBorder(new MatteBorder(0, 0, 2, 0, Color.BLACK)); 
    emailField.setToolTipText("Enter your email or username"); 
 
    // Email placeholder behavior 
    emailField.addFocusListener(new java.awt.event.FocusAdapter() { 
        @Override 
        public void focusGained(java.awt.event.FocusEvent e) { 
            if (emailField.getText().equals("Email/Username")) { 
                emailField.setText(""); 
                emailField.setForeground(Color.BLACK); 
            } 
        } 
 
        @Override 
        public void focusLost(java.awt.event.FocusEvent e) { 
            if (emailField.getText().isEmpty()) { 
                emailField.setForeground(Color.GRAY); 
                emailField.setText("Email/Username"); 
            } 
        } 
    }); 
    dashboardPanel.add(emailField); 
 
 
    // Password field 
    JPasswordField passwordField = new JPasswordField("Password");  
    passwordField.setFont(new Font("Times New Roman", Font.BOLD, 16)); 
    passwordField.setForeground(Color.GRAY); 
    passwordField.setBounds(182, 435, 302, 36); 
    passwordField.setToolTipText("Enter your password"); 
 
    
    passwordField.setEchoChar((char) 0); 
 
    // Password placeholder behavior 
    passwordField.addFocusListener(new java.awt.event.FocusAdapter() { 
        @Override 
        public void focusGained(java.awt.event.FocusEvent e) { 
            String passText = new String(passwordField.getPassword()); 
            if (passText.equals("Password")) { 
                passwordField.setText(""); 
                passwordField.setForeground(Color.BLACK); 
                passwordField.setEchoChar('•');  
            } 
        } 
 
        @Override 
        public void focusLost(java.awt.event.FocusEvent e) { 
            String passText = new String(passwordField.getPassword()); 
            if (passText.isEmpty()) { 
                passwordField.setForeground(Color.GRAY); 
                passwordField.setText("Password"); 
                passwordField.setEchoChar((char) 0);  
            } 
        } 
    }); 
    
 
     
   dashboardPanel.add(passwordField); 
 
    
// 🔹 ADDED: Show/Hide Password Checkbox 
   JCheckBox showPassword = new JCheckBox("Show Password"); 
   showPassword.setFont(new Font("SansSerif", Font.PLAIN, 12)); 
   showPassword.setOpaque(false); 
   showPassword.setBounds(182, 475, 150, 20); 
   showPassword.setFocusable(false); 
   dashboardPanel.add(showPassword); 
 
   // 🔹 ADDED: Toggle visibility behavior 
   showPassword.addActionListener(e -> { 
       if (showPassword.isSelected()) { 
           passwordField.setEchoChar((char) 0);  
       } else { 
           String passText = new String(passwordField.getPassword()); 
           if (!passText.equals("Password")) { 
               passwordField.setEchoChar('•'); 
           } 
       } 
   }); 
    
    
    // Login button 
    JButton loginButton = new JButton(); 
    loginButton.setFont(new Font("SansSerif", Font.BOLD, 16)); 
    loginButton.setBackground(new Color(0, 102, 204)); 
    loginButton.setForeground(Color.WHITE); 
    loginButton.setBounds(182, 513, 302, 36); 
    loginButton.setOpaque(false);  
    loginButton.setFocusPainted(false); 
     
    loginButton.setBorder(javax.swing.BorderFactory.createLineBorder(Color.BLUE, 2)); 
 
    // Add hover effect 
    loginButton.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent evt) { 
            loginButton.setBorderPainted(true);  
        } 
 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent evt) { 
            loginButton.setBorderPainted(false);  
        } 
    }); 
        
   dashboardPanel.add(loginButton); 
    
   loginButton.addActionListener(e -> { 
        String enteredEmail = emailField.getText().trim(); 
        String username = enteredEmail.split("@")[0]; 
         
        String enteredPassword = new String(passwordField.getPassword()).trim(); 
 
         
        if (enteredEmail.isEmpty() || enteredPassword.isEmpty() || 
            enteredEmail.equals("Email/Username") || enteredPassword.equals("Password")) { 
            JOptionPane.showMessageDialog(dashboardPanel, 
                    "Please fill in both fields!", 
                    "Error", JOptionPane.ERROR_MESSAGE); 
             
            return; 
        } 
 
         
        loggedInUser = null; 
         
        for (UserAccount acc : accounts) { 
            if (acc.email.equals(enteredEmail) && DBHelper.verifyPassword(acc, enteredPassword)) { 
                loggedInUser = acc; 
                 
                break; 
            } 
        } 
 
        boolean emailExists = accounts.stream().anyMatch(a -> a.email.equals(enteredEmail)); 
        if (!emailExists) { 
            JOptionPane.showMessageDialog(dashboardPanel, 
                    "No account found.\nPlease create an account first.", 
                    "Account Not Found", JOptionPane.WARNING_MESSAGE); 
            return; 
        } 
         
        if (loggedInUser != null) { 
            userLabel.setText(username + "!"); 
 
            // LOAD this user’s appointment 
            apptDoctor.setText(" " + loggedInUser.doctor); 
            apptType.setText(" " + loggedInUser.type); 
            apptDate.setText("          " + loggedInUser.date); 
            apptStatus.setText(loggedInUser.status); 
            storedReason = loggedInUser.reason; 
 
            if ("Pending".equals(loggedInUser.status)) { 
                apptStatus.setIcon(new ImageIcon("pending_icon1.png")); 
                apptStatus.setText("Pending"); 
            } 
            else if ("Approved".equals(loggedInUser.status)) { 
                apptStatus.setIcon(new ImageIcon("check_icon1.png")); 
                apptStatus.setText("Approved"); 
            } 
            else if ("Declined".equals(loggedInUser.status)) { 
                apptStatus.setIcon(new ImageIcon("exist_icon1.png")); 
                apptStatus.setText("Declined"); 
            } 
             
             
            cardLayout.show(mainPanel, "user"); 
            if ("Pending".equals(loggedInUser.status)) { 
                apptStatus.setIcon(new ImageIcon("pending_icon1.png")); 
            } else { 
               
            } 
        } else { 
            JOptionPane.showMessageDialog(dashboardPanel, 
                    "Invalid! \nWrong email or password!", 
                    "Error", JOptionPane.ERROR_MESSAGE); 
        } 
 
 
        });  
 
 
         
        dashboardPanel.add(Doctor_login); 
        dashboardPanel.add(Admin_login); 
        dashboardPanel.add(createacc); 
    
   //create account 
   createacc.addActionListener(new ActionListener() { 
        @Override 
        public void actionPerformed(ActionEvent e) { 
            cardLayout.show(mainPanel, "account"); 
        } 
    }); 
   createacc.setBounds(390, 581, 76, 19); 
   createacc.setBorder(new MatteBorder(0, 0, 2, 0, Color.BLACK)); 
   createacc.setOpaque(false); 
   createacc.setContentAreaFilled(false); 
   createacc.setFocusPainted(false); 
   createacc.setBorderPainted(false); 
    
   // Add hover effect 
   createacc.addMouseListener(new java.awt.event.MouseAdapter() { 
       @Override 
       public void mouseEntered(java.awt.event.MouseEvent e) { 
           createacc.setBorderPainted(true);  
       } 
        
       @Override 
       public void mouseExited(java.awt.event.MouseEvent e) { 
           createacc.setBorderPainted(false);  
       } 
   }); 
    
    
   //Admin Login 
   Admin_login.setFont(new Font("Tahoma", Font.PLAIN, 11)); 
   createacc.addActionListener(new ActionListener() { 
       public void actionPerformed(ActionEvent e) { 
           
       } 
   }); 
    
   
   Doctor_login.setBounds(212, 631, 103, 19); 
   Doctor_login.setBorder(new MatteBorder(0, 0, 2, 0, Color.BLACK)); 
   Doctor_login.setOpaque(false); 
   Doctor_login.setContentAreaFilled(false); 
   Doctor_login.setFocusPainted(false); 
   Doctor_login.setBorderPainted(false); 
    
    
   // Add hover effect 
   Doctor_login.addMouseListener(new java.awt.event.MouseAdapter() { 
       @Override 
       public void mouseEntered(java.awt.event.MouseEvent e) { 
           Doctor_login.setBorderPainted(true);  
       } 
        
       @Override 
       public void mouseExited(java.awt.event.MouseEvent e) { 
           Doctor_login.setBorderPainted(false);  
       } 
        
        
   }); 
   Admin_login.setFont(new Font("Tahoma", Font.PLAIN, 11)); 
    
    
   //Admin Login 
   Admin_login.addActionListener(new ActionListener() { 
       public void actionPerformed(ActionEvent e) { 
           
       } 
   }); 
   Admin_login.setBounds(350, 631, 103, 19); 
   Admin_login.setBorder(new MatteBorder(0, 0, 2, 0, Color.BLACK)); 
   Admin_login.setOpaque(false); 
   Admin_login.setContentAreaFilled(false); 
   Admin_login.setFocusPainted(false); 
   Admin_login.setBorderPainted(false); 
    
   //Backbutton1 
   Color arrowGray = new Color(120, 120, 120); 
    
   JButton back1 = new JButton(); 
   back1.setBounds(53, 321, 56, 52); 
   back1.setContentAreaFilled(false); 
   back1.setFocusPainted(false); 
   back1.setOpaque(false); 
   back1.setBorder(new CircleBorder(arrowGray)); 
   back1.setBorderPainted(true); 
   SmoothBackArrow normalArrow = new SmoothBackArrow(arrowGray); 
   SmoothBackArrow hoverArrow  = new SmoothBackArrow(Color.BLACK);   
 
   back1.setIcon(normalArrow); 
    
   back1.addMouseListener(new MouseAdapter() { 
 
        @Override 
        public void mouseEntered(MouseEvent e) { 
            back1.setBorder(new CircleBorder(Color.BLACK)); 
            back1.setBorderPainted(true); 
 
            back1.setIcon(hoverArrow);   
            back1.repaint(); 
        } 
 
        @Override 
        public void mouseExited(MouseEvent e) { 
            back1.setBorderPainted(false); 
 
            back1.setIcon(normalArrow);  
            back1.repaint(); 
        } 
    }); 
 
   // Show circle border only when hovered 
   back1.addMouseListener(new java.awt.event.MouseAdapter() { 
       @Override 
       public void mouseEntered(java.awt.event.MouseEvent e) { 
           back1.setBorder(new CircleBorder(Color.BLACK)); 
           back1.setBorderPainted(true); 
           back1.repaint(); 
       } 
 
       @Override 
       public void mouseExited(java.awt.event.MouseEvent e) { 
           back1.setBorder(new CircleBorder(arrowGray)); 
           back1.setBorderPainted(true);  
           back1.repaint(); 
       } 
   }); 
 
   back1.addActionListener(e -> cardLayout.show(mainPanel, "home")); 
   dashboardPanel.add(back1); 
    
    
   // Add hover effect 
   Admin_login.addMouseListener(new java.awt.event.MouseAdapter() { 
       @Override 
       public void mouseEntered(java.awt.event.MouseEvent e) { 
           Admin_login.setBorderPainted(true);  
       } 
        
       @Override 
       public void mouseExited(java.awt.event.MouseEvent e) { 
           Admin_login.setBorderPainted(false);  
       } 
   }); 
    
    
 
    // Switch to dashboard 
    btnNewButton.addActionListener(e -> cardLayout.show(mainPanel, "dashboard")); 
     
     
    //Create Account 
    CreateAcc = new JPanel() { 
        private Image bg = new ImageIcon("BG(3).png").getImage(); 
        @Override 
        protected void paintComponent(Graphics g) { 
            super.paintComponent(g); 
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
        } 
    }; 
    CreateAcc.setLayout(null); 
    JLabel createAcc = new JLabel(); 
    createAcc.setFont(new Font("SansSerif", Font.BOLD, 26)); 
    createAcc.setBounds(100, 100, 400, 50); 
    CreateAcc.add(createAcc); 
 
     
 
// Email Field 
JTextField regEmailField = new JTextField(); 
regEmailField.setFont(new Font("Times New Roman", Font.BOLD, 17)); 
regEmailField.setForeground(Color.BLACK); 
regEmailField.setBounds(240, 332, 376, 40); 
regEmailField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
regEmailField.setOpaque(false); 
regEmailField.setBorder(BorderFactory.createCompoundBorder( 
            BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY), 
            BorderFactory.createEmptyBorder(15, 120, 0, 0) 
        )); 
 
  

// Add hover effect
regEmailField.addMouseListener(new java.awt.event.MouseAdapter() { 
	@Override public void mouseEntered(java.awt.event.MouseEvent e) { 
		regEmailField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.BLACK)); 
		regEmailField.setOpaque(false); 
		regEmailField.setBorder(BorderFactory.createCompoundBorder( BorderFactory.createMatteBorder(0, 0, 3, 0, Color.BLACK), 
				BorderFactory.createEmptyBorder(15, 120, 0, 0) )); } 

    @Override 
     public void mouseExited(java.awt.event.MouseEvent e) { 
         regEmailField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
         regEmailField.setOpaque(false); 
         regEmailField.setBorder(BorderFactory.createCompoundBorder( 
                    BorderFactory.createMatteBorder(0, 0, 3, 0, Color.GRAY), 
                    BorderFactory.createEmptyBorder(15, 120, 0, 0) 
                )); 
     } 
}); 
 
CreateAcc.add(regEmailField); 
 
 
// Mobile Number Field 
JTextField regMobileField = new JTextField(); 
regMobileField.setFont(new Font("Times New Roman", Font.BOLD, 17)); 
regMobileField.setForeground(Color.BLACK); 
regMobileField.setBounds(240, 400, 376, 40); 
regMobileField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
regMobileField.setOpaque(false); 
regMobileField.setBorder(BorderFactory.createCompoundBorder( 
            BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY), 
            BorderFactory.createEmptyBorder(15, 130, 0, 0) 
        )); 
  

// Add hover effect 
regMobileField.addMouseListener(new java.awt.event.MouseAdapter() { 
	@Override 
	public void mouseEntered(java.awt.event.MouseEvent e) { 
		regMobileField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.BLACK)); 
		regMobileField.setOpaque(false); regMobileField.setBorder(BorderFactory.createCompoundBorder( BorderFactory.createMatteBorder(0, 0, 3, 0, Color.BLACK), 
				BorderFactory.createEmptyBorder(15, 130, 0, 0) )); } 

    @Override 
     public void mouseExited(java.awt.event.MouseEvent e) { 
         regMobileField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
         regMobileField.setOpaque(false); 
         regMobileField.setBorder(BorderFactory.createCompoundBorder( 
                    BorderFactory.createMatteBorder(0, 0, 3, 0, Color.GRAY), 
                    BorderFactory.createEmptyBorder(15, 130, 0, 0) 
                )); 
     } 
}); 
 
regMobileField.addKeyListener(new java.awt.event.KeyAdapter() { 
        @Override 
        public void keyTyped(java.awt.event.KeyEvent e) { 
            char c = e.getKeyChar(); 
             
            if (!Character.isDigit(c) && c != '\b') { 
                e.consume(); 
                Toolkit.getDefaultToolkit().beep();  
            } 
        } 
    }); 
 
 
CreateAcc.add(regMobileField); 
 
// Password Field 
JPasswordField regPasswordField = new JPasswordField(); 
regPasswordField.setFont(new Font("Times New Roman", Font.BOLD, 17)); 
regPasswordField.setForeground(Color.BLACK); 
regPasswordField.setBounds(240, 469, 335, 40); 
regPasswordField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
regPasswordField.setOpaque(false); 
regPasswordField.setBorder(BorderFactory.createCompoundBorder( 
            BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY), 
            BorderFactory.createEmptyBorder(15, 87, 0, 0) 
        )); 
  

// Add hover effect 
regPasswordField.addMouseListener(new java.awt.event.MouseAdapter() { 
	@Override 
	public void mouseEntered(java.awt.event.MouseEvent e) { 

        regPasswordField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.BLACK)); 
         regPasswordField.setOpaque(false); 
         regPasswordField.setBorder(BorderFactory.createCompoundBorder( 
                     BorderFactory.createMatteBorder(0, 0, 3, 0, Color.BLACK), 
                     BorderFactory.createEmptyBorder(15, 87, 0, 0) 
                 )); 
     } 
      
     @Override 
     public void mouseExited(java.awt.event.MouseEvent e) { 
         regPasswordField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
         regPasswordField.setOpaque(false); 
         regPasswordField.setBorder(BorderFactory.createCompoundBorder( 
                    BorderFactory.createMatteBorder(0, 0, 3, 0, Color.GRAY), 
                    BorderFactory.createEmptyBorder(15, 87, 0, 0) 
                )); 
     } 
}); 
 
 
CreateAcc.add(regPasswordField); 
 
 
// Show Password Checkbox 
JCheckBox showRegPassword = new JCheckBox(); 
showRegPassword.setFont(new Font("SansSerif", Font.PLAIN, 12)); 
showRegPassword.setOpaque(false); 
showRegPassword.setBounds(578, 479, 142, 15); 
CreateAcc.add(showRegPassword); 
 
showRegPassword.addActionListener(e -> { 
     if (showRegPassword.isSelected()) { 
         regPasswordField.setEchoChar((char) 0); 
     } else { 
         regPasswordField.setEchoChar('•'); 
     } 
}); 
 
// Get Started Button 
JButton getStartedBtn = new JButton(); 
getStartedBtn.setFont(new Font("Open Sans", Font.BOLD, 15)); 
getStartedBtn.setBackground(new Color(0, 153, 76)); 
getStartedBtn.setBounds(232, 642, 184, 39); 
getStartedBtn.setFocusPainted(false); 
getStartedBtn.setBorderPainted(false); 
getStartedBtn.setOpaque(false); 
CreateAcc.add(getStartedBtn); 
getStartedBtn.setFocusPainted(false); 
getStartedBtn.setBorderPainted(false);  
getStartedBtn.setBorder(javax.swing.BorderFactory.createLineBorder(Color.green, 3)); 
 
 
getStartedBtn.addMouseListener(new java.awt.event.MouseAdapter() { 
     @Override 
     public void mouseEntered(java.awt.event.MouseEvent evt) { 
         getStartedBtn.setText("Get Started"); 
         getStartedBtn.setForeground(Color.WHITE); 
         getStartedBtn.setBorderPainted(true);  
         getStartedBtn.setOpaque(true); 
     } 
 
     @Override 
     public void mouseExited(java.awt.event.MouseEvent evt) { 
         getStartedBtn.setBorderPainted(false); 
         getStartedBtn.setText(""); 
         getStartedBtn.setOpaque(false); 
     } 
      
                 
}); 
 
 
 
// Validate and create account 
getStartedBtn.addActionListener(e -> { 
     String email = regEmailField.getText().trim(); 
     String mobile = regMobileField.getText().trim(); 
     String password = new String(regPasswordField.getPassword()).trim(); 
 
     if (email.isEmpty() || mobile.isEmpty() || password.isEmpty()) { 
         JOptionPane.showMessageDialog(CreateAcc, "Please fill in all required fields!", "", JOptionPane.ERROR_MESSAGE); 
     } else { 
         JOptionPane.showMessageDialog(CreateAcc, "Account created successfully!"); 
         UserAccount newAcc = new UserAccount(); 
         newAcc.email = email; 
         newAcc.password = PasswordHasher.hash(password); 
         newAcc.patientMobile = mobile; 

         accounts.add(newAcc); 

         // persist to DB (best-effort; errors logged)
         try { DBHelper.insertAccount(newAcc); } catch (Exception ex) { System.err.println("DB insert failed: " + ex); }

         regEmailField.setText(""); 
         regMobileField.setText(""); 
         regPasswordField.setText(""); 
             
         showRegPassword.setSelected(false); 
         regPasswordField.setEchoChar('•'); 
             

         cardLayout.show(mainPanel, "dashboard"); 
          
     } 
}); 
 
 
 
mainPanel.add(CreateAcc, "account"); 
     
     
    JButton CreateAcc1 = new JButton(); 
    CreateAcc1.setFont(new Font("SansSerif", Font.BOLD, 16)); 
    CreateAcc1.setBackground(Color.red); 
    CreateAcc1.setForeground(Color.red); 
    CreateAcc1.setOpaque(false);  
    CreateAcc1.setBounds(432, 642, 184, 39); 
    CreateAcc.add(CreateAcc1);         
    CreateAcc1.setFocusPainted(false); 
    CreateAcc1.setBorderPainted(false);  
    CreateAcc1.setBorder(javax.swing.BorderFactory.createLineBorder(Color.red, 3)); 
     
     
    CreateAcc1.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent evt) { 
            CreateAcc1.setBorderPainted(true);  
        } 
 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent evt) { 
            CreateAcc1.setBorderPainted(false); 
        } 
         
                    
    }); 
    UIManager.put("Button.select", Color.gray); 
     
   
     
     
    mainPanel.add(CreateAcc, "account"); 
     
     
    CreateAcc1.addActionListener(e -> { 
        // Clear all fields 
        regEmailField.setText(""); 
        regMobileField.setText(""); 
        regPasswordField.setText(""); 
         
         
         
        // Switch back to dashboard 
        cardLayout.show(mainPanel, "dashboard"); 
    }); 
   
     
     
    // ========================= 
    // 🔹 THIRD PANEL (Doctor) 
    // ========================= 
    doctorPanel = new JPanel() { 
        private Image bg = new ImageIcon("BGDoctor1.png").getImage(); 
        @Override 
        protected void paintComponent(Graphics g) { 
            super.paintComponent(g); 
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
        } 
    }; 
     
     
// Email field 
    JTextField emailField1 = new JTextField("Email/Username");  
    emailField1.setFont(new Font("Times New Roman", Font.BOLD, 16)); 
    emailField1.setForeground(Color.GRAY); 
    emailField1.setBounds(182, 367, 302, 36); 
    emailField1.setToolTipText("Enter your email or username"); 
 
    // Email placeholder behavior 
    emailField1.addFocusListener(new java.awt.event.FocusAdapter() { 
        @Override 
        public void focusGained(java.awt.event.FocusEvent e) { 
            if (emailField1.getText().equals("Email/Username")) { 
                emailField1.setText(""); 
                emailField1.setForeground(Color.BLACK); 
            } 
        } 
 
        @Override 
        public void focusLost(java.awt.event.FocusEvent e) { 
            if (emailField1.getText().isEmpty()) { 
                emailField1.setForeground(Color.GRAY); 
                emailField1.setText("Email/Username"); 
            } 
        } 
    }); 
    doctorPanel.add(emailField1); 
 
 
    // Password field 
    JPasswordField passwordField1 = new JPasswordField("Password");  
    passwordField1.setFont(new Font("Times New Roman", Font.BOLD, 16)); 
    passwordField1.setForeground(Color.GRAY); 
    passwordField1.setBounds(182, 435, 302, 36); 
    passwordField1.setToolTipText("Enter your password"); 
 
    
    passwordField1.setEchoChar((char) 0); 
 
    // Password placeholder behavior 
    passwordField1.addFocusListener(new java.awt.event.FocusAdapter() { 
        @Override 
        public void focusGained(java.awt.event.FocusEvent e) { 
            String passText = new String(passwordField1.getPassword()); 
            if (passText.equals("Password")) { 
                passwordField1.setText(""); 
                passwordField1.setForeground(Color.BLACK); 
                passwordField1.setEchoChar('•');  
            } 
        } 
 
        @Override 
        public void focusLost(java.awt.event.FocusEvent e) { 
            String passText = new String(passwordField1.getPassword()); 
            if (passText.isEmpty()) { 
                passwordField1.setForeground(Color.GRAY); 
                passwordField1.setText("Password"); 
                passwordField1.setEchoChar((char) 0);  
            } 
        } 
    }); 
    
 
     
    doctorPanel.add(passwordField1); 
 
    
// 🔹 ADDED: Show/Hide Password Checkbox 
   JCheckBox showPassword1 = new JCheckBox("Show Password"); 
   showPassword1.setFont(new Font("SansSerif", Font.PLAIN, 12)); 
   showPassword1.setOpaque(false); 
   showPassword1.setBounds(182, 475, 150, 20); 
   showPassword1.setFocusable(false); 
   doctorPanel.add(showPassword1); 
 
   // 🔹 ADDED: Toggle visibility behavior 
   showPassword1.addActionListener(e -> { 
       if (showPassword1.isSelected()) { 
           passwordField1.setEchoChar((char) 0); 
       } else { 
           String passText = new String(passwordField1.getPassword()); 
           if (!passText.equals("Password")) { 
               passwordField1.setEchoChar('•'); 
           } 
       } 
   }); 
    
//Doctor Login 
    
    
   JButton loginButton1 = new JButton(); 
   loginButton1.setFont(new Font("SansSerif", Font.BOLD, 16)); 
   loginButton1.setBackground(new Color(0, 102, 204)); 
   loginButton1.setForeground(Color.WHITE); 
   loginButton1.setBounds(182, 513, 302, 36); 
   loginButton1.setOpaque(false);  
   loginButton1.setFocusPainted(false); 
    
   loginButton1.setBorder(javax.swing.BorderFactory.createLineBorder(Color.BLUE, 2)); 
 
    
    
    
   // Add hover effect 
   loginButton1.addMouseListener(new java.awt.event.MouseAdapter() { 
       @Override 
       public void mouseEntered(java.awt.event.MouseEvent evt) { 
           loginButton1.setBorderPainted(true);  
       } 
 
       @Override 
       public void mouseExited(java.awt.event.MouseEvent evt) { 
           loginButton1.setBorderPainted(false);  
       } 
   }); 
       
   doctorPanel.add(loginButton1); 
   
    
    doctorPanel.setLayout(null); 
    doctorPanel.setBackground(new Color(240, 248, 255)); 
    JLabel doctorLabel = new JLabel(); 
    doctorLabel.setFont(new Font("SansSerif", Font.BOLD, 26)); 
    doctorLabel.setBounds(100, 100, 400, 50); 
    doctorPanel.add(doctorLabel); 
 
    JButton backToDashboard1 = new JButton(); 
    backToDashboard1.setBounds(53, 321, 56, 52); 
    backToDashboard1.setContentAreaFilled(false); 
    backToDashboard1.setFocusPainted(false); 
    backToDashboard1.setOpaque(false); 
    backToDashboard1.setBorder(new CircleBorder(arrowGray)); 
    backToDashboard1.setBorderPainted(true); // invisible border by default 
    SmoothBackArrow normalArrow5 = new SmoothBackArrow(arrowGray);  
    SmoothBackArrow hoverArrow5  = new SmoothBackArrow(Color.BLACK);  
 
    backToDashboard1.setIcon(normalArrow5); 
     
    backToDashboard1.addMouseListener(new MouseAdapter() { 
 
         @Override 
         public void mouseEntered(MouseEvent e) { 
             backToDashboard1.setBorder(new CircleBorder(Color.BLACK)); 
             backToDashboard1.setBorderPainted(true); 
 
            backToDashboard1.setIcon(hoverArrow5);   
           backToDashboard1.repaint(); 
         } 
 
         @Override 
         public void mouseExited(MouseEvent e) { 
             backToDashboard1.setBorderPainted(false); 
 
             backToDashboard1.setIcon(normalArrow5);  
             backToDashboard1.repaint(); 
         } 
     }); 
 
    // Show circle border only when hovered 
    backToDashboard1.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            backToDashboard1.setBorder(new CircleBorder(Color.BLACK)); 
            backToDashboard1.setBorderPainted(true); 
            backToDashboard1.repaint(); 
        } 
 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            backToDashboard1.setBorder(new CircleBorder(arrowGray)); 
            backToDashboard1.setBorderPainted(true); 
            backToDashboard1.repaint(); 
        } 
    }); 
    doctorPanel.add(backToDashboard1); 
    mainPanel.add(doctorPanel, "doctor"); 
 
    backToDashboard1.addActionListener(e -> cardLayout.show(mainPanel, "dashboard")); 
 
// Doctor Dashboard Panel 
    JPanel doctorDashboard = new JPanel() { 
        private Image bg = new ImageIcon("BGDoctorDashboard1.png").getImage(); 
        @Override 
        protected void paintComponent(Graphics g) { 
            super.paintComponent(g); 
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
        } 
    }; 
     
     
    doctorDashboard.setLayout(null); 
    doctorDashboard.setBackground(Color.WHITE); 
     
     
     
    doctorNameLabel = new JLabel(); 
    doctorNameLabel.setFont(new Font("Open Sauce One", Font.BOLD, 38)); 
    doctorNameLabel.setForeground(Color.BLACK); 
    doctorNameLabel.setBounds(640, 109, 683, 166); 
    doctorDashboard.add(doctorNameLabel); 
    
    JLabel totalAppointmentsLabel = new JLabel("0"); 
    totalAppointmentsLabel.setFont(new Font("Open Sauce One", Font.BOLD, 40)); 
    totalAppointmentsLabel.setBounds(840, 320, 400, 40); 
    doctorDashboard.add(totalAppointmentsLabel); 
     
    // Back Button 
    JButton backButton = new JButton(); 
    backButton.setBounds(25, 684, 56, 52); 
    backButton.setContentAreaFilled(false); 
    backButton.setFocusPainted(false); 
    backButton.setOpaque(false); 
    backButton.setBorder(new CircleBorder(arrowGray)); 
    backButton.setBorderPainted(true); // invisible border by default 
    SmoothBackArrow normalArrow2 = new SmoothBackArrow(arrowGray); // gray arrow 
    SmoothBackArrow hoverArrow2  = new SmoothBackArrow(Color.BLACK);          // black arrow 
 
    backButton.setIcon(normalArrow2); 
     
    backButton.addMouseListener(new MouseAdapter() { 
 
         @Override 
         public void mouseEntered(MouseEvent e) { 
             backButton.setBorder(new CircleBorder(Color.BLACK)); 
             backButton.setBorderPainted(true); 
 
             backButton.setIcon(hoverArrow2);   // change to black arrow 
             backButton.repaint(); 
         } 
 
         @Override 
         public void mouseExited(MouseEvent e) { 
             backButton.setBorderPainted(false); 
 
             backButton.setIcon(normalArrow2);  // gray arrow 
             backButton.repaint(); 
         } 
     }); 
 
    // Show circle border only when hovered 
    backButton.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            backButton.setBorder(new CircleBorder(Color.BLACK)); // blue border 
            backButton.setBorderPainted(true); 
            backButton.repaint(); 
        } 
 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            backButton.setBorder(new CircleBorder(arrowGray)); 
            backButton.setBorderPainted(true); // hide border again 
            backButton.repaint(); 
        } 
    }); 
     
     
    backButton.addActionListener(e -> { 
 
        // RESET LOGIN EMAIL FIELD 
        emailField1.setText("Email/Username"); 
        emailField1.setForeground(Color.GRAY); 
 
        // RESET LOGIN PASSWORD FIELD 
        passwordField1.setText("Password"); 
        passwordField1.setForeground(Color.GRAY); 
        passwordField1.setEchoChar((char) 0); // show placeholder 
 
        // UNCHECK "Show Password" 
        showPassword1.setSelected(false); 
        
        cardLayout.show(mainPanel, "doctor"); 
 
        // OPTIONAL POPUP MESSAGE 
        JOptionPane.showMessageDialog(doctorPanel, "You have successfully logged out."); 
    }); 
     
     
     
    doctorDashboard.add(backButton); 
 
    // Add new panel to CardLayout 
    mainPanel.add(doctorDashboard, "doctorDashboard"); 
 
    // Back button action 
    backButton.addActionListener(e -> { 
        cardLayout.show(mainPanel, "doctor");   
        // returns to doctor login panel 
    }); 
 
    doctorNextAppt = new JLabel(""); 
    doctorNextAppt.setFont(new Font("Open Sauce One", Font.BOLD, 17)); 
    doctorNextAppt.setBounds(360, 300, 400, 30); 
    doctorDashboard.add(doctorNextAppt); 
 
    doctorNextTime = new JLabel(""); 
    doctorNextTime.setFont(new Font("Open Sauce One", Font.BOLD, 17)); 
    doctorNextTime.setBounds(360, 323, 400, 30); 
    doctorDashboard.add(doctorNextTime); 
 
    doctorNextType = new JLabel(""); 
    doctorNextType.setFont(new Font("Open Sauce One", Font.BOLD, 17)); 
    doctorNextType.setBounds(360, 345, 400, 30); 
    doctorDashboard.add(doctorNextType); 
 
    DoctorNextMobile = new JLabel(); 
    DoctorNextMobile.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    DoctorNextMobile.setBounds(840, 526, 160, 30); 
    doctorDashboard.add(DoctorNextMobile); 
     
    DoctorNextStatus = new JLabel(""); 
    DoctorNextStatus.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    DoctorNextStatus.setBounds(1130, 526, 160, 30); 
    doctorDashboard.add(DoctorNextStatus); 
     
    doctorNextPatient = new JLabel(""); 
    doctorNextPatient.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    doctorNextPatient.setBounds(360, 520, 203, 42); 
    doctorDashboard.add(doctorNextPatient); 
     
     
     
 
    doctorNextPatient2 = new JLabel(""); 
    doctorNextPatient2.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    doctorNextPatient2.setBounds(360, 570, 203, 42); 
    doctorDashboard.add(doctorNextPatient2); 
 
    DoctorNextMobile2 = new JLabel(""); 
    DoctorNextMobile2.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    DoctorNextMobile2.setBounds(840, 576, 160, 30); 
    doctorDashboard.add(DoctorNextMobile2); 
 
    DoctorNextStatus2 = new JLabel(""); 
    DoctorNextStatus2.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    DoctorNextStatus2.setBounds(1130, 576, 160, 30); 
    doctorDashboard.add(DoctorNextStatus2); 
     
     
 
    doctorNextPatient3 = new JLabel(""); 
    doctorNextPatient3.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    doctorNextPatient3.setBounds(360, 620, 203, 42); 
    doctorDashboard.add(doctorNextPatient3); 
 
    DoctorNextMobile3 = new JLabel(""); 
    DoctorNextMobile3.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    DoctorNextMobile3.setBounds(840, 626, 160, 30); 
    doctorDashboard.add(DoctorNextMobile3); 
 
    DoctorNextStatus3 = new JLabel(""); 
    DoctorNextStatus3.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    DoctorNextStatus3.setBounds(1130, 626, 160, 30); 
    doctorDashboard.add(DoctorNextStatus3); 
 
     
 
    doctorNextPatient4 = new JLabel(""); 
    doctorNextPatient4.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    doctorNextPatient4.setBounds(360, 670, 203, 42); 
    doctorDashboard.add(doctorNextPatient4); 
 
    DoctorNextMobile4 = new JLabel(""); 
    DoctorNextMobile4.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    DoctorNextMobile4.setBounds(840, 676, 160, 30); 
    doctorDashboard.add(DoctorNextMobile4); 
 
    DoctorNextStatus4 = new JLabel(""); 
    DoctorNextStatus4.setFont(new Font("Open Sauce One", Font.BOLD, 20)); 
    DoctorNextStatus4.setBounds(1130, 676, 160, 30); 
    doctorDashboard.add(DoctorNextStatus4); 
     
    readReasonDoctorBtn = new JButton("Read Reason"); 
    readReasonDoctorBtn.setBounds(620, 526, 160, 30); 
    readReasonDoctorBtn.setFocusable(false); 
    readReasonDoctorBtn.setVisible(false); 
    doctorDashboard.add(readReasonDoctorBtn); 
     
    readReasonDoctorBtn2 = new JButton("Read Reason"); 
    readReasonDoctorBtn2.setBounds(620, 576, 160, 30); 
    readReasonDoctorBtn2.setFocusable(false); 
    readReasonDoctorBtn2.setVisible(false); 
    doctorDashboard.add(readReasonDoctorBtn2); 
     
    readReasonDoctorBtn3 = new JButton("Read Reason"); 
    readReasonDoctorBtn3.setBounds(620, 626, 160, 30); 
    readReasonDoctorBtn3.setFocusable(false); 
    readReasonDoctorBtn3.setVisible(false); 
    doctorDashboard.add(readReasonDoctorBtn3); 
 
    readReasonDoctorBtn4 = new JButton("Read Reason"); 
    readReasonDoctorBtn4.setBounds(620, 676, 160, 30); 
    readReasonDoctorBtn4.setFocusable(false); 
    readReasonDoctorBtn4.setVisible(false); 
    doctorDashboard.add(readReasonDoctorBtn4); 
     
    confirmappt = new JButton(); 
    confirmappt.setFont(new Font("SansSerif", Font.BOLD, 16)); 
    confirmappt.setBackground(new Color(0, 102, 204)); 
    confirmappt.setForeground(Color.WHITE); 
    confirmappt.setBounds(342, 517, 958, 53); 
    confirmappt.setOpaque(false);  
    confirmappt.setFocusPainted(false); 
    confirmappt.setBorderPainted(false); 
    confirmappt.setVisible(false); 
 
    // Add hover effect 
    confirmappt.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent evt) { 
            confirmappt.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); 
            confirmappt.setBorderPainted(true); // show border on hover 
        } 
 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent evt) { 
            confirmappt.setBorderPainted(false); // hide border when mouse exits 
        } 
    }); 
        
     
    confirmappt.addActionListener(ev -> { 
 
        if (doctorSelectedUser == null) { 
            JOptionPane.showMessageDialog(doctorDashboard, 
                "No appointment selected!", 
                "Error", JOptionPane.ERROR_MESSAGE); 
            return; 
        } 
     
        // Create popup window 
        JDialog popup = new JDialog(); 
        popup.setModal(true); 
        popup.setSize(702, 383); 
        popup.setLocationRelativeTo(doctorDashboard); 
        popup.getContentPane().setLayout(null); 
 
        // Create panel (instead of JOptionPane) 
        JPanel panel = new JPanel() { 
            Image bg = new ImageIcon("App_review.png").getImage(); 
            @Override 
            protected void paintComponent(Graphics g) { 
                super.paintComponent(g); 
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
            } 
        }; 
        panel.setLayout(null); 
        panel.setBounds(0, 0, 686, 345); 
        popup.getContentPane().add(panel); 
 
 
        JLabel p1 = new JLabel(doctorSelectedUser.name); 
        p1.setBounds(163, 80, 400, 22); 
        p1.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel.add(p1); 
 
        JLabel p2 = new JLabel(doctorSelectedUser.type); 
        p2.setBounds(202, 80, 400, 79); 
        p2.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel.add(p2); 
 
        JLabel p3 = new JLabel(doctorSelectedUser.date); 
        p3.setBounds(244, 80, 400, 134); 
        p3.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel.add(p3); 
 
        JButton btnReason = new JButton("Read Reason"); 
        btnReason.setBounds(100, 169, 110, 20);   
        btnReason.setFocusable(false); 
        panel.add(btnReason); 
 
        // When clicked → show the reason text 
        btnReason.addActionListener(e -> { 
            JOptionPane.showMessageDialog( 
                panel, 
                doctorSelectedUser.reason, 
                "Appointment Reason", 
                JOptionPane.INFORMATION_MESSAGE 
            ); 
        }); 
         
        // BUTTONS INSIDE PANEL (NOT JOptionPane) 
        JButton btnConfirm = new JButton(); 
        btnConfirm.setFont(new Font("SansSerif", Font.BOLD, 18)); 
        btnConfirm.setBounds(150, 246, 174, 63); 
        btnConfirm.setBackground(Color.red); 
        panel.add(btnConfirm); 
        btnConfirm.setOpaque(false);  
        btnConfirm.setFocusPainted(false); 
        btnConfirm.setContentAreaFilled(false); 
        btnConfirm.setBorder(new PillBorder(Color.BLACK, 3)); 
        btnConfirm.setBorderPainted(false); 
        
         
        btnConfirm.addMouseListener(new java.awt.event.MouseAdapter() { 
            @Override 
            public void mouseEntered(java.awt.event.MouseEvent e) { 
                btnConfirm.setBorderPainted(true); 
                btnConfirm.repaint(); 
            } 
             
            @Override 
            public void mouseExited(java.awt.event.MouseEvent e) { 
                btnConfirm.setBorderPainted(false); 
                btnConfirm.repaint(); 
            } 
        }); 
         
         
 
        JButton btnDecline = new JButton(); 
        btnDecline.setFont(new Font("SansSerif", Font.BOLD, 18)); 
        btnDecline.setBounds(393, 245, 175, 63); 
        btnDecline.setBackground(Color.red); 
        panel.add(btnDecline); 
        btnDecline.setOpaque(false);  
        btnDecline.setFocusPainted(false); 
        btnDecline.setContentAreaFilled(false); 
        btnDecline.setBorder(new PillBorder(Color.BLACK, 3)); 
        btnDecline.setBorderPainted(false); 
        
         
        btnDecline.addMouseListener(new java.awt.event.MouseAdapter() { 
            @Override 
            public void mouseEntered(java.awt.event.MouseEvent e) { 
                btnDecline.setBorderPainted(true); 
                btnDecline.repaint(); 
            } 
             
            @Override 
            public void mouseExited(java.awt.event.MouseEvent e) { 
                btnDecline.setBorderPainted(false); 
                btnDecline.repaint(); 
            } 
        }); 
 
        // Confirm action 
        btnConfirm.addActionListener(e -> { 
            doctorSelectedUser.status = "Approved"; 
            ImageIcon approvedIcon = new ImageIcon("check_icon1.png"); 
            DoctorNextStatus.setIcon(approvedIcon); 
            DoctorNextStatus.setText("Approved"); 
             
            if (loggedInUser == doctorSelectedUser) { 
                apptStatus.setIcon(approvedIcon);   // only icon changes 
            } 
            // persist status change
            try { DBHelper.updateAccount(doctorSelectedUser); } catch (Exception ex) { System.err.println("DB update failed: " + ex); }
            popup.dispose(); 
        }); 
 
        // Decline action 
        btnDecline.addActionListener(e -> { 
            doctorSelectedUser.status = "Declined"; 
            ImageIcon declinedIcon = new ImageIcon("exist_icon1.png"); 
            DoctorNextStatus.setIcon(declinedIcon); 
            DoctorNextStatus.setText("Declined"); 
             
            if (loggedInUser == doctorSelectedUser) { 
                apptStatus.setIcon(declinedIcon);   // only icon changes 
            } 
            // persist status change
            try { DBHelper.updateAccount(doctorSelectedUser); } catch (Exception ex) { System.err.println("DB update failed: " + ex); }
            popup.dispose(); 
        }); 
 
        popup.setVisible(true); 
    }); 
     
    doctorDashboard.add(confirmappt); 
         
    readReasonDoctorBtn.addActionListener(ev -> { 
        if (doctorSelectedUser == null) { 
            JOptionPane.showMessageDialog(doctorDashboard, "No appointment selected."); 
            return; 
        } 
        JOptionPane.showMessageDialog(doctorDashboard, 
            doctorSelectedUser.reason, 
            "Appointment Reason", 
            JOptionPane.INFORMATION_MESSAGE 
        ); 
    }); 
     
     
// ---------- SLOT 2: confirmappt2 (same style as confirmappt) ---------- 
    confirmappt2 = new JButton(); 
    confirmappt2.setFont(new Font("SansSerif", Font.BOLD, 16)); 
    confirmappt2.setBackground(new Color(0, 102, 204)); 
    confirmappt2.setForeground(Color.WHITE); 
    confirmappt2.setBounds(342, 567, 958, 53);   // <- kept bounds as requested 
    confirmappt2.setOpaque(false); 
    confirmappt2.setFocusPainted(false); 
    confirmappt2.setBorderPainted(false); 
    confirmappt2.setVisible(false); 
    confirmappt2.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent evt) { 
            confirmappt2.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); 
            confirmappt2.setBorderPainted(true); 
        } 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent evt) { 
            confirmappt2.setBorderPainted(false); 
        } 
    }); 
    doctorDashboard.add(confirmappt2); 
 
    // ---------- SLOT 3: confirmappt3 ---------- 
    confirmappt3 = new JButton(); 
    confirmappt3.setFont(new Font("SansSerif", Font.BOLD, 16)); 
    confirmappt3.setBackground(new Color(0, 102, 204)); 
    confirmappt3.setForeground(Color.WHITE); 
    confirmappt3.setBounds(342, 617, 958, 53);   // <- kept bounds as requested 
    confirmappt3.setOpaque(false); 
    confirmappt3.setFocusPainted(false); 
    confirmappt3.setBorderPainted(false); 
    confirmappt3.setVisible(false); 
    confirmappt3.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent evt) { 
            confirmappt3.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); 
            confirmappt3.setBorderPainted(true); 
        } 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent evt) { 
            confirmappt3.setBorderPainted(false); 
        } 
    }); 
    doctorDashboard.add(confirmappt3); 
 
    // ---------- SLOT 4: confirmappt4 ---------- 
    confirmappt4 = new JButton(); 
    confirmappt4.setFont(new Font("SansSerif", Font.BOLD, 16)); 
    confirmappt4.setBackground(new Color(0, 102, 204)); 
    confirmappt4.setForeground(Color.WHITE); 
    confirmappt4.setBounds(342, 667, 958, 53);   // <- kept bounds as requested 
    confirmappt4.setOpaque(false); 
    confirmappt4.setFocusPainted(false); 
    confirmappt4.setBorderPainted(false); 
    confirmappt4.setVisible(false); 
    confirmappt4.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent evt) { 
            confirmappt4.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); 
            confirmappt4.setBorderPainted(true); 
        } 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent evt) { 
            confirmappt4.setBorderPainted(false); 
        } 
    }); 
    doctorDashboard.add(confirmappt4); 
     
     
// SLOT 1 popup 
    confirmappt.addActionListener(ev -> { 
        if (doctorSelectedUser == null) { 
            JOptionPane.showMessageDialog(doctorDashboard, "No appointment selected!", "Error", JOptionPane.ERROR_MESSAGE); 
            return; 
        } 
        
    }); 
 
    // SLOT 2 popup  
    confirmappt2.addActionListener(ev -> { 
        if (doctorSelectedUser2 == null) { 
            JOptionPane.showMessageDialog(doctorDashboard, "No appointment selected!", "Error", JOptionPane.ERROR_MESSAGE); 
            return; 
        } 
 
        JDialog popup2 = new JDialog(); 
        popup2.setModal(true); 
        popup2.setSize(702, 383); 
        popup2.setLocationRelativeTo(doctorDashboard); 
        popup2.getContentPane().setLayout(null); 
 
        JPanel panel2 = new JPanel() { 
            Image bg = new ImageIcon("App_review.png").getImage(); 
            @Override 
            protected void paintComponent(Graphics g) { 
                super.paintComponent(g); 
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
            } 
        }; 
        panel2.setLayout(null); 
        panel2.setBounds(0, 0, 686, 345); 
        popup2.getContentPane().add(panel2); 
 
        JLabel p12 = new JLabel(doctorSelectedUser2.name); 
        p12.setBounds(163, 80, 400, 22); 
        p12.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel2.add(p12); 
 
        JLabel p22 = new JLabel(doctorSelectedUser2.type); 
        p22.setBounds(202, 80, 400, 79); 
        p22.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel2.add(p22); 
 
        JLabel p32 = new JLabel(doctorSelectedUser2.date); 
        p32.setBounds(244, 80, 400, 134); 
        p32.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel2.add(p32); 
 
        JButton btnReason2 = new JButton("Read Reason"); 
        btnReason2.setBounds(100, 169, 110, 20); 
        btnReason2.setFocusable(false); 
        panel2.add(btnReason2); 
        btnReason2.addActionListener(e -> { 
            JOptionPane.showMessageDialog(panel2, doctorSelectedUser2.reason, "Appointment Reason", JOptionPane.INFORMATION_MESSAGE); 
        }); 
 
        // Confirm button in popup2 
        JButton btnConfirm2 = new JButton(); 
        btnConfirm2.setFont(new Font("SansSerif", Font.BOLD, 18)); 
        btnConfirm2.setBounds(150, 246, 174, 63); 
        btnConfirm2.setOpaque(false); 
        btnConfirm2.setFocusPainted(false); 
        btnConfirm2.setContentAreaFilled(false); 
        btnConfirm2.setBorder(new PillBorder(Color.BLACK, 3)); 
        btnConfirm2.setBorderPainted(false); 
        panel2.add(btnConfirm2); 
        btnConfirm2.addMouseListener(new java.awt.event.MouseAdapter() { 
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { btnConfirm2.setBorderPainted(true); } 
            @Override public void mouseExited(java.awt.event.MouseEvent e) { btnConfirm2.setBorderPainted(false); } 
        }); 
 
        // Decline in popup2 
        JButton btnDecline2 = new JButton(); 
        btnDecline2.setFont(new Font("SansSerif", Font.BOLD, 18)); 
        btnDecline2.setBounds(393, 245, 175, 63); 
        btnDecline2.setOpaque(false); 
        btnDecline2.setFocusPainted(false); 
        btnDecline2.setContentAreaFilled(false); 
        btnDecline2.setBorder(new PillBorder(Color.BLACK, 3)); 
        btnDecline2.setBorderPainted(false); 
        panel2.add(btnDecline2); 
        btnDecline2.addMouseListener(new java.awt.event.MouseAdapter() { 
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { btnDecline2.setBorderPainted(true); } 
            @Override public void mouseExited(java.awt.event.MouseEvent e) { btnDecline2.setBorderPainted(false); } 
        }); 
 
        btnConfirm2.addActionListener(e -> { 
            doctorSelectedUser2.status = "Approved"; 
            ImageIcon approvedIcon2 = new ImageIcon("check_icon1.png"); 
            DoctorNextStatus2.setIcon(approvedIcon2); 
            DoctorNextStatus2.setText("Approved"); 
            if (loggedInUser == doctorSelectedUser2) { 
                
            } 
            try { DBHelper.updateAccount(doctorSelectedUser2); } catch (Exception ex) { System.err.println("DB update failed: " + ex); }
            popup2.dispose(); 
        }); 
 
        btnDecline2.addActionListener(e -> { 
            doctorSelectedUser2.status = "Declined"; 
            ImageIcon declinedIcon2 = new ImageIcon("exist_icon1.png"); 
            DoctorNextStatus2.setIcon(declinedIcon2); 
            DoctorNextStatus2.setText("Declined"); 
            try { DBHelper.updateAccount(doctorSelectedUser2); } catch (Exception ex) { System.err.println("DB update failed: " + ex); }
            popup2.dispose(); 
        }); 
 
        popup2.setVisible(true); 
    }); 
    readReasonDoctorBtn2.addActionListener(ev -> { 
        if (doctorSelectedUser2 == null) { 
            JOptionPane.showMessageDialog(doctorDashboard, "No appointment selected."); 
            return; 
        } 
        JOptionPane.showMessageDialog(doctorDashboard, 
            doctorSelectedUser2.reason, 
            "Appointment Reason", 
            JOptionPane.INFORMATION_MESSAGE 
        ); 
    }); 
 
    // SLOT 3 popup  
    confirmappt3.addActionListener(ev -> { 
        if (doctorSelectedUser3 == null) { 
            JOptionPane.showMessageDialog(doctorDashboard, "No appointment selected!", "Error", JOptionPane.ERROR_MESSAGE); 
            return; 
        } 
        JDialog popup3 = new JDialog(); 
        popup3.setModal(true); 
        popup3.setSize(702, 383); 
        popup3.setLocationRelativeTo(doctorDashboard); 
        popup3.getContentPane().setLayout(null); 
 
        JPanel panel3 = new JPanel() { 
            Image bg = new ImageIcon("App_review.png").getImage(); 
            @Override protected void paintComponent(Graphics g) { 
                super.paintComponent(g); 
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
            } 
        }; 
        panel3.setLayout(null); 
        panel3.setBounds(0, 0, 686, 345); 
        popup3.getContentPane().add(panel3); 
 
        JLabel p13 = new JLabel(doctorSelectedUser3.name); 
        p13.setBounds(163, 80, 400, 22); 
        p13.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel3.add(p13); 
 
        JLabel p23 = new JLabel(doctorSelectedUser3.type); 
        p23.setBounds(202, 80, 400, 79); 
        p23.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel3.add(p23); 
 
        JLabel p33 = new JLabel(doctorSelectedUser3.date); 
        p33.setBounds(244, 80, 400, 134); 
        p33.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel3.add(p33); 
 
        JButton btnReason3 = new JButton("Read Reason"); 
        btnReason3.setBounds(100, 169, 110, 20); 
        btnReason3.setFocusable(false); 
        panel3.add(btnReason3); 
        btnReason3.addActionListener(e -> JOptionPane.showMessageDialog(panel3, doctorSelectedUser3.reason, "Appointment Reason", JOptionPane.INFORMATION_MESSAGE)); 
 
        JButton btnConfirm3 = new JButton(); 
        btnConfirm3.setFont(new Font("SansSerif", Font.BOLD, 18)); 
        btnConfirm3.setBounds(150, 246, 174, 63); 
        btnConfirm3.setOpaque(false); 
        btnConfirm3.setFocusPainted(false); 
        btnConfirm3.setContentAreaFilled(false); 
        btnConfirm3.setBorder(new PillBorder(Color.BLACK, 3)); 
        btnConfirm3.setBorderPainted(false); 
        panel3.add(btnConfirm3); 
        btnConfirm3.addMouseListener(new java.awt.event.MouseAdapter() { 
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { btnConfirm3.setBorderPainted(true); } 
            @Override public void mouseExited(java.awt.event.MouseEvent e) { btnConfirm3.setBorderPainted(false); } 
        }); 
 
        JButton btnDecline3 = new JButton(); 
        btnDecline3.setFont(new Font("SansSerif", Font.BOLD, 18)); 
        btnDecline3.setBounds(393, 245, 175, 63); 
        btnDecline3.setOpaque(false); 
        btnDecline3.setFocusPainted(false); 
        btnDecline3.setContentAreaFilled(false); 
        btnDecline3.setBorder(new PillBorder(Color.BLACK, 3)); 
        btnDecline3.setBorderPainted(false); 
        panel3.add(btnDecline3); 
        btnDecline3.addMouseListener(new java.awt.event.MouseAdapter() { 
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { btnDecline3.setBorderPainted(true); } 
            @Override public void mouseExited(java.awt.event.MouseEvent e) { btnDecline3.setBorderPainted(false); } 
        }); 
 
        btnConfirm3.addActionListener(e -> { 
            doctorSelectedUser3.status = "Approved"; 
            ImageIcon approvedIcon3 = new ImageIcon("check_icon1.png"); 
            DoctorNextStatus3.setIcon(approvedIcon3); 
            DoctorNextStatus3.setText("Approved"); 
            try { DBHelper.updateAccount(doctorSelectedUser3); } catch (Exception ex) { System.err.println("DB update failed: " + ex); }
            popup3.dispose(); 
        }); 
 
        btnDecline3.addActionListener(e -> { 
            doctorSelectedUser3.status = "Declined"; 
            ImageIcon declinedIcon3 = new ImageIcon("exist_icon1.png"); 
            DoctorNextStatus3.setIcon(declinedIcon3); 
            DoctorNextStatus3.setText("Declined"); 
            try { DBHelper.updateAccount(doctorSelectedUser3); } catch (Exception ex) { System.err.println("DB update failed: " + ex); }
            popup3.dispose(); 
        }); 
 
        popup3.setVisible(true); 
    }); 
 
    readReasonDoctorBtn3.addActionListener(ev -> { 
        if (doctorSelectedUser3 == null) { 
            JOptionPane.showMessageDialog(doctorDashboard, "No appointment selected."); 
            return; 
        } 
        JOptionPane.showMessageDialog(doctorDashboard, 
            doctorSelectedUser3.reason, 
            "Appointment Reason", 
            JOptionPane.INFORMATION_MESSAGE 
        ); 
    }); 
     
    // SLOT 4 popup  
    confirmappt4.addActionListener(ev -> { 
        if (doctorSelectedUser4 == null) { 
            JOptionPane.showMessageDialog(doctorDashboard, "No appointment selected!", "Error", JOptionPane.ERROR_MESSAGE); 
            return; 
        } 
        JDialog popup4 = new JDialog(); 
        popup4.setModal(true); 
        popup4.setSize(702, 383); 
        popup4.setLocationRelativeTo(doctorDashboard); 
        popup4.getContentPane().setLayout(null); 
 
        JPanel panel4 = new JPanel() { 
            Image bg = new ImageIcon("App_review.png").getImage(); 
            @Override protected void paintComponent(Graphics g) { 
                super.paintComponent(g); 
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
            } 
        }; 
        panel4.setLayout(null); 
        panel4.setBounds(0, 0, 686, 345); 
        popup4.getContentPane().add(panel4); 
 
        JLabel p14 = new JLabel(doctorSelectedUser4.name); 
        p14.setBounds(163, 80, 400, 22); 
        p14.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel4.add(p14); 
 
        JLabel p24 = new JLabel(doctorSelectedUser4.type); 
        p24.setBounds(202, 80, 400, 79); 
        p24.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel4.add(p24); 
 
        JLabel p34 = new JLabel(doctorSelectedUser4.date); 
        p34.setBounds(244, 80, 400, 134); 
        p34.setFont(new Font("Segoe UI", Font.PLAIN, 24)); 
        panel4.add(p34); 
 
        JButton btnReason4 = new JButton("Read Reason"); 
        btnReason4.setBounds(100, 169, 110, 20); 
        btnReason4.setFocusable(false); 
        panel4.add(btnReason4); 
        btnReason4.addActionListener(e -> JOptionPane.showMessageDialog(panel4, doctorSelectedUser4.reason, "Appointment Reason", JOptionPane.INFORMATION_MESSAGE)); 
 
        JButton btnConfirm4 = new JButton(); 
        btnConfirm4.setFont(new Font("SansSerif", Font.BOLD, 18)); 
        btnConfirm4.setBounds(150, 246, 174, 63); 
        btnConfirm4.setOpaque(false); 
        btnConfirm4.setFocusPainted(false); 
        btnConfirm4.setContentAreaFilled(false); 
        btnConfirm4.setBorder(new PillBorder(Color.BLACK, 3)); 
        btnConfirm4.setBorderPainted(false); 
        panel4.add(btnConfirm4); 
        btnConfirm4.addMouseListener(new java.awt.event.MouseAdapter() { 
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { btnConfirm4.setBorderPainted(true); } 
            @Override public void mouseExited(java.awt.event.MouseEvent e) { btnConfirm4.setBorderPainted(false); } 
        }); 
 
        JButton btnDecline4 = new JButton(); 
        btnDecline4.setFont(new Font("SansSerif", Font.BOLD, 18)); 
        btnDecline4.setBounds(393, 245, 175, 63); 
        btnDecline4.setOpaque(false); 
        btnDecline4.setFocusPainted(false); 
        btnDecline4.setContentAreaFilled(false); 
        btnDecline4.setBorder(new PillBorder(Color.BLACK, 3)); 
        btnDecline4.setBorderPainted(false); 
        panel4.add(btnDecline4); 
        btnDecline4.addMouseListener(new java.awt.event.MouseAdapter() { 
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { btnDecline4.setBorderPainted(true); } 
            @Override public void mouseExited(java.awt.event.MouseEvent e) { btnDecline4.setBorderPainted(false); } 
        }); 
 
        btnConfirm4.addActionListener(e -> { 
            doctorSelectedUser4.status = "Approved"; 
            ImageIcon approvedIcon4 = new ImageIcon("check_icon1.png"); 
            DoctorNextStatus4.setIcon(approvedIcon4); 
            DoctorNextStatus4.setText("Approved"); 
            try { DBHelper.updateAccount(doctorSelectedUser4); } catch (Exception ex) { System.err.println("DB update failed: " + ex); }
            popup4.dispose(); 
        }); 
 
        btnDecline4.addActionListener(e -> { 
            doctorSelectedUser4.status = "Declined"; 
            ImageIcon declinedIcon4 = new ImageIcon("exist_icon1.png"); 
            DoctorNextStatus4.setIcon(declinedIcon4); 
            DoctorNextStatus4.setText("Declined"); 
            try { DBHelper.updateAccount(doctorSelectedUser4); } catch (Exception ex) { System.err.println("DB update failed: " + ex); }
            popup4.dispose(); 
        }); 
 
        popup4.setVisible(true); 
    }); 
    readReasonDoctorBtn4.addActionListener(ev -> { 
        if (doctorSelectedUser4 == null) { 
            JOptionPane.showMessageDialog(doctorDashboard, "No appointment selected."); 
            return; 
        } 
        JOptionPane.showMessageDialog(doctorDashboard, 
            doctorSelectedUser4.reason, 
            "Appointment Reason", 
            JOptionPane.INFORMATION_MESSAGE 
        ); 
    }); 
         
        readReasonDoctorBtn4.addActionListener(ev -> { 
            if (loggedInUser == null || loggedInUser.reason.isEmpty()) { 
                JOptionPane.showMessageDialog(doctorDashboard, 
                        "No reason provided.", "Appointment Reason", 
                        JOptionPane.WARNING_MESSAGE); 
            } else { 
                JOptionPane.showMessageDialog(doctorDashboard, 
                        loggedInUser.reason, "Appointment Reason", 
                        JOptionPane.INFORMATION_MESSAGE); 
            } 
        }); 
     
 
     
     
    loginButton1.addActionListener(new ActionListener() { 
           public void actionPerformed(ActionEvent e) { 
               String email = emailField1.getText().trim(); 
               String password = new String(passwordField1.getPassword()).trim(); 
 
               // CHECK IF EMPTY 
               if (email.equals("Email/Username") || password.equals("Password") 
                   || email.isEmpty() || password.isEmpty()) { 
 
                   JOptionPane.showMessageDialog(doctorPanel, 
                           "Please fill in all required fields!", 
                           "Error", JOptionPane.ERROR_MESSAGE); 
                   return; 
               } 
                
                
               // FIXED DOCTOR CREDENTIALS (DEFAULT password) 
               String doctorEmail1 = "Andrei_Tecson@gmail.com"; 
               String doctorPass1 = "123"; 
               String doctorEmail2 = "Roland_Bernal@gmail.com"; 
               String doctorPass2 = "123"; 
               String doctorEmail3 = "Eliza_De_Guzman@gmail.com"; 
               String doctorPass3 = "123"; 
 
            if ((email.equals(doctorEmail1) && password.equals(doctorPass1)) || 
                   (email.equals(doctorEmail2) && password.equals(doctorPass2)) || 
                   (email.equals(doctorEmail3) && password.equals(doctorPass3))) { 
 
                String loginName = ""; 
                 
                   if (email.equals(doctorEmail1)) { 
                       currentDoctorName = "Andrei Tecson"; 
                   } else if (email.equals(doctorEmail2)) { 
                       currentDoctorName = "Roland Bernal"; 
                   } else if (email.equals(doctorEmail3)) { 
                       currentDoctorName = "Eliza De Guzman"; 
                   } 
                    
                
 
                   JOptionPane.showMessageDialog(doctorPanel, "Doctor Login Successful!"); 
 
                doctorNameLabel.setText("Dr. " + currentDoctorName + "!"); 
               int total = countAppointmentsForDoctor(currentDoctorName); 
               totalAppointmentsLabel.setText("" + total); 
                    
               UserAccount found = null; 
                
               doctorNextAppt.setText(""); 
               doctorNextTime.setText(""); 
               doctorNextType.setText(""); 
               doctorNextPatient.setText(""); 
               DoctorNextMobile.setText(""); 
               DoctorNextStatus.setIcon(null); 
               DoctorNextStatus.setText(""); 
               doctorSelectedUser = null; 
               confirmappt.setVisible(false); 
               readReasonDoctorBtn.setVisible(false); 
                
                
               doctorNextPatient2.setText(""); 
               DoctorNextMobile2.setText(""); 
               DoctorNextStatus2.setIcon(null); 
               DoctorNextStatus2.setText(""); 
               doctorSelectedUser2 = null; 
               confirmappt2.setVisible(false); 
               readReasonDoctorBtn2.setVisible(false); 
                
                
               doctorNextPatient3.setText(""); 
               DoctorNextMobile3.setText(""); 
               DoctorNextStatus3.setIcon(null); 
               DoctorNextStatus3.setText(""); 
               doctorSelectedUser3 = null; 
               confirmappt3.setVisible(false); 
               readReasonDoctorBtn3.setVisible(false); 
                
                
               doctorNextPatient4.setText(""); 
               DoctorNextMobile4.setText(""); 
               DoctorNextStatus4.setIcon(null); 
               DoctorNextStatus4.setText(""); 
               doctorSelectedUser4 = null; 
               confirmappt4.setVisible(false); 
               readReasonDoctorBtn4.setVisible(false); 
   
               int slot = 1; 
 
               for (UserAccount a : accounts) { 
 
                   // Only appointments for this doctor + still pending 
                   if (a.doctor.equals(currentDoctorName) && a.status.equals("Pending")) { 
 
                       // Split date/time 
                       String[] parts = a.date.split("—"); 
                       String datePart = parts[0].trim(); 
                       String timePart = parts[1].trim(); 
 
                       // ---------------- SLOT 1 ---------------- 
                       if (slot == 1) { 
                           doctorSelectedUser = a; 
                           doctorNextAppt.setText("Date: " + datePart); 
                           doctorNextTime.setText("Time: " + timePart); 
                           doctorNextType.setText("Type: " + a.type); 
                           doctorNextPatient.setText(a.name); 
                           DoctorNextMobile.setText(a.patientMobile); 
 
                           DoctorNextStatus.setIcon(new ImageIcon("pending_icon1.png")); 
                           DoctorNextStatus.setText("Pending"); 
 
                           confirmappt.setVisible(true); 
                           readReasonDoctorBtn.setVisible(true); 
                       } 
 
                       // ---------------- SLOT 2 ---------------- 
                       else if (slot == 2) { 
                           doctorSelectedUser2 = a; 
                            
                           doctorNextPatient2.setText(a.name); 
                           DoctorNextMobile2.setText(a.patientMobile); 
 
                           DoctorNextStatus2.setIcon(new ImageIcon("pending_icon1.png")); 
                           DoctorNextStatus2.setText("Pending"); 
 
                           confirmappt2.setVisible(true); 
                           readReasonDoctorBtn2.setVisible(true); 
                       } 
 
                       // ---------------- SLOT 3 ---------------- 
                       else if (slot == 3) { 
                           doctorSelectedUser3 = a; 
                            
                           doctorNextPatient3.setText(a.name); 
                           DoctorNextMobile3.setText(a.patientMobile); 
 
                           DoctorNextStatus3.setIcon(new ImageIcon("pending_icon1.png")); 
                           DoctorNextStatus3.setText("Pending"); 
 
                           confirmappt3.setVisible(true); 
                           readReasonDoctorBtn3.setVisible(true); 
                       } 
 
                       // ---------------- SLOT 4 ---------------- 
                       else if (slot == 4) { 
                           doctorSelectedUser4 = a; 
                            
                           doctorNextPatient4.setText(a.name); 
                           DoctorNextMobile4.setText(a.patientMobile); 
 
                           DoctorNextStatus4.setIcon(new ImageIcon("pending_icon1.png")); 
                           DoctorNextStatus4.setText("Pending"); 
 
                           confirmappt4.setVisible(true); 
                           readReasonDoctorBtn4.setVisible(true); 
                       } 
 
                       slot++; 
                       if (slot > 4) break;  
                   } 
               } 
                 
                   cardLayout.show(mainPanel, "doctorDashboard"); 
               } 
            else { 
                   JOptionPane.showMessageDialog(doctorPanel, 
                           "Invalid doctor credentials!", 
                           "Error", JOptionPane.ERROR_MESSAGE); 
               } 
           } 
       }); 
     
     
    // ========================= 
    // 🔹 FOURTH PANEL (Patient) 
    // ========================= 
    patientPanel = new JPanel() { 
        private Image bg = new ImageIcon("adminlogin.png").getImage(); 
        @Override 
        protected void paintComponent(Graphics g) { 
            super.paintComponent(g); 
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
        } 
    }; 
     
     
     
    patientPanel.setLayout(null); 
    patientPanel.setBackground(Color.WHITE);         
    JLabel patientLabel = new JLabel(); 
    patientLabel.setFont(new Font("SansSerif", Font.BOLD, 26)); 
    patientLabel.setBounds(100, 100, 400, 50); 
    patientPanel.add(patientLabel); 
 
// Email field 
    JTextField emailField2 = new JTextField("Email/Username");  
    emailField2.setFont(new Font("Times New Roman", Font.BOLD, 16)); 
    emailField2.setForeground(Color.GRAY); 
    emailField2.setBounds(182, 367, 302, 36); 
    emailField2.setToolTipText("Enter your email or username"); 
 
    // Email placeholder behavior 
    emailField2.addFocusListener(new java.awt.event.FocusAdapter() { 
        @Override 
        public void focusGained(java.awt.event.FocusEvent e) { 
            if (emailField2.getText().equals("Email/Username")) { 
                emailField2.setText(""); 
                emailField2.setForeground(Color.BLACK); 
            } 
        } 
 
        @Override 
        public void focusLost(java.awt.event.FocusEvent e) { 
            if (emailField2.getText().isEmpty()) { 
                emailField2.setForeground(Color.GRAY); 
                emailField2.setText("Email/Username"); 
            } 
        } 
    }); 
    patientPanel.add(emailField2); 
 
 
    // Password field 
    JPasswordField passwordField2 = new JPasswordField("Password");  
    passwordField2.setFont(new Font("Times New Roman", Font.BOLD, 16)); 
    passwordField2.setForeground(Color.GRAY); 
    passwordField2.setBounds(182, 435, 302, 36); 
    passwordField2.setToolTipText("Enter your password"); 
 
    
    passwordField2.setEchoChar((char) 0); 
 
    // Password placeholder behavior 
    passwordField2.addFocusListener(new java.awt.event.FocusAdapter() { 
        @Override 
        public void focusGained(java.awt.event.FocusEvent e) { 
            String passText = new String(passwordField2.getPassword()); 
            if (passText.equals("Password")) { 
                passwordField2.setText(""); 
                passwordField2.setForeground(Color.BLACK); 
                passwordField2.setEchoChar('•');  
            } 
        } 
 
        @Override 
        public void focusLost(java.awt.event.FocusEvent e) { 
            String passText = new String(passwordField2.getPassword()); 
            if (passText.isEmpty()) { 
                passwordField2.setForeground(Color.GRAY); 
                passwordField2.setText("Password"); 
                passwordField2.setEchoChar((char) 0);  
            } 
        } 
    }); 
    
 
     
    patientPanel.add(passwordField2); 
 
    
// 🔹 ADDED: Show/Hide Password Checkbox 
   JCheckBox showPassword2 = new JCheckBox("Show Password"); 
   showPassword2.setFont(new Font("SansSerif", Font.PLAIN, 12)); 
   showPassword2.setOpaque(false); 
   showPassword2.setBounds(182, 475, 150, 20); 
   showPassword2.setFocusable(false); 
   patientPanel.add(showPassword2); 
 
   // 🔹 ADDED: Toggle visibility behavior 
   showPassword2.addActionListener(e -> { 
       if (showPassword2.isSelected()) { 
           passwordField2.setEchoChar((char) 0); // show password 
       } else { 
           String passText = new String(passwordField2.getPassword()); 
           if (!passText.equals("Password")) { 
               passwordField2.setEchoChar('•'); // hide password 
           } 
       } 
   }); 
    
 
    
    
   JButton loginButton2 = new JButton(); 
   loginButton2.setFont(new Font("SansSerif", Font.BOLD, 16)); 
   loginButton2.setBackground(new Color(0, 102, 204)); 
   loginButton2.setForeground(Color.WHITE); 
   loginButton2.setBounds(182, 513, 302, 36); 
   loginButton2.setOpaque(false);  
   loginButton2.setFocusPainted(false); 
    
   loginButton2.setBorder(javax.swing.BorderFactory.createLineBorder(Color.BLUE, 2)); 
 
    
    
    
   // Add hover effect 
   loginButton2.addMouseListener(new java.awt.event.MouseAdapter() { 
       @Override 
       public void mouseEntered(java.awt.event.MouseEvent evt) { 
           loginButton2.setBorderPainted(true); // show border on hover 
       } 
 
       @Override 
       public void mouseExited(java.awt.event.MouseEvent evt) { 
           loginButton2.setBorderPainted(false); // hide border when mouse exits 
       } 
   }); 
       
   patientPanel.add(loginButton2); 
   
    
   patientPanel.setLayout(null); 
   patientPanel.setBackground(new Color(240, 248, 255)); 
    JLabel patientL = new JLabel(); 
    patientL.setFont(new Font("SansSerif", Font.BOLD, 26)); 
    patientL.setBounds(100, 100, 400, 50); 
    patientPanel.add(patientL); 
 
    JButton backToDashboard2 = new JButton(); 
    backToDashboard2.setBounds(53, 321, 56, 52); 
    backToDashboard2.setContentAreaFilled(false); 
    backToDashboard2.setFocusPainted(false); 
    backToDashboard2.setOpaque(false); 
    backToDashboard2.setBorder(new CircleBorder(arrowGray)); 
    backToDashboard2.setBorderPainted(true); // invisible border by default 
    SmoothBackArrow normalArrow6 = new SmoothBackArrow(arrowGray); // gray arrow 
    SmoothBackArrow hoverArrow6  = new SmoothBackArrow(Color.BLACK);          // black arrow 
 
    backToDashboard2.setIcon(normalArrow6); 
     
    backToDashboard2.addMouseListener(new MouseAdapter() { 
 
         @Override 
         public void mouseEntered(MouseEvent e) { 
             backToDashboard2.setBorder(new CircleBorder(Color.BLACK)); 
             backToDashboard2.setBorderPainted(true); 
 
             backToDashboard2.setIcon(hoverArrow6);   // change to black arrow 
             backToDashboard2.repaint(); 
         } 
 
         @Override 
         public void mouseExited(MouseEvent e) { 
             backToDashboard2.setBorderPainted(false); 
 
             backToDashboard2.setIcon(normalArrow6);  // gray arrow 
             backToDashboard2.repaint(); 
         } 
     }); 
 
    // Show circle border only when hovered 
    backToDashboard2.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            backToDashboard2.setBorder(new CircleBorder(Color.BLACK)); // blue border 
            backToDashboard2.setBorderPainted(true); 
            backToDashboard2.repaint(); 
        } 
 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            backToDashboard2.setBorder(new CircleBorder(arrowGray)); 
            backToDashboard2.setBorderPainted(true); // hide border again 
            backToDashboard2.repaint(); 
        } 
    }); 
    patientPanel.add(backToDashboard2); 
    mainPanel.add(patientPanel, "admin"); 
 
    backToDashboard2.addActionListener(e -> cardLayout.show(mainPanel, "dashboard")); 
     
     
    adminDashboard = new JPanel() { 
        private Image bg = new ImageIcon("admindashboard.png").getImage(); 
        @Override 
        protected void paintComponent(Graphics g) { 
            super.paintComponent(g); 
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
        } 
    }; 
    adminDashboard.setLayout(null); 
    // TOTAL DOCTORS 
    JLabel totalDoctorsLabel = new JLabel("3"); 
    totalDoctorsLabel.setFont(new Font("Open Sauce One", Font.BOLD, 40)); 
    totalDoctorsLabel.setBounds(470, 286, 403, 74); 
    adminDashboard.add(totalDoctorsLabel); 
     
    //Welcome back admin 
    JLabel welcome_back = new JLabel("ADMIN"); 
    welcome_back.setFont(new Font("Open Sauce One", Font.BOLD, 38)); 
    welcome_back.setBounds(640, 109, 379, 166); 
    welcome_back.setForeground(Color.BLACK); 
    adminDashboard.add(welcome_back); 
     
    // TOTAL PATIENTS (Dynamic) 
    JLabel totalPatientsLabel = new JLabel("0"); 
    totalPatientsLabel.setFont(new Font("Open Sauce One", Font.BOLD, 40)); 
    totalPatientsLabel.setBounds(820, 279, 403, 81); 
    adminDashboard.add(totalPatientsLabel); 
 
    // TOTAL APPOINTMENTS (Dynamic) 
    JLabel totalApptsLabel = new JLabel("0"); 
    totalApptsLabel.setFont(new Font("Open Sauce One", Font.BOLD, 40)); 
    totalApptsLabel.setBounds(1175, 279, 403, 81); 
    adminDashboard.add(totalApptsLabel); 
 
    mainPanel.add(adminDashboard, "adminDashboard"); 
     
     
    loginButton2.addActionListener(e -> { 
 
        String email = emailField2.getText().trim(); 
        String password = new String(passwordField2.getPassword()).trim(); 
 
        // CHECK IF EMPTY 
        if (email.equals("Email/Username") || password.equals("Password") || 
            email.isEmpty() || password.isEmpty()) { 
 
            JOptionPane.showMessageDialog(patientPanel, 
                    "Please fill in all required fields!", 
                    "Error", JOptionPane.ERROR_MESSAGE); 
            return; 
        } 
 
        //  ADMIN LOGIN ONLY — NO OTHER ACCOUNT ALLOWED 
        if (email.equals("Admin") && password.equals("admin")) { 
 
            // UPDATE ADMIN DASHBOARD TOTALS 
            totalPatientsLabel.setText("" + accounts.size()); 
 
            int totalAppts = 0; 
            for (UserAccount a : accounts) { 
                if (!a.status.equals("")) totalAppts++; 
            } 
            totalApptsLabel.setText("" + totalAppts); 
 
            // DOCTOR COUNT IS ALWAYS 3 
            totalDoctorsLabel.setText("3"); 
             
            // GO TO ADMIN DASHBOARD 
            cardLayout.show(mainPanel, "adminDashboard"); 
        } 
        else { 
            JOptionPane.showMessageDialog( 
                    patientPanel, 
                    "Invalid Admin Credentials!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE 
            ); 
        } 
    }); 
 
     
    JButton backToDashboard4 = new JButton(); 
    backToDashboard4.setBounds(25, 684, 56, 52); 
    backToDashboard4.setContentAreaFilled(false); 
    backToDashboard4.setFocusPainted(false); 
    backToDashboard4.setOpaque(false); 
    backToDashboard4.setBorder(new CircleBorder(arrowGray)); 
    backToDashboard4.setBorderPainted(true); // invisible border by default 
    SmoothBackArrow normalArrow3 = new SmoothBackArrow(arrowGray); // gray arrow 
    SmoothBackArrow hoverArrow3  = new SmoothBackArrow(Color.BLACK);          // black arrow 
 
    backToDashboard4.setIcon(normalArrow3); 
     
    backToDashboard4.addMouseListener(new MouseAdapter() { 
 
         @Override 
         public void mouseEntered(MouseEvent e) { 
             backToDashboard4.setBorder(new CircleBorder(Color.BLACK)); 
             backToDashboard4.setBorderPainted(true); 
 
            backToDashboard4.setIcon(hoverArrow3);   // change to black arrow 
           backToDashboard4.repaint(); 
         } 
 
         @Override 
         public void mouseExited(MouseEvent e) { 
             backToDashboard4.setBorderPainted(false); 
 
             backToDashboard4.setIcon(normalArrow3);  // gray arrow 
             backToDashboard4.repaint(); 
         } 
     }); 
 
    // Show circle border only when hovered 
    backToDashboard4.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            backToDashboard4.setBorder(new CircleBorder(Color.BLACK)); // blue border 
            backToDashboard4.setBorderPainted(true); 
            backToDashboard4.repaint(); 
        } 
 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            backToDashboard4.setBorder(new CircleBorder(arrowGray)); 
            backToDashboard4.setBorderPainted(true); // hide border again 
            backToDashboard4.repaint(); 
        } 
    }); 
 
    adminDashboard.add(backToDashboard4); 
     
 
    backToDashboard4.addActionListener(e -> { 
 
        // RESET LOGIN EMAIL FIELD 
        emailField2.setText("Email/Username"); 
        emailField2.setForeground(Color.GRAY); 
 
        // RESET LOGIN PASSWORD FIELD 
        passwordField2.setText("Password"); 
        passwordField2.setForeground(Color.GRAY); 
        passwordField2.setEchoChar((char) 0); // show placeholder 
 
        // UNCHECK "Show Password" 
        showPassword2.setSelected(false); 
 
        // GO BACK TO LOGIN SCREEN 
        cardLayout.show(mainPanel, "admin"); 
 
        // OPTIONAL POPUP MESSAGE 
        JOptionPane.showMessageDialog(mainPanel, "You have successfully logged out."); 
    }); 
    backToDashboard2.addActionListener(e -> { 
 
        // reset email 
        emailField2.setText("Email/Username"); 
        emailField2.setForeground(Color.GRAY); 
 
        // reset password 
        passwordField2.setText("Password"); 
        passwordField2.setForeground(Color.GRAY); 
        passwordField2.setEchoChar((char) 0); 
 
        // reset checkbox 
        showPassword2.setSelected(false); 
 
        // go back to admin login screen 
        cardLayout.show(mainPanel, "admin"); 
    }); 
     
     
    //appointmentPanel 
    appointmentPanel = new JPanel() { 
        private Image bg = new ImageIcon("page 2.png").getImage(); 
        @Override 
        protected void paintComponent(Graphics g) { 
            super.paintComponent(g); 
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
        } 
    }; 
     
    appointmentPanel.setLayout(null); 
    appointmentPanel.setBackground(new Color(230, 240, 255));  
 
 
// Reason Label 
 
    // Reason TextArea with placeholder 
    JTextArea reasonArea = new JTextArea("Enter your reason here...") { 
        @Override 
        protected void paintComponent(Graphics g) { 
            // Draw the lines first 
            Graphics2D g2 = (Graphics2D) g.create(); 
            g2.setColor(Color.GRAY); // line color 
             
            g2.setStroke(new BasicStroke(2)); 
            int lineHeight = getFontMetrics(getFont()).getHeight(); 
            int startY = lineHeight; 
 
            // Draw horizontal lines across the text area 
            for (int y = startY; y < getHeight(); y += lineHeight) { 
                g2.drawLine(0, y, getWidth(), y); 
            } 
 
            g2.dispose(); 
            super.paintComponent(g); 
        } 
    }; 
 
    reasonArea.setLineWrap(true); 
    reasonArea.setWrapStyleWord(true); 
    reasonArea.setOpaque(false); // keep background transparent 
    reasonArea.setFont(new Font("Segoe UI", Font.PLAIN, 21)); 
    reasonArea.setForeground(Color.LIGHT_GRAY); 
    reasonArea.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
 
    // Placeholder behavior 
    reasonArea.addFocusListener(new java.awt.event.FocusAdapter() { 
        @Override 
        public void focusGained(java.awt.event.FocusEvent e) { 
            if (reasonArea.getText().equals("Enter your reason here...")) { 
                reasonArea.setText(""); 
                reasonArea.setForeground(Color.BLACK); 
            } 
        } 
 
        @Override 
        public void focusLost(java.awt.event.FocusEvent e) { 
            if (reasonArea.getText().trim().isEmpty()) { 
                reasonArea.setText("Enter your reason here..."); 
                reasonArea.setForeground(Color.GRAY); 
            } 
        } 
    }); 
 
    // Wrap in scroll pane 
    JScrollPane reasonScroll = new JScrollPane(reasonArea); 
    reasonScroll.setBounds(382, 384, 907, 115); 
    reasonScroll.setBorder(BorderFactory.createEmptyBorder()); 
    reasonScroll.setOpaque(false); 
    reasonScroll.getViewport().setOpaque(false); 
 
    appointmentPanel.add(reasonScroll); 
     
   
     
     
    String placeholder1 = "Select Doctor"; 
    String[] doctors = {"Andrei Tecson", "Roland Bernal", "Eliza De Guzman"}; 
 
    // Create combo box with options only 
    JComboBox<String> doctorCombo = new JComboBox<>(doctors); 
 
     
    doctorCombo.setSelectedIndex(-1); 
 
    // Custom renderer 
    doctorCombo.setRenderer(new DefaultListCellRenderer() { 
        @Override 
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, 
                                                      boolean isSelected, boolean cellHasFocus) { 
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus); 
             
            if (index == -1 && doctorCombo.getSelectedIndex() == -1) { 
                // Placeholder text when nothing is selected 
                label.setText(placeholder1); 
                label.setForeground(Color.LIGHT_GRAY); 
            } else { 
                // Actual options 
                label.setForeground(Color.BLACK); 
            } 
 
            return label; 
        } 
    }); 
     
    doctorCombo.setBounds(451, 193, 168, 30); 
     
    doctorCombo.setOpaque(false); 
    
    doctorCombo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
    doctorCombo.setFocusable(false);  
    appointmentPanel.add(doctorCombo); 
 
     
    // Type 
   
    String placeholder2 = "Select Type"; 
    String[] types = {"Online Consultation", "Virtual Check-up", "Telemedicine Session", "Video Call Appointment"}; 
 
    JComboBox<String> typeCombo = new JComboBox<>(types); 
 
    // No selection initially 
    typeCombo.setSelectedIndex(-1); 
 
    // Renderer for placeholder + normal items 
    typeCombo.setRenderer(new DefaultListCellRenderer() { 
        @Override 
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, 
                                                      boolean isSelected, boolean cellHasFocus) { 
 
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus); 
 
            if (index == -1 && typeCombo.getSelectedIndex() == -1) { 
                // Placeholder (light gray) 
                label.setText(placeholder2); 
                label.setForeground(Color.LIGHT_GRAY); 
            } else { 
                // Real options (black) 
                label.setForeground(Color.BLACK); 
            } 
 
            return label; 
        } 
    }); 
     
    typeCombo.setBounds(429, 235, 168, 30); 
     
     
    typeCombo.setOpaque(false); 
     
    typeCombo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
    typeCombo.setFocusable(false); // optional, removes focus highlight 
    appointmentPanel.add(typeCombo); 
 
    
    // Date 
    JLabel lblDate = new JLabel(); 
    lblDate.setBounds(100, 180, 200, 30); 
    lblDate.setFont(new Font("Segoe UI", Font.BOLD, 16)); 
    lblDate.setForeground(Color.BLACK); 
    appointmentPanel.add(lblDate); 
 
    String placeholder3 = "Select Time"; 
     
    com.toedter.calendar.JDateChooser dateChooser = new com.toedter.calendar.JDateChooser(); 
    dateChooser.setBounds(429, 279, 168, 30); 
    dateChooser.setFont(new Font("Segoe UI", Font.BOLD, 13)); 
    dateChooser.setDateFormatString("MM/dd/yyyy");  
     
    dateChooser.setOpaque(false); 
    dateChooser.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
    dateChooser.setFocusable(false); // optional, removes focus highlight 
    appointmentPanel.add(dateChooser); 
    
 
    // ===== PLACEHOLDER CODE ===== 
    JTextField dateTextField = (JTextField) dateChooser.getDateEditor().getUiComponent(); 
    dateTextField.setText("Select Date"); 
    dateTextField.setForeground(Color.GRAY); 
    dateTextField.addFocusListener(new FocusAdapter() { 
        @Override 
        public void focusGained(FocusEvent e) { 
            if (dateTextField.getText().equals("Select Date")) { 
                dateTextField.setText(""); 
                dateTextField.setForeground(Color.BLACK); 
            } 
        } 
 
        @Override 
        public void focusLost(FocusEvent e) { 
            if (dateTextField.getText().isEmpty()) { 
                dateTextField.setText("Select Date"); 
                dateTextField.setForeground(Color.GRAY); 
            } 
        } 
    }); 
    // ===== END PLACEHOLDER CODE ===== 
 
    dateChooser.setOpaque(false); 
    dateChooser.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
    dateChooser.setFocusable(false); // optional, removes focus highlight 
    appointmentPanel.add(dateChooser); 
     
     
    //Time 
 
    // Hour ComboBox 
    String[] hours = new String[12]; 
    for (int i = 1; i <= 12; i++) { 
        hours[i - 1] = String.format("%02d", i); 
    } 
    JComboBox<String> hourCombo = new JComboBox<>(hours); 
    hourCombo.setBounds(429, 320, 60, 30); 
    hourCombo.setOpaque(false); 
    hourCombo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
    hourCombo.setFocusable(false); // optional, removes focus highlight 
    appointmentPanel.add(hourCombo); 
 
    // Minute ComboBox 
    String[] minutes = new String[60]; 
    for (int i = 0; i < 60; i++) { 
        minutes[i] = String.format("%02d", i); 
    } 
    JComboBox<String> minuteCombo = new JComboBox<>(minutes); 
    minuteCombo.setBounds(493, 320, 60, 30); 
    minuteCombo.setOpaque(false); 
    minuteCombo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
    minuteCombo.setFocusable(false); // optional, removes focus highlight 
    appointmentPanel.add(minuteCombo); 
 
    // AM/PM ComboBox 
    String[] ampm = {"AM", "PM"}; 
    JComboBox<String> ampmCombo = new JComboBox<>(ampm); 
    ampmCombo.setBounds(557, 320, 60, 30); 
    ampmCombo.setOpaque(false); 
    ampmCombo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)); 
    ampmCombo.setFocusable(false); // optional, removes focus highlight 
    appointmentPanel.add(ampmCombo); 
     
     
     
     
    // Upload Medical Files 
    JButton uploadBtn = new JButton("Upload"); 
    uploadBtn.setBounds(693, 515, 100, 25); 
    uploadBtn.addActionListener(e -> { 
        JFileChooser fileChooser = new JFileChooser(); 
        fileChooser.showOpenDialog(null); 
    }); 
    uploadBtn.setFocusable(false); 
    appointmentPanel.add(uploadBtn); 
 
    
     
   
 
    // Cancel button 
    JButton backFromAppt = new JButton(); 
    backFromAppt.setFont(new Font("SansSerif", Font.BOLD, 18)); 
    backFromAppt.setBounds(941, 589, 180, 43); 
    backFromAppt.setFocusable(false); 
    backFromAppt.setBackground(Color.red); 
     
    backFromAppt.setOpaque(false);  
    backFromAppt.setFocusPainted(false); 
    backFromAppt.setContentAreaFilled(false); 
    backFromAppt.setBorder(new PillBorder(Color.BLACK, 3)); 
    appointmentPanel.add(backFromAppt); 
     
    backFromAppt.setBorderPainted(false); 
    
     
    backFromAppt.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            backFromAppt.setBorderPainted(true); 
            backFromAppt.repaint(); 
        } 
         
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            backFromAppt.setBorderPainted(false); 
            backFromAppt.repaint(); 
        } 
    }); 
     
 
    // Back action 
    backFromAppt.addActionListener(e -> { 
        cardLayout.show(mainPanel, "user"); 
        resetAppointmentFields(doctorCombo, typeCombo, dateChooser, 
                hourCombo, minuteCombo, ampmCombo, reasonArea); 
    }); 
 
 
    // Add to card layout 
    
    mainPanel.add(appointmentPanel, "appointment"); 
     
     
    //User 
    userPanel = new JPanel() { 
        private Image bg = new ImageIcon("BGPatient.png").getImage(); 
        @Override 
        protected void paintComponent(Graphics g) { 
            super.paintComponent(g); 
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); 
        } 
    }; 
     
    userPanel.setLayout(null); 
    userPanel.setBackground(new Color(230, 255, 230)); // light green tone 
     
    userLabel = new JLabel(); 
    userLabel.setFont(new Font("Open Sauce One", Font.BOLD, 38)); 
    userLabel.setForeground(Color.BLACK); 
    userLabel.setBounds(540, 109, 379, 166); 
    userPanel.add(userLabel); 
 
     
    
 
    patientTotalAppt = new JLabel(""); 
    patientTotalAppt.setFont(new Font("Open Sauce One", Font.PLAIN, 20)); 
    patientTotalAppt.setBounds(900, 300, 400, 30); 
    userPanel.add(patientTotalAppt); 
     
// Appointment Summary Labels 
    apptDoctor = new JLabel(); 
    apptDoctor.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptDoctor.setBounds(450, 455, 500, 62);         
    userPanel.add(apptDoctor); 
 
    apptType = new JLabel(); 
    apptType.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptType.setBounds(424, 460, 500, 165);        
    userPanel.add(apptType); 
     
    apptDate = new JLabel(); 
    apptDate.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptDate.setBounds(450, 460, 500, 110); 
    userPanel.add(apptDate); 
 
    apptTime = new JLabel(); 
    apptTime.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptTime.setBounds(450, 460, 500, 110); 
    userPanel.add(apptTime); 
 
    apptStatus = new JLabel(); 
    apptStatus.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptStatus.setBounds(446, 460, 500, 223); 
    userPanel.add(apptStatus); 
     
    JLabel apptReason = new JLabel(""); // empty initially 
    apptReason.setFont(new Font("Open Sauce One", Font.PLAIN, 20)); 
    apptReason.setBounds(450, 420, 600, 30);         
    userPanel.add(apptReason); 
 
     
    JButton readReasonBtn = new JButton("Read Reason"); 
    readReasonBtn.setBounds(462, 589, 111, 20); 
    readReasonBtn.setFocusable(false); 
    userPanel.add(readReasonBtn); 
     
    readReasonBtn.addActionListener(e -> { 
        if(storedReason.isEmpty()) { 
            JOptionPane.showMessageDialog(userPanel, "No reason provided.", "Patient Reason", JOptionPane.WARNING_MESSAGE); 
        } else { 
            JOptionPane.showMessageDialog(userPanel, storedReason, "Patient Reason", JOptionPane.INFORMATION_MESSAGE); 
        } 
    }); 
     
// Appointment Summary Labels 
    apptDoctor2 = new JLabel(); 
    apptDoctor2.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptDoctor2.setBounds(450, 455, 500, 62);         
    userPanel.add(apptDoctor2); 
 
    apptType2 = new JLabel(); 
    apptType2.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptType2.setBounds(424, 460, 500, 165);        
    userPanel.add(apptType2); 
     
    apptDate2 = new JLabel(); 
    apptDate2.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptDate2.setBounds(450, 460, 500, 110); 
    userPanel.add(apptDate2); 
 
    apptTime2 = new JLabel(); 
    apptTime2.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptTime2.setBounds(450, 460, 500, 110); 
    userPanel.add(apptTime2); 
 
    apptStatus2 = new JLabel(); 
    apptStatus2.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptStatus2.setBounds(446, 460, 500, 223); 
    userPanel.add(apptStatus2); 
     
    JLabel apptReason2 = new JLabel(""); // empty initially 
    apptReason.setFont(new Font("Open Sauce One", Font.PLAIN, 20)); 
    apptReason.setBounds(450, 420, 600, 30);         
    userPanel.add(apptReason2); 
 
     
    JButton readReasonBtn2 = new JButton("Read Reason"); 
    readReasonBtn.setBounds(462, 589, 111, 20); 
    readReasonBtn.setFocusable(false); 
    userPanel.add(readReasonBtn2); 
     
    readReasonBtn2.addActionListener(e -> { 
        if(storedReason.isEmpty()) { 
            JOptionPane.showMessageDialog(userPanel, "No reason provided.", "Patient Reason", JOptionPane.WARNING_MESSAGE); 
        } else { 
            JOptionPane.showMessageDialog(userPanel, storedReason2, "Patient Reason", JOptionPane.INFORMATION_MESSAGE); 
        } 
    }); 
     
     
    // Appointment Summary Labels 
    apptDoctor3 = new JLabel(); 
    apptDoctor3.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptDoctor3.setBounds(450, 455, 500, 62);         
    userPanel.add(apptDoctor3); 
 
    apptType3 = new JLabel(); 
    apptType3.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptType3.setBounds(424, 460, 500, 165);        
    userPanel.add(apptType3); 
     
    apptDate3 = new JLabel(); 
    apptDate3.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptDate3.setBounds(450, 460, 500, 110); 
    userPanel.add(apptDate3); 
 
    apptTime3 = new JLabel(); 
    apptTime3.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptTime3.setBounds(450, 460, 500, 110); 
    userPanel.add(apptTime3); 
 
    apptStatus3 = new JLabel(); 
    apptStatus3.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptStatus3.setBounds(446, 460, 500, 223); 
    userPanel.add(apptStatus3); 
     
    JLabel apptReason3 = new JLabel(""); // empty initially 
    apptReason.setFont(new Font("Open Sauce One", Font.PLAIN, 20)); 
    apptReason.setBounds(450, 420, 600, 30);         
    userPanel.add(apptReason3); 
 
     
    JButton readReasonBtn3 = new JButton("Read Reason"); 
    readReasonBtn3.setBounds(462, 589, 111, 20); 
    readReasonBtn3.setFocusable(false); 
    userPanel.add(readReasonBtn3); 
     
    readReasonBtn3.addActionListener(e -> { 
        if(storedReason.isEmpty()) { 
            JOptionPane.showMessageDialog(userPanel, "No reason provided.", "Patient Reason", JOptionPane.WARNING_MESSAGE); 
        } else { 
            JOptionPane.showMessageDialog(userPanel, storedReason3, "Patient Reason", JOptionPane.INFORMATION_MESSAGE); 
        } 
    }); 
     
// Appointment Summary Labels 
    apptDoctor4 = new JLabel(); 
    apptDoctor4.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptDoctor4.setBounds(450, 455, 500, 62);         
    userPanel.add(apptDoctor4); 
 
    apptType4 = new JLabel(); 
    apptType4.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptType4.setBounds(424, 460, 500, 165);        
    userPanel.add(apptType4); 
     
    apptDate4 = new JLabel(); 
    apptDate4.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptDate4.setBounds(450, 460, 500, 110); 
    userPanel.add(apptDate4); 
 
    apptTime4 = new JLabel(); 
    apptTime4.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptTime4.setBounds(450, 460, 500, 110); 
    userPanel.add(apptTime4); 
 
    apptStatus4 = new JLabel(); 
    apptStatus4.setFont(new Font("Open Sauce One", Font.PLAIN, 19)); 
    apptStatus4.setBounds(446, 460, 500, 223); 
    userPanel.add(apptStatus4); 
     
    JLabel apptReason4 = new JLabel(""); // empty initially 
    apptReason4.setFont(new Font("Open Sauce One", Font.PLAIN, 20)); 
    apptReason4.setBounds(450, 420, 600, 30);         
    userPanel.add(apptReason4); 
 
     
    JButton readReasonBtn4 = new JButton("Read Reason"); 
    readReasonBtn4.setBounds(462, 589, 111, 20); 
    readReasonBtn4.setFocusable(false); 
    userPanel.add(readReasonBtn4); 
     
    readReasonBtn3.addActionListener(e -> { 
        if(storedReason.isEmpty()) { 
            JOptionPane.showMessageDialog(userPanel, "No reason provided.", "Patient Reason", JOptionPane.WARNING_MESSAGE); 
        } else { 
            JOptionPane.showMessageDialog(userPanel, storedReason4, "Patient Reason", JOptionPane.INFORMATION_MESSAGE); 
        } 
    }); 
     
     
// Confirm Appointment 
    JButton confirmBtn = new JButton(); 
    confirmBtn.setFont(new Font("SansSerif", Font.BOLD, 18)); 
    confirmBtn.setBounds(518, 589, 255, 43); 
    confirmBtn.setFocusable(false); 
    confirmBtn.setBackground(Color.red); 
     
    confirmBtn.setOpaque(false);  
    confirmBtn.setFocusPainted(false); 
    confirmBtn.setContentAreaFilled(false); 
    confirmBtn.setBorder(new PillBorder(Color.BLACK, 3)); 
    appointmentPanel.add(confirmBtn); 
     
    confirmBtn.setBorderPainted(false); 
     
    confirmBtn.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            confirmBtn.setBorderPainted(true); 
            confirmBtn.repaint(); 
        } 
         
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            confirmBtn.setBorderPainted(false); 
            confirmBtn.repaint(); 
        } 
    }); 
     
     
    confirmBtn.addActionListener(e -> { 

        if (doctorCombo.getSelectedIndex() == -1 || 
            typeCombo.getSelectedIndex() == -1 || 
            dateChooser.getDate() == null || 
            hourCombo.getSelectedItem() == null || 
            minuteCombo.getSelectedItem() == null || 
            ampmCombo.getSelectedItem() == null || 
            reasonArea.getText().equals("Enter your reason here...") || 
            reasonArea.getText().trim().isEmpty()) { 

            JOptionPane.showMessageDialog(appointmentPanel, 
                    "Please complete all fields!", 
                    "Error", JOptionPane.ERROR_MESSAGE); 
            return; 
        } 

        String selectedDoctor = (String) doctorCombo.getSelectedItem(); 
        String selectedType = (String) typeCombo.getSelectedItem(); 
        String selectedHour = (String) hourCombo.getSelectedItem(); 
        String selectedMin = (String) minuteCombo.getSelectedItem(); 
        String selectedAMPM = (String) ampmCombo.getSelectedItem(); 
        String selectedReason = reasonArea.getText(); 

        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy"); 
        String selectedDate = sdf.format(dateChooser.getDate()); 

        apptDoctor.setText(" " + selectedDoctor); 
        apptType.setText(" " + selectedType); 
        String fullDateTime = selectedDate + " — " + selectedHour + ":" + selectedMin + " " + selectedAMPM; 
        apptDate.setText("          " + fullDateTime); 
        
         
        loggedInUser.date = fullDateTime;             
        apptStatus.setIcon(new ImageIcon("pending_icon1.png"));            
        apptStatus.setText("Pending"); 
         
        storedReason = selectedReason; // store it 
         
        if (loggedInUser != null) { 
            loggedInUser.doctor = selectedDoctor; 
            loggedInUser.type = selectedType; 
            loggedInUser.date = fullDateTime; 
            loggedInUser.status = "Pending"; 
            loggedInUser.reason = selectedReason; 
            loggedInUser.name = loggedInUser.email.split("@")[0]; 
            try { DBHelper.updateAccount(loggedInUser); } catch (Exception ex) { System.err.println("DB update failed: " + ex); } 
        } 

        cardLayout.show(mainPanel, "user"); 

         
        if (selectedDoctor.contains(currentDoctorName)) { 
 
            doctorNextAppt.setText("Date: " + selectedDate); 
            doctorNextTime.setText("Time: " + selectedHour + ":" + selectedMin + " " + selectedAMPM); 
            doctorNextType.setText("Type: " + selectedType); 
            doctorNextPatient.setText(loggedInUser.name); 
        } 
         
         
        resetAppointmentFields(doctorCombo, typeCombo, dateChooser, 
                hourCombo, minuteCombo, ampmCombo, reasonArea); 
    }); 
 
     
     
    appointmentPanel.add(confirmBtn); 
     
     
    JButton backToDashboard3 = new JButton(); 
    backToDashboard3.setBounds(25, 684, 56, 52); 
    backToDashboard3.setContentAreaFilled(false); 
    backToDashboard3.setFocusPainted(false); 
    backToDashboard3.setOpaque(false); 
    backToDashboard3.setBorder(new CircleBorder(arrowGray)); 
    backToDashboard3.setBorderPainted(true); // invisible border by default 
    SmoothBackArrow normalArrow1 = new SmoothBackArrow(arrowGray); // gray arrow 
    SmoothBackArrow hoverArrow1  = new SmoothBackArrow(Color.BLACK);          // black arrow 
 
    backToDashboard3.setIcon(normalArrow1); 
     
    backToDashboard3.addMouseListener(new MouseAdapter() { 
 
         @Override 
         public void mouseEntered(MouseEvent e) { 
             backToDashboard3.setBorder(new CircleBorder(Color.BLACK)); 
             backToDashboard3.setBorderPainted(true); 
 
            backToDashboard3.setIcon(hoverArrow1);   // change to black arrow 
            backToDashboard3.repaint(); 
         } 
 
         @Override 
         public void mouseExited(MouseEvent e) { 
             backToDashboard3.setBorderPainted(false); 
 
             backToDashboard3.setIcon(normalArrow1);  // gray arrow 
             backToDashboard3.repaint(); 
         } 
     }); 
 
    // Show circle border only when hovered 
    backToDashboard3.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            backToDashboard3.setBorder(new CircleBorder(Color.BLACK)); // blue border 
            backToDashboard3.setBorderPainted(true); 
            backToDashboard3.repaint(); 
        } 
 
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            backToDashboard3.setBorder(new CircleBorder(arrowGray)); 
            backToDashboard3.setBorderPainted(true); // hide border again 
            backToDashboard3.repaint(); 
        } 
    }); 
 
    userPanel.add(backToDashboard3); 
    mainPanel.add(userPanel, "user"); 
 
    backToDashboard3.addActionListener(e -> { 
 
        // RESET LOGIN EMAIL FIELD 
        emailField.setText("Email/Username"); 
        emailField.setForeground(Color.GRAY); 
 
        // RESET LOGIN PASSWORD FIELD 
        passwordField.setText("Password"); 
        passwordField.setForeground(Color.GRAY); 
        passwordField.setEchoChar((char) 0); // show placeholder 
 
        // UNCHECK "Show Password" 
        showPassword.setSelected(false); 
 
        // OPTIONAL: Clear any leftover session username 
        userLabel.setText(""); 
        apptDoctor.setText(""); 
        apptType.setText(""); 
        apptDate.setText(""); 
        apptTime.setText(""); 
        apptStatus.setText(""); 
        apptStatus.setIcon(null);   // <-- VERY IMPORTANT 
        storedReason = ""; 
        apptDate.setText(""); 
         
 
        // GO BACK TO LOGIN SCREEN 
        cardLayout.show(mainPanel, "dashboard"); 
 
        // OPTIONAL POPUP MESSAGE 
       JOptionPane.showMessageDialog(mainPanel, "You have successfully logged out."); 
    }); 
     
     
     
     
    JButton bookAppointmentBtn = new JButton(); 
    bookAppointmentBtn.setFont(new Font("SansSerif", Font.BOLD, 18)); 
    bookAppointmentBtn.setBounds(490, 349, 231, 53); 
    bookAppointmentBtn.setBackground(Color.red); 
    userPanel.add(bookAppointmentBtn); 
    bookAppointmentBtn.setOpaque(false);  
    bookAppointmentBtn.setFocusPainted(false); 
    bookAppointmentBtn.setContentAreaFilled(false); 
    bookAppointmentBtn.setBorder(new PillBorder(Color.BLACK, 3)); 
    bookAppointmentBtn.setBorderPainted(false); 
    
     
    bookAppointmentBtn.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            bookAppointmentBtn.setBorderPainted(true); 
            bookAppointmentBtn.repaint(); 
        } 
         
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            bookAppointmentBtn.setBorderPainted(false); 
            bookAppointmentBtn.repaint(); 
        } 
    }); 
     
    // When clicked → open appointment panel 
    bookAppointmentBtn.addActionListener(e -> cardLayout.show(mainPanel, "appointment")); 
     
     
    JButton Reschedule = new JButton(); 
    Reschedule.setFont(new Font("SansSerif", Font.BOLD, 18)); 
    Reschedule.setBounds(607, 636, 181, 41); 
    Reschedule.setBackground(Color.red); 
    userPanel.add(Reschedule); 
    Reschedule.setOpaque(false);  
    Reschedule.setFocusPainted(false); 
    Reschedule.setContentAreaFilled(false); 
    Reschedule.setBorder(new PillBorder(Color.BLACK, 3)); 
    Reschedule.setBorderPainted(false); 
     
     
    Reschedule.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            Reschedule.setBorderPainted(true); 
            Reschedule.repaint(); 
        } 
         
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            Reschedule.setBorderPainted(false); 
            Reschedule.repaint(); 
        } 
    }); 
     
    Reschedule.addActionListener(e -> { 
 
        boolean noAppointment = 
                apptDoctor.getText().trim().isEmpty() || 
                apptType.getText().trim().isEmpty() || 
                apptDate.getText().trim().isEmpty() || 
                storedReason.trim().isEmpty(); 
 
            if (noAppointment) { 
                JOptionPane.showMessageDialog( 
                    userPanel, 
                    "Please fill in all required fields first!", 
                    "No Appointment Found", 
                    JOptionPane.ERROR_MESSAGE 
                ); 
                return; // STOP – don’t open the reschedule screen 
            } 
 
            // IF APPOINTMENT EXISTS → Allow reschedule 
            cardLayout.show(mainPanel, "appointment"); 
 
            // Restore DOCTOR 
            doctorCombo.setSelectedItem(apptDoctor.getText().trim()); 
 
            // Restore TYPE 
            typeCombo.setSelectedItem(apptType.getText().trim()); 
 
            // Restore DATE 
            try { 
                SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy"); 
                String dateOnly = apptDate.getText().trim().split("—")[0].trim(); 
                Date d = sdf.parse(dateOnly); 
                dateChooser.setDate(d); 
            } catch (Exception ignore) {} 
 
            // Restore TIME safely 
            String dateText = apptDate.getText().trim(); 
 
            if (dateText.contains("—")) { 
                try { 
                    String[] parts = dateText.split("—"); 
                    String timePart = parts[1].trim(); // HH:MM AM/PM 
 
                    String[] timePieces = timePart.split(" "); // [HH:MM, AM/PM] 
                    String[] hm = timePieces[0].split(":"); // [HH, MM] 
 
                    hourCombo.setSelectedItem(hm[0]); 
                    minuteCombo.setSelectedItem(hm[1]); 
                    ampmCombo.setSelectedItem(timePieces[1]); 
 
                } catch (Exception ex) { 
                    System.out.println("Time parse failed: " + ex); 
                } 
            } 
 
            // Restore REASON 
            reasonArea.setText(storedReason); 
            reasonArea.setForeground(Color.BLACK); 
        }); 
     
    JButton cancelappt = new JButton(); 
    cancelappt.setFont(new Font("SansSerif", Font.BOLD, 18)); 
    cancelappt.setBounds(516, 683, 181, 41); 
    cancelappt.setBackground(Color.red); 
    userPanel.add(cancelappt); 
    cancelappt.setOpaque(false);  
    cancelappt.setFocusPainted(false); 
    cancelappt.setContentAreaFilled(false); 
    cancelappt.setBorder(new PillBorder(Color.BLACK, 3)); 
 
    cancelappt.setBorderPainted(false); 
     
    cancelappt.addMouseListener(new java.awt.event.MouseAdapter() { 
        @Override 
        public void mouseEntered(java.awt.event.MouseEvent e) { 
            cancelappt.setBorderPainted(true); 
            cancelappt.repaint(); 
        } 
         
        @Override 
        public void mouseExited(java.awt.event.MouseEvent e) { 
            cancelappt.setBorderPainted(false); 
            cancelappt.repaint(); 
        } 
    }); 
     
     
    cancelappt.addActionListener(e -> { 

        int choice = JOptionPane.showConfirmDialog( 
            userPanel, 
            "Are you sure you want to cancel your appointment?", 
            "Confirm Cancellation", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.WARNING_MESSAGE 
        ); 

        // If user clicked "NO", stop here 
        if (choice != JOptionPane.YES_OPTION) { 
            return; 
        } 

        // ========== USER CONFIRMED CANCELLATION ========== 

        // CLEAR SUMMARY LABELS 
        apptDoctor.setText(""); 
        apptType.setText(""); 
        apptDate.setText("          "); 
        apptTime.setText(""); 
        apptStatus.setText(""); 
        apptStatus.setIcon(null); 
 
        // CLEAR STORED REASON 
        storedReason = ""; 
 
        if (loggedInUser != null) { 
            loggedInUser.doctor = ""; 
            loggedInUser.type = ""; 
            loggedInUser.date = ""; 
            loggedInUser.time = ""; 
            loggedInUser.status = ""; 
            loggedInUser.reason = ""; 
            try { DBHelper.updateAccount(loggedInUser); } catch (Exception ex) { System.err.println("DB update failed: " + ex); } 
        } 
         
        // Reset all appointment fields (YOUR METHOD) 
        resetAppointmentFields( 
            doctorCombo, 
            typeCombo, 
            dateChooser, 
            hourCombo, 
            minuteCombo, 
            ampmCombo, 
            reasonArea 
        ); 

        // Send user back to user panel 
        cardLayout.show(mainPanel, "user"); 
    }); 
     
     
    // Back action 
    
     
    // ========================= 
    // BUTTON ACTIONS 
    // ========================= 
    btnNewButton.addActionListener(e -> cardLayout.show(mainPanel, "dashboard")); 
 
    Doctor_login.addActionListener(e -> cardLayout.show(mainPanel, "doctor")); 
    Admin_login.addActionListener(e -> cardLayout.show(mainPanel, "admin")); 
    createacc.addActionListener(e -> cardLayout.show(mainPanel, "account")); 
} 
  

// RESET APPOINTMENT FIELDS METHOD
private void resetAppointmentFields( JComboBox doctor, JComboBox type, com.toedter.calendar.JDateChooser date, JComboBox hour, JComboBox min, JComboBox ampm, JTextArea reason) { 

   doctor.setSelectedIndex(-1); 
    type.setSelectedIndex(-1); 
 
    date.setDate(null); 
    JTextField dateText = (JTextField) date.getDateEditor().getUiComponent(); 
    dateText.setText("Select Date"); 
    dateText.setForeground(Color.GRAY); 
 
    hour.setSelectedIndex(0); 
    min.setSelectedIndex(0); 
    ampm.setSelectedIndex(0); 
 
    reason.setText("Enter your reason here..."); 
    reason.setForeground(Color.GRAY); 
} 
 
 
private int countAppointmentsForDoctor(String doctorName) { 
    int count = 0; 
    for (UserAccount acc : accounts) { 
        if (acc.doctor != null && acc.doctor.equals(doctorName)) { 
            count++; 
        } 
    } 
    return count; 
} 
private void resetAllSlots() { 
    // SLOT 1 
    doctorNextAppt.setText(""); 
    doctorNextTime.setText(""); 
    doctorNextType.setText(""); 
    doctorNextPatient.setText(""); 
    DoctorNextMobile.setText(""); 
    DoctorNextStatus.setIcon(null); 
    DoctorNextStatus.setText(""); 
    confirmappt.setVisible(false); 
    readReasonDoctorBtn.setVisible(false); 
    doctorSelectedUser = null; 
 
    // SLOT 2 
     
    doctorNextPatient2.setText(""); 
    DoctorNextMobile2.setText(""); 
    DoctorNextStatus2.setIcon(null); 
    DoctorNextStatus2.setText(""); 
    confirmappt2.setVisible(false); 
    readReasonDoctorBtn2.setVisible(false); 
    doctorSelectedUser2 = null; 
 
    // SLOT 3 
     
    doctorNextPatient3.setText(""); 
    DoctorNextMobile3.setText(""); 
    DoctorNextStatus3.setIcon(null); 
    DoctorNextStatus3.setText(""); 
    confirmappt3.setVisible(false); 
    readReasonDoctorBtn3.setVisible(false); 
    doctorSelectedUser3 = null; 
 
    // SLOT 4 
    
    doctorNextPatient4.setText(""); 
    DoctorNextMobile4.setText(""); 
    DoctorNextStatus4.setIcon(null); 
    DoctorNextStatus4.setText(""); 
    confirmappt4.setVisible(false); 
    readReasonDoctorBtn4.setVisible(false); 
    doctorSelectedUser4 = null; 
} 
  

} 

 

class CapsuleBorder implements javax.swing.border.Border { private final Color color; public CapsuleBorder(Color color) { this.color = color; } 

@Override 
public Insets getBorderInsets(Component c) { 
    return new Insets(4, 12, 4, 12); 
} 
 
@Override 
public boolean isBorderOpaque() { 
    return false; 
} 
 
@Override 
public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) { 
    Graphics2D g2 = (Graphics2D) g.create(); 
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); 
    g2.setColor(color); 
    g2.setStroke(new BasicStroke(2)); 
    g2.drawRoundRect(x, y, width - 1, height - 1, height, height); // perfectly fits capsule 
    g2.dispose(); 
} 
  

} 
class CircleBorder implements javax.swing.border.Border { private final Color color; public CircleBorder(Color color) { this.color = color; } 

@Override 
public Insets getBorderInsets(Component c) { 
    return new Insets(4, 4, 4, 4); 
} 
 
@Override 
public boolean isBorderOpaque() { return false; } 
 
@Override 
public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) { 
    int diameter = Math.min(width, height) - 4; 
    Graphics2D g2 = (Graphics2D) g.create(); 
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); 
    g2.setColor(color); 
    g2.setStroke(new BasicStroke(3)); 
    g2.drawOval(x + 2, y + 2, diameter, diameter); 
    g2.dispose(); 
} 
  

} 

class PillBorder implements javax.swing.border.Border { private final Color color; private final int thickness; 

public PillBorder(Color color, int thickness) { 
    this.color = color; 
    this.thickness = thickness; 
} 
 
@Override 
public Insets getBorderInsets(Component c) { 
    return new Insets(thickness, thickness, thickness, thickness); 
} 
 
@Override 
public boolean isBorderOpaque() { 
    return false; 
} 
 
@Override 
public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) { 
    Graphics2D g2 = (Graphics2D) g.create(); 
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); 
    g2.setColor(color); 
    g2.setStroke(new BasicStroke(thickness)); 
 
    int arc = height;  
    g2.drawRoundRect(x + thickness/2, y + thickness/2,  
                     width - thickness, height - thickness,  
                     arc, arc); 
    g2.dispose(); 
} 
  

}
class UserAccount { String name = ""; String email; String patientMobile; String password; 

// Appointment data stored per user 
String doctor = ""; 
String type = ""; 
String date = ""; 
String time = ""; 
String status = ""; 
String reason = ""; 
  

} 
class SmoothBackArrow implements Icon { 

private Color color; 
 
public SmoothBackArrow(Color color) { 
    this.color = color; 
} 
 
@Override 
public int getIconWidth() { return 32; } 
@Override 
public int getIconHeight() { return 22; } 
 
@Override 
public void paintIcon(Component c, Graphics g, int x, int y) { 
 
    Graphics2D g2 = (Graphics2D) g.create(); 
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); 
    g2.setColor(color); 
    g2.setStroke(new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)); 
 
    int ax = x + 4;  // center horizontally 
    int ay = y + 11;  // center vertically 
 
    // Horizontal line (tail) 
    g2.drawLine(ax, ay, ax + 20, ay); 
 
    // Arrow head (EXACT match) 
    g2.drawLine(ax, ay, ax + 8, ay - 6);   // upper head 
    g2.drawLine(ax, ay, ax + 8, ay + 6);   // lower head 
 
    g2.dispose(); 
} 
  

}
