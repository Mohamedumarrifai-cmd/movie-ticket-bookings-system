package view;

import controller.AuthController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class LoginView extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private AuthController ac = new AuthController();
    private Color P = new Color(230,70,70), B = new Color(20,20,30);

    public LoginView() {
        setTitle("Popcorn - Login");
        setSize(400,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new GridBagLayout());
        main.setBackground(B);
        main.setBorder(BorderFactory.createEmptyBorder(30,40,30,40));
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5,0,5,0);

        JLabel logo = new JLabel("🍿 POPCORN");
        logo.setFont(new Font("Arial",Font.BOLD,32));
        logo.setForeground(P);
        g.gridx=0; g.gridy=0; g.gridwidth=2;
        main.add(logo,g);

        JLabel welcome = new JLabel("Welcome back!");
        welcome.setFont(new Font("Arial",Font.BOLD,18));
        welcome.setForeground(Color.WHITE);
        g.gridy=1; g.insets=new Insets(20,0,30,0);
        main.add(welcome,g);

        emailField = new JTextField(20);
        styleField(emailField, "Enter your email", false);
        g.gridy=2; g.insets=new Insets(5,0,5,0);
        main.add(emailField,g);

        passwordField = new JPasswordField(20);
        styleField(passwordField, "Enter your password", true);
        g.gridy=3;
        main.add(passwordField,g);

        JLabel forgot = new JLabel("Forgot password?");
        forgot.setForeground(P); forgot.setCursor(new Cursor(Cursor.HAND_CURSOR));
        g.gridy=4; g.insets=new Insets(5,0,20,0);
        main.add(forgot,g);

        JButton login = new JButton("LOGIN");
        login.setFont(new Font("Arial",Font.BOLD,14));
        login.setBackground(P); login.setForeground(Color.WHITE);
        login.setBorderPainted(false); login.setFocusPainted(false);
        login.setCursor(new Cursor(Cursor.HAND_CURSOR));
        login.setPreferredSize(new Dimension(200,45));
        login.addActionListener(e->login());
        g.gridy=5; g.insets=new Insets(0,0,15,0);
        main.add(login,g);

        JLabel register = new JLabel("Don't have an account? Sign up");
        register.setForeground(new Color(150,150,150));
        register.setCursor(new Cursor(Cursor.HAND_CURSOR));
        register.addMouseListener(new java.awt.event.MouseAdapter(){public void mouseClicked(java.awt.event.MouseEvent e){new RegisterView();dispose();}});
        g.gridy=6; g.insets=new Insets(0,0,10,0);
        main.add(register,g);

        JLabel admin = new JLabel("👑 Admin Login");
        admin.setForeground(P); admin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        admin.addMouseListener(new java.awt.event.MouseAdapter(){public void mouseClicked(java.awt.event.MouseEvent e){new AdminLoginView();dispose();}});
        g.gridy=7;
        main.add(admin,g);

        setContentPane(main);
        setVisible(true);
    }

    private void login() {
        String email = emailField.getText();
        String pass = new String(passwordField.getPassword());

        if(email.isEmpty() || email.equals("Enter your email")){
            JOptionPane.showMessageDialog(this,"Please enter your email");
            return;
        }
        if(pass.isEmpty() || pass.equals("Enter your password")){
            JOptionPane.showMessageDialog(this,"Please enter your password");
            return;
        }

        if(ac.login(email,pass)){
            JOptionPane.showMessageDialog(this,"Login successful!");
            new DashboardView();
            dispose();
        }else{
            JOptionPane.showMessageDialog(this,"Invalid email or password","Login Failed",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void styleField(JComponent field, String placeholder, boolean isPassword) {
        field.setFont(new Font("Arial",Font.PLAIN,14));
        field.setBackground(new Color(40,40,50));
        field.setForeground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60,60,70)),
                BorderFactory.createEmptyBorder(12,15,12,15)
        ));

        if(isPassword){
            JPasswordField pf = (JPasswordField)field;
            pf.setEchoChar((char)0);
            pf.setText(placeholder);
            pf.setForeground(Color.GRAY);
            pf.addFocusListener(new FocusAdapter(){
                public void focusGained(FocusEvent e){
                    if(String.valueOf(pf.getPassword()).equals(placeholder)){pf.setText("");pf.setEchoChar('●');pf.setForeground(Color.WHITE);}
                }
                public void focusLost(FocusEvent e){
                    if(pf.getPassword().length==0){pf.setEchoChar((char)0);pf.setText(placeholder);pf.setForeground(Color.GRAY);}
                }
            });
        }else{
            JTextField tf = (JTextField)field;
            tf.setText(placeholder);
            tf.setForeground(Color.GRAY);
            tf.addFocusListener(new FocusAdapter(){
                public void focusGained(FocusEvent e){
                    if(tf.getText().equals(placeholder)){tf.setText("");tf.setForeground(Color.WHITE);}
                }
                public void focusLost(FocusEvent e){
                    if(tf.getText().isEmpty()){tf.setText(placeholder);tf.setForeground(Color.GRAY);}
                }
            });
        }
    }
}