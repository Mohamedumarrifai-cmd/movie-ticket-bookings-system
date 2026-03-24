package view;

import controller.BookingController;
import model.Booking;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SeatSelectionView extends JFrame {
    private int showId, movieId, currentUserId=1;
    private String theaterName;
    private BookingController bc = new BookingController();
    private List<String> selectedSeats = new ArrayList<>();
    private JPanel seatsPanel;
    private JLabel totalLabel, seatsLabel;
    private double basePrice = 250.0;
    private Color P = new Color(230,70,70), B = new Color(20,20,30), A = new Color(60,60,70), S = P, BK = new Color(100,100,100);

    public SeatSelectionView(int showId, int movieId, String theaterName) {
        this.showId=showId; this.movieId=movieId; this.theaterName=theaterName;
        setTitle("Select Seats - "+theaterName); setSize(1100,750); setLocationRelativeTo(null); setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(B);

        // Title Bar
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(B); bar.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));
        JButton back = new JButton("← Back to Movie"); back.setForeground(Color.WHITE); back.setBackground(B); back.setBorderPainted(false);
        back.addActionListener(e->{new MovieDetailView(movieId);dispose();});
        JLabel title = new JLabel(theaterName); title.setFont(new Font("Arial",Font.BOLD,18)); title.setForeground(Color.WHITE);
        bar.add(back,"West"); bar.add(title,"Center");
        main.add(bar,"North");

        // Content
        JPanel content = new JPanel(new BorderLayout(20,20));
        content.setBackground(B); content.setBorder(BorderFactory.createEmptyBorder(20,30,30,30));

        // Screen
        JPanel screen = new JPanel(){protected void paintComponent(Graphics g){super.paintComponent(g);Graphics2D g2=(Graphics2D)g;g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);g2.setPaint(new GradientPaint(0,0,new Color(60,60,70),getWidth(),0,new Color(40,40,50)));g2.fillRoundRect(0,0,getWidth(),getHeight(),10,10);g2.setColor(new Color(255,255,255,50));g2.setFont(new Font("Arial",Font.BOLD,16));g2.drawString("SCREEN",getWidth()/2-40,getHeight()/2+5);}};
        screen.setPreferredSize(new Dimension(900,60)); screen.setBackground(B);
        content.add(screen,"North");

        // Legend
        JPanel legend = new JPanel(new FlowLayout(FlowLayout.CENTER,20,10)); legend.setBackground(B);
        String[][] leg = {{"Available",String.valueOf(A.getRGB())},{"Selected",String.valueOf(P.getRGB())},{"Booked",String.valueOf(BK.getRGB())}};
        for(String[] l:leg){JPanel p=new JPanel(new FlowLayout(FlowLayout.LEFT,5,0));p.setBackground(B);JPanel c=new JPanel();c.setBackground(l[1].equals(String.valueOf(A.getRGB()))?A:(l[1].equals(String.valueOf(P.getRGB()))?P:BK));c.setPreferredSize(new Dimension(20,20));JLabel t=new JLabel(l[0]);t.setForeground(Color.WHITE);p.add(c);p.add(t);legend.add(p);}

        // Seats
        seatsPanel = new JPanel(new GridBagLayout()); seatsPanel.setBackground(B);
        GridBagConstraints g = new GridBagConstraints(); g.insets=new Insets(5,5,5,5);
        String[] rows={"A","B","C","D","E","F","G","H"};
        for(int r=0;r<rows.length;r++){
            g.gridx=0; g.gridy=r;
            JLabel rl=new JLabel(rows[r]); rl.setForeground(Color.WHITE); rl.setPreferredSize(new Dimension(30,40));
            seatsPanel.add(rl,g);
            for(int s=1;s<=12;s++){
                g.gridx=s;
                String seat=rows[r]+s;
                JButton btn=new JButton(seat); btn.setFont(new Font("Arial",Font.PLAIN,10)); btn.setBackground(A); btn.setForeground(Color.WHITE);
                btn.setBorderPainted(false); btn.setPreferredSize(new Dimension(45,40));
                btn.addActionListener(e->{if(selectedSeats.contains(seat)){selectedSeats.remove(seat);btn.setBackground(A);}else{selectedSeats.add(seat);btn.setBackground(P);}updateTotal();});
                seatsPanel.add(btn,g);
            }
        }
        JScrollPane sp=new JScrollPane(seatsPanel); sp.setBackground(B); sp.setBorder(null);
        JPanel seatContainer=new JPanel(new BorderLayout()); seatContainer.add(legend,"North"); seatContainer.add(sp,"Center");
        content.add(seatContainer,"Center");

        // Bottom Panel
        JPanel bottom = new JPanel(new BorderLayout()); bottom.setBackground(B); bottom.setBorder(BorderFactory.createEmptyBorder(20,0,0,0));
        JPanel info=new JPanel(new FlowLayout(FlowLayout.LEFT)); info.setBackground(B);
        seatsLabel=new JLabel("Selected Seats: 0"); seatsLabel.setForeground(Color.LIGHT_GRAY);
        info.add(seatsLabel);
        totalLabel=new JLabel("Total: RS:0"); totalLabel.setFont(new Font("Arial",Font.BOLD,18)); totalLabel.setForeground(Color.WHITE);
        JButton proceed=new JButton("PROCEED TO PAYMENT"); proceed.setFont(new Font("Arial",Font.BOLD,14)); proceed.setBackground(P); proceed.setForeground(Color.WHITE);
        proceed.setBorderPainted(false); proceed.setPreferredSize(new Dimension(200,45));
        proceed.addActionListener(e->proceed());
        bottom.add(info,"West"); bottom.add(totalLabel,"Center"); bottom.add(proceed,"East");
        content.add(bottom,"South");

        main.add(content,"Center");
        setContentPane(main);
        setVisible(true);
        loadBooked();
    }

    private void loadBooked(){
        SwingUtilities.invokeLater(()->{
            try{
                List<String> booked=bc.getBookedSeats(showId);
                if(booked!=null && seatsPanel!=null)
                    for(Component c:seatsPanel.getComponents())
                        if(c instanceof JButton && booked.contains(((JButton)c).getText()))
                        {c.setBackground(BK); c.setEnabled(false);}
            }catch(Exception e){e.printStackTrace();}
        });
    }

    private void updateTotal(){
        double total=selectedSeats.size()*basePrice;
        totalLabel.setText("Total: RS:"+total);
        seatsLabel.setText("Selected Seats: "+selectedSeats.size());
    }

    private void proceed(){
        if(selectedSeats.isEmpty()){JOptionPane.showMessageDialog(this,"Please select at least one seat");return;}
        double total=selectedSeats.size()*basePrice;
        String seats=String.join(", ",selectedSeats);
        if(JOptionPane.showConfirmDialog(this,"📽️ Booking Details:\n\nTheater: "+theaterName+"\nSeats: "+seats+"\nNumber: "+selectedSeats.size()+"\nPrice/Seat: RS:"+basePrice+"\n────────────────────\nTotal: RS:"+total+"\n\nProceed?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            JDialog proc=new JDialog(this,"Processing",true); proc.setSize(300,120); proc.setLocationRelativeTo(this);
            JPanel p=new JPanel(new BorderLayout()); p.setBackground(B); p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
            JLabel lbl=new JLabel("⏳ Creating booking...",SwingConstants.CENTER); lbl.setForeground(Color.WHITE);
            JProgressBar bar=new JProgressBar(); bar.setIndeterminate(true); bar.setForeground(P);
            p.add(lbl,"Center"); p.add(bar,"South"); proc.add(p);
            new SwingWorker<Boolean,Void>(){
                protected Boolean doInBackground() throws Exception{Thread.sleep(1500); return bc.bookSeats(currentUserId,showId,selectedSeats,total);}
                protected void done(){
                    proc.dispose();
                    try{if(get()){
                        List<Booking> bk=bc.getUserBookings(currentUserId);
                        if(!bk.isEmpty()) new PaymentView(bk.get(0).getBookingId(),total,showId,movieId);
                        else new DashboardView();
                        dispose();
                    }else JOptionPane.showMessageDialog(SeatSelectionView.this,"Booking failed. Seats may be taken.","Error",JOptionPane.ERROR_MESSAGE);
                    }catch(Exception ex){JOptionPane.showMessageDialog(SeatSelectionView.this,"Error during booking","Error",JOptionPane.ERROR_MESSAGE);}
                }
            }.execute();
            proc.setVisible(true);
        }
    }
}