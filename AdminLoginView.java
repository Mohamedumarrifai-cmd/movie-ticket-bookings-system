package view;

import controller.AdminController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class AdminLoginView extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private AdminController ac = new AdminController();
    private Color P = new Color(230,70,70), B = new Color(20,20,30);

    public AdminLoginView() {
        try {
            setTitle("Admin Login - Popcorn");
            setSize(400,500);
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);

            JPanel main = new JPanel(new GridBagLayout());
            main.setBackground(B);
            main.setBorder(BorderFactory.createEmptyBorder(30,40,30,40));
            GridBagConstraints g = new GridBagConstraints();
            g.fill = GridBagConstraints.HORIZONTAL;
            g.insets = new Insets(5,0,5,0);

            JLabel logo = new JLabel("👑 ADMIN PANEL");
            logo.setFont(new Font("Arial",Font.BOLD,28));
            logo.setForeground(P);
            g.gridx=0; g.gridy=0; g.gridwidth=2; g.insets=new Insets(0,0,20,0);
            main.add(logo,g);

            JLabel welcome = new JLabel("Admin Access Only");
            welcome.setFont(new Font("Arial",Font.BOLD,16));
            welcome.setForeground(Color.WHITE);
            g.gridy=1; g.insets=new Insets(0,0,30,0);
            main.add(welcome,g);

            JLabel emailLbl = new JLabel("Email Address");
            emailLbl.setFont(new Font("Arial",Font.BOLD,12));
            emailLbl.setForeground(new Color(150,150,150));
            g.gridy=2; g.insets=new Insets(5,0,2,0);
            main.add(emailLbl,g);

            emailField = new JTextField(20);
            styleField(emailField, "admin@popcorn.com", false);
            g.gridy=3; g.insets=new Insets(0,0,15,0);
            main.add(emailField,g);

            JLabel passLbl = new JLabel("Password");
            passLbl.setFont(new Font("Arial",Font.BOLD,12));
            passLbl.setForeground(new Color(150,150,150));
            g.gridy=4; g.insets=new Insets(5,0,2,0);
            main.add(passLbl,g);

            passwordField = new JPasswordField(20);
            styleField(passwordField, "Enter your password", true);
            g.gridy=5; g.insets=new Insets(0,0,25,0);
            main.add(passwordField,g);

            JButton login = new JButton("ADMIN LOGIN");
            login.setFont(new Font("Arial",Font.BOLD,14));
            login.setBackground(P); login.setForeground(Color.WHITE);
            login.setBorderPainted(false); login.setFocusPainted(false);
            login.setCursor(new Cursor(Cursor.HAND_CURSOR));
            login.setPreferredSize(new Dimension(200,45));
            login.addActionListener(e->login());
            g.gridy=6; g.insets=new Insets(0,0,15,0);
            main.add(login,g);

            JLabel back = new JLabel("← Back to User Login");
            back.setFont(new Font("Arial",Font.PLAIN,12));
            back.setForeground(new Color(150,150,150));
            back.setCursor(new Cursor(Cursor.HAND_CURSOR));
            back.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent e){
                    try {
                        new LoginView();
                        dispose();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(AdminLoginView.this,
                                "Error opening login: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                public void mouseEntered(java.awt.event.MouseEvent e){back.setForeground(P);}
                public void mouseExited(java.awt.event.MouseEvent e){back.setForeground(new Color(150,150,150));}
            });
            g.gridy=7; g.insets=new Insets(0,0,5,0);
            main.add(back,g);

            setContentPane(main);
            setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Error initializing Admin Login: " + e.getMessage(),
                    "Initialization Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void login() {
        try {
            String email = emailField.getText();
            String pass = new String(passwordField.getPassword());

            if(email.isEmpty() || email.equals("admin@popcorn.com")){
                JOptionPane.showMessageDialog(this,"Please enter admin email","Error",JOptionPane.WARNING_MESSAGE);
                return;
            }
            if(pass.isEmpty() || pass.equals("Enter your password")){
                JOptionPane.showMessageDialog(this,"Please enter admin password","Error",JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                if(ac.adminLogin(email,pass)){
                    JOptionPane.showMessageDialog(this,"Admin login successful!","Success",JOptionPane.INFORMATION_MESSAGE);
                    try {
                        new AdminDashboardView();
                        dispose();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(this,
                                "Error opening dashboard: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }else{
                    JOptionPane.showMessageDialog(this,
                            "Invalid admin credentials!\nEmail: admin@popcorn.com\nPassword: admin123",
                            "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Database error: " + ex.getMessage(),
                        "Database Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Unexpected error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void styleField(JComponent field, String placeholder, boolean isPassword) {
        try {
            field.setFont(new Font("Arial",Font.PLAIN,14));
            field.setBackground(new Color(40,40,50));
            field.setForeground(Color.GRAY);
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(60,60,70)),
                    BorderFactory.createEmptyBorder(12,15,12,15)
            ));

            if(isPassword){
                JPasswordField pf = (JPasswordField)field;
                pf.setEchoChar((char)0);
                pf.setText(placeholder);
                pf.addFocusListener(new FocusAdapter(){
                    public void focusGained(FocusEvent e){
                        try {
                            if(String.valueOf(pf.getPassword()).equals(placeholder)){
                                pf.setText("");
                                pf.setEchoChar('●');
                                pf.setForeground(Color.WHITE);
                            }
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                    public void focusLost(FocusEvent e){
                        try {
                            if(pf.getPassword().length==0){
                                pf.setEchoChar((char)0);
                                pf.setText(placeholder);
                                pf.setForeground(Color.GRAY);
                            }
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                });
            }else{
                JTextField tf = (JTextField)field;
                tf.setText(placeholder);
                tf.addFocusListener(new FocusAdapter(){
                    public void focusGained(FocusEvent e){
                        try {
                            if(tf.getText().equals(placeholder)){
                                tf.setText("");
                                tf.setForeground(Color.WHITE);
                            }
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                    public void focusLost(FocusEvent e){
                        try {
                            if(tf.getText().isEmpty()){
                                tf.setText(placeholder);
                                tf.setForeground(Color.GRAY);
                            }
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                });
            }
        } catch (Exception e) {
            System.err.println("Error styling field: " + e.getMessage());
            e.printStackTrace();
        }
    }
}