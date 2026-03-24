package view;

import controller.AuthController;
import controller.UserController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class RegisterView extends JFrame {
    private JTextField nameField, emailField, phoneField;
    private JPasswordField passField, confirmField;
    private AuthController ac = new AuthController();
    private UserController uc = new UserController();
    private Color P = new Color(230,70,70), B = new Color(20,20,30), F = new Color(40,40,50), L = new Color(200,200,200), W = Color.WHITE;

    public RegisterView() {
        setTitle("POPCORN - Create Account");
        setSize(500,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(B);
        main.setBorder(BorderFactory.createLineBorder(new Color(60,60,70),1));

        // Top Bar
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(B); top.setBorder(BorderFactory.createEmptyBorder(15,20,10,20));
        JLabel logo = new JLabel("POPCORN"); logo.setFont(new Font("Arial",Font.BOLD,24)); logo.setForeground(P);
        JButton close = new JButton("×"); close.setFont(new Font("Arial",Font.BOLD,20)); close.setForeground(W);
        close.setBackground(B); close.setBorderPainted(false); close.addActionListener(e->System.exit(0));
        top.add(logo,"West"); top.add(close,"East");
        main.add(top,"North");

        // Form Panel
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(B); form.setBorder(BorderFactory.createEmptyBorder(30,50,30,50));
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(8,5,8,5);

        JLabel title = new JLabel("Create your account");
        title.setFont(new Font("Arial",Font.BOLD,24)); title.setForeground(W);
        g.gridx=0; g.gridy=0; g.gridwidth=2; g.insets=new Insets(0,5,25,5);
        form.add(title,g);
        g.gridwidth=1; g.insets=new Insets(8,5,8,5);

        String[][] fields = {{"Full Name:","Enter your full name"},{"Email:","Enter your email address"},{"Phone:","Enter your phone number"}};
        JTextField[] textFields = {nameField=new JTextField(15), emailField=new JTextField(15), phoneField=new JTextField(15)};
        for(int i=0;i<fields.length;i++){
            JLabel lbl = new JLabel(fields[i][0]); lbl.setFont(new Font("Arial",Font.BOLD,14)); lbl.setForeground(L);
            g.gridx=0; g.gridy=i+1; form.add(lbl,g);
            styleField(textFields[i], fields[i][1], false);
            g.gridx=1; form.add(textFields[i],g);
        }

        passField = new JPasswordField(15); confirmField = new JPasswordField(15);
        JLabel passLbl = new JLabel("Password:"); passLbl.setFont(new Font("Arial",Font.BOLD,14)); passLbl.setForeground(L);
        g.gridx=0; g.gridy=4; form.add(passLbl,g);
        styleField(passField, "Create a password", true);
        g.gridx=1; form.add(passField,g);

        JLabel confLbl = new JLabel("Confirm:"); confLbl.setFont(new Font("Arial",Font.BOLD,14)); confLbl.setForeground(L);
        g.gridx=0; g.gridy=5; form.add(confLbl,g);
        styleField(confirmField, "Re-enter your password", true);
        g.gridx=1; form.add(confirmField,g);

        JButton register = new JButton("CREATE ACCOUNT");
        register.setFont(new Font("Arial",Font.BOLD,16)); register.setBackground(P); register.setForeground(W);
        register.setBorderPainted(false); register.setPreferredSize(new Dimension(250,45));
        register.addActionListener(e->register());
        g.gridx=0; g.gridy=6; g.gridwidth=2; g.insets=new Insets(25,5,10,5);
        form.add(register,g);
        main.add(form,"Center");

        // Bottom Panel
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setBackground(B); bottom.setBorder(BorderFactory.createEmptyBorder(10,0,25,0));
        JLabel login = new JLabel("Already have an account? Login");
        login.setFont(new Font("Arial",Font.PLAIN,14)); login.setForeground(new Color(150,150,150));
        login.setCursor(new Cursor(Cursor.HAND_CURSOR));
        login.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent e){new LoginView();dispose();}
            public void mouseEntered(java.awt.event.MouseEvent e){login.setForeground(P);}
            public void mouseExited(java.awt.event.MouseEvent e){login.setForeground(new Color(150,150,150));}
        });
        bottom.add(login);
        main.add(bottom,"South");

        setContentPane(main);
        setVisible(true);
    }

    private void styleField(JComponent field, String placeholder, boolean isPass){
        field.setFont(new Font("Arial",Font.PLAIN,14));
        field.setBackground(F); field.setForeground(Color.GRAY);
        field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(60,60,70)),BorderFactory.createEmptyBorder(10,12,10,12)));

        if(isPass){
            JPasswordField pf = (JPasswordField)field;
            pf.setEchoChar((char)0); pf.setText(placeholder);
            pf.addFocusListener(new FocusAdapter(){
                public void focusGained(FocusEvent e){if(String.valueOf(pf.getPassword()).equals(placeholder)){pf.setText("");pf.setEchoChar('●');pf.setForeground(W);}}
                public void focusLost(FocusEvent e){if(pf.getPassword().length==0){pf.setEchoChar((char)0);pf.setText(placeholder);pf.setForeground(Color.GRAY);}}
            });
        }else{
            JTextField tf = (JTextField)field;
            tf.setText(placeholder);
            tf.addFocusListener(new FocusAdapter(){
                public void focusGained(FocusEvent e){if(tf.getText().equals(placeholder)){tf.setText("");tf.setForeground(W);}}
                public void focusLost(FocusEvent e){if(tf.getText().isEmpty()){tf.setText(placeholder);tf.setForeground(Color.GRAY);}}
            });
        }
    }

    private void register(){
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String pass = new String(passField.getPassword());
        String confirm = new String(confirmField.getPassword());

        if(name.isEmpty() || name.equals("Enter your full name")){JOptionPane.showMessageDialog(this,"Please enter your name!");return;}
        if(email.isEmpty() || email.equals("Enter your email address")){JOptionPane.showMessageDialog(this,"Please enter your email!");return;}
        if(phone.isEmpty() || phone.equals("Enter your phone number")){JOptionPane.showMessageDialog(this,"Please enter your phone number!");return;}
        if(pass.isEmpty() || pass.equals("Create a password")){JOptionPane.showMessageDialog(this,"Please enter a password!");return;}

        if(!uc.validateRegistration(name,email,pass,phone)){
            JOptionPane.showMessageDialog(this,"Please check your input values:\n- Name is required\n- Valid email format\n- Password at least 6 characters\n- Valid 10-digit phone number","Validation Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(!pass.equals(confirm)){JOptionPane.showMessageDialog(this,"Passwords do not match!","Validation Error",JOptionPane.ERROR_MESSAGE);return;}

        if(ac.register(name,email,pass,phone)){
            JOptionPane.showMessageDialog(this,"Account created successfully! Please login.","Success",JOptionPane.INFORMATION_MESSAGE);
            new LoginView(); dispose();
        }else{
            JOptionPane.showMessageDialog(this,"Registration failed. Email may already exist.","Registration Failed",JOptionPane.ERROR_MESSAGE);
        }
    }
}