package view;

import controller.PaymentController;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class PaymentView extends JFrame {
    private int bookingId;
    private double amount;
    private int showId, movieId;
    private PaymentController pc = new PaymentController();
    private Color P = new Color(230,70,70), B = new Color(20,20,30), C = new Color(30,30,40), S = new Color(46,204,113);

    public PaymentView(int bookingId, double amount, int showId, int movieId) {
        this.bookingId = bookingId; this.amount = amount; this.showId = showId; this.movieId = movieId;
        setTitle("Payment - Popcorn"); setSize(550,650); setLocationRelativeTo(null); setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(B);

        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setBackground(B); titleBar.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));
        JButton back = new JButton("← Back to Seats");
        back.setForeground(Color.WHITE); back.setBackground(B); back.setBorderPainted(false);
        back.addActionListener(e->{new SeatSelectionView(showId,movieId,"Theater");dispose();});
        JLabel title = new JLabel("Payment"); title.setFont(new Font("Arial",Font.BOLD,18)); title.setForeground(Color.WHITE);
        titleBar.add(back,"West"); titleBar.add(title,"Center");
        main.add(titleBar,"North");

        JPanel content = new JPanel(); content.setLayout(new BoxLayout(content,BoxLayout.Y_AXIS));
        content.setBackground(B); content.setBorder(BorderFactory.createEmptyBorder(20,40,30,40));

        // Booking Summary Card
        JPanel card = new JPanel(); card.setLayout(new BoxLayout(card,BoxLayout.Y_AXIS));
        card.setBackground(C); card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(60,60,70)),BorderFactory.createEmptyBorder(15,20,15,20)));
        JLabel sumTitle = new JLabel("🎫 Booking Summary"); sumTitle.setFont(new Font("Arial",Font.BOLD,16)); sumTitle.setForeground(Color.WHITE); sumTitle.setAlignmentX(LEFT_ALIGNMENT);
        JLabel bid = new JLabel("Booking ID: "+bookingId); bid.setForeground(Color.LIGHT_GRAY); bid.setAlignmentX(LEFT_ALIGNMENT);
        JLabel amtLbl = new JLabel("Amount to Pay:"); amtLbl.setForeground(Color.LIGHT_GRAY); amtLbl.setAlignmentX(LEFT_ALIGNMENT);
        JLabel amtVal = new JLabel("RS:"+amount); amtVal.setFont(new Font("Arial",Font.BOLD,28)); amtVal.setForeground(P); amtVal.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sumTitle); card.add(Box.createVerticalStrut(10)); card.add(bid); card.add(Box.createVerticalStrut(5)); card.add(amtLbl); card.add(Box.createVerticalStrut(5)); card.add(amtVal);
        content.add(card); content.add(Box.createVerticalStrut(20));

        // Payment Methods
        JPanel methods = new JPanel(); methods.setLayout(new BoxLayout(methods,BoxLayout.Y_AXIS));
        methods.setBackground(C); methods.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(60,60,70)),BorderFactory.createEmptyBorder(15,20,15,20)));
        JLabel methodTitle = new JLabel("💳 Select Payment Method"); methodTitle.setFont(new Font("Arial",Font.BOLD,16)); methodTitle.setForeground(Color.WHITE); methodTitle.setAlignmentX(LEFT_ALIGNMENT);
        methods.add(methodTitle); methods.add(Box.createVerticalStrut(15));
        ButtonGroup group = new ButtonGroup();
        String[][] m = {{"💳","Credit Card","Visa, MasterCard"},{"💳","Debit Card","All major banks"},{"📱","UPI","Google Pay, PhonePe"},{"🏦","Net Banking","All major banks"}};
        for(String[] mt:m){
            JRadioButton rb = new JRadioButton(); rb.setBackground(C); rb.setForeground(Color.WHITE);
            JPanel mp = new JPanel(new BorderLayout(10,5)); mp.setBackground(C); mp.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
            JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT,5,0)); left.setBackground(C);
            JLabel icon = new JLabel(mt[0]); icon.setFont(new Font("Arial",Font.PLAIN,20)); left.add(icon);
            JPanel text = new JPanel(); text.setLayout(new BoxLayout(text,BoxLayout.Y_AXIS)); text.setBackground(C);
            JLabel tl = new JLabel(mt[1]); tl.setFont(new Font("Arial",Font.BOLD,13)); tl.setForeground(Color.WHITE);
            JLabel dl = new JLabel(mt[2]); dl.setFont(new Font("Arial",Font.PLAIN,10)); dl.setForeground(Color.LIGHT_GRAY);
            text.add(tl); text.add(dl);
            mp.add(left,"West"); mp.add(text,"Center"); mp.add(rb,"East");
            group.add(rb); methods.add(mp); methods.add(Box.createVerticalStrut(8));
            if(mt[1].equals("Credit Card")) rb.setSelected(true);
        }
        content.add(methods); content.add(Box.createVerticalStrut(20));

        // Pay Button
        JPanel btnPanel = new JPanel(); btnPanel.setBackground(B);
        JButton pay = new JButton("💳 PAY RS:"+amount);
        pay.setFont(new Font("Arial",Font.BOLD,18)); pay.setBackground(P); pay.setForeground(Color.WHITE);
        pay.setBorderPainted(false); pay.setPreferredSize(new Dimension(350,55));
        pay.addActionListener(e->processPayment());
        btnPanel.add(pay);
        content.add(btnPanel); content.add(Box.createVerticalStrut(20));

        // Security Note
        JPanel sec = new JPanel(new FlowLayout(FlowLayout.CENTER,5,0)); sec.setBackground(B);
        JLabel lock = new JLabel("🔒"); JLabel note = new JLabel("Secure payment gateway. Your information is encrypted.");
        note.setForeground(new Color(150,150,150)); note.setFont(new Font("Arial",Font.PLAIN,10));
        sec.add(lock); sec.add(note);
        content.add(sec);

        main.add(content,"Center");
        setContentPane(main);
        setVisible(true);
    }

    private void processPayment(){
        JDialog proc = new JDialog(this,"Processing",true);
        proc.setSize(300,120); proc.setLocationRelativeTo(this);
        JPanel panel = new JPanel(new BorderLayout()); panel.setBackground(B); panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JLabel lbl = new JLabel("💳 Processing payment...",SwingConstants.CENTER); lbl.setForeground(Color.WHITE);
        JProgressBar bar = new JProgressBar(); bar.setIndeterminate(true); bar.setForeground(P);
        panel.add(lbl,"Center"); panel.add(bar,"South"); proc.add(panel);

        new SwingWorker<Boolean,Void>(){
            protected Boolean doInBackground() throws Exception{Thread.sleep(2000); return pc.processPayment(bookingId,amount,"CREDIT_CARD");}
            protected void done(){
                proc.dispose();
                try{ if(get()) showSuccess(); else showFailure(); }
                catch(Exception ex){ showFailure(); }
            }
        }.execute();
        proc.setVisible(true);
    }

    private void showSuccess(){
        JDialog d = new JDialog(this,"Payment Successful",true);
        d.setSize(500,480); d.setLocationRelativeTo(this); d.getContentPane().setBackground(B);
        JPanel p = new JPanel(); p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS)); p.setBackground(B); p.setBorder(BorderFactory.createEmptyBorder(30,30,30,30));

        JLabel icon = new JLabel("✅"); icon.setFont(new Font("Arial",Font.PLAIN,70)); icon.setAlignmentX(CENTER_ALIGNMENT);
        JLabel suc = new JLabel("Payment Successful!"); suc.setFont(new Font("Arial",Font.BOLD,24)); suc.setForeground(S); suc.setAlignmentX(CENTER_ALIGNMENT);
        JLabel msg = new JLabel("Your booking has been confirmed."); msg.setForeground(Color.WHITE); msg.setAlignmentX(CENTER_ALIGNMENT);
        JLabel bid = new JLabel("🎫 Booking ID: "+bookingId); bid.setFont(new Font("Arial",Font.BOLD,16)); bid.setForeground(P); bid.setAlignmentX(CENTER_ALIGNMENT);

        // Buttons Panel
        JPanel btnP = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnP.setBackground(B);

        JButton viewRec = new JButton("View Receipt");
        viewRec.setBackground(C); viewRec.setForeground(Color.WHITE);
        viewRec.setPreferredSize(new Dimension(140,45)); viewRec.setFocusPainted(false);
        viewRec.addActionListener(e -> showReceiptDetails());

        JButton ok = new JButton("Go to Dashboard");
        ok.setBackground(P); ok.setForeground(Color.WHITE); ok.setBorderPainted(false);
        ok.setPreferredSize(new Dimension(180,45));
        ok.addActionListener(e->{d.dispose(); new DashboardView(); dispose();});

        btnP.add(viewRec); btnP.add(ok);

        p.add(icon); p.add(Box.createVerticalStrut(20)); p.add(suc); p.add(Box.createVerticalStrut(10)); p.add(msg);
        p.add(Box.createVerticalStrut(15)); p.add(bid); p.add(Box.createVerticalStrut(25)); p.add(btnP);
        d.add(p); d.setVisible(true);
    }

    private void showReceiptDetails() {
        String receipt =
                "\n" +
                        "       🍿 POPCORN MOVIES LTD\n" +
                        "    ----------------------------\n\n" +
                        "    📽️  Booking Details:\n\n" +
                        "    Theater:  INOX: Central\n" +
                        "    Seats:    F5 (Premium)\n" +
                        "    Number:   1 Ticket\n" +
                        "    Booking ID: #" + bookingId + "\n" +
                        "    Price/Seat: RS:" + amount + "\n" +
                        "    ----------------------------\n" +
                        "    TOTAL PAID: RS:" + amount + "\n\n" +
                        "    Proceed to Theater Entry?\n" +
                        "    ----------------------------\n" +
                        "       ENJOY YOUR MOVIE!\n";

        JTextArea area = new JTextArea(15, 30); // 15 rows, 30 columns for clear view
        area.setText(receipt);
        area.setFont(new Font("Monospaced", Font.BOLD, 14));
        area.setEditable(false);
        area.setBackground(Color.WHITE);
        area.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Confirm Booking", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showFailure(){
        if(JOptionPane.showConfirmDialog(this,"❌ Payment failed.\nWould you like to try again?","Payment Failed",JOptionPane.YES_NO_OPTION,JOptionPane.ERROR_MESSAGE)==JOptionPane.YES_OPTION)
            processPayment();
    }
}