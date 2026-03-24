package view;

import controller.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MovieDetailView extends JFrame {
    private int movieId;
    private Color P = new Color(230,70,70), B = new Color(20,20,30), C = new Color(30,30,40);
    private Color M = new Color(52,152,219), A = new Color(46,204,113), E = new Color(241,196,15), N = new Color(155,89,182);

    public MovieDetailView(int movieId) {
        this.movieId = movieId;
        Movie movie = new MovieController().getMovieDetails(movieId);
        if(movie==null) return;
        setTitle(movie.getTitle()); setSize(1000,700); setLocationRelativeTo(null); setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(B);

        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setBackground(B); titleBar.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));
        JButton back = new JButton("← Back to Dashboard");
        back.setForeground(Color.WHITE); back.setBackground(B); back.setBorderPainted(false);
        back.addActionListener(e->{new DashboardView();dispose();});
        titleBar.add(back,"West");
        main.add(titleBar,"North");

        JPanel content = new JPanel(new BorderLayout(20,20));
        content.setBackground(B); content.setBorder(BorderFactory.createEmptyBorder(20,30,30,30));

        // Left Panel
        JPanel left = new JPanel(); left.setLayout(new BoxLayout(left,BoxLayout.Y_AXIS)); left.setBackground(B);
        left.setBorder(BorderFactory.createEmptyBorder(0,0,0,20));
        JPanel poster = new JPanel(){protected void paintComponent(Graphics g){super.paintComponent(g);Graphics2D g2=(Graphics2D)g;g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);g2.setPaint(new GradientPaint(0,0,new Color(80,60,120),getWidth(),getHeight(),new Color(120,80,180)));g2.fillRoundRect(0,0,getWidth(),getHeight(),15,15);g2.setColor(Color.WHITE);g2.setFont(new Font("Arial",Font.BOLD,60));g2.drawString("🎬",getWidth()/2-30,getHeight()/2+15);}};
        poster.setPreferredSize(new Dimension(300,400)); poster.setMaximumSize(new Dimension(300,400)); poster.setAlignmentX(CENTER_ALIGNMENT);
        JLabel titleLbl = new JLabel(movie.getTitle()); titleLbl.setFont(new Font("Arial",Font.BOLD,22)); titleLbl.setForeground(Color.WHITE); titleLbl.setAlignmentX(CENTER_ALIGNMENT);
        JPanel info = new JPanel(new GridLayout(0,1,5,10)); info.setBackground(B); info.setBorder(BorderFactory.createEmptyBorder(15,10,10,10));
        addRow(info,"⏱️ Duration:",movie.getDuration()); addRow(info,"📅 Release Date:",movie.getReleaseDate()); addRow(info,"⭐ Rating:","4.5/5");
        addRow(info,"🎭 Genre:","Action, Adventure"); addRow(info,"💰 Price:","RS:250 onwards");
        left.add(poster); left.add(Box.createVerticalStrut(15)); left.add(titleLbl); left.add(Box.createVerticalStrut(10)); left.add(info);

        // Right Panel - Showtimes
        JPanel right = new JPanel(); right.setLayout(new BoxLayout(right,BoxLayout.Y_AXIS)); right.setBackground(C); right.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JLabel stitle = new JLabel("Select Show Time"); stitle.setFont(new Font("Arial",Font.BOLD,20)); stitle.setForeground(Color.WHITE); stitle.setAlignmentX(LEFT_ALIGNMENT);
        JLabel sdate = new JLabel("Today, "+java.time.LocalDate.now()); sdate.setForeground(Color.LIGHT_GRAY); sdate.setAlignmentX(LEFT_ALIGNMENT);
        right.add(stitle); right.add(Box.createVerticalStrut(5)); right.add(sdate); right.add(Box.createVerticalStrut(20));

        List<Theater> theaters = new TheaterController().getAllTheaters();
        for(Theater t: theaters) { right.add(theaterCard(t)); right.add(Box.createVerticalStrut(15)); }
        right.add(Box.createVerticalStrut(10));
        JLabel note = new JLabel("💡 Tip: Book early for best seats!"); note.setForeground(new Color(150,150,150)); note.setAlignmentX(LEFT_ALIGNMENT);
        right.add(note);

        JScrollPane sp = new JScrollPane(right); sp.setBackground(C); sp.setBorder(null); sp.getViewport().setBackground(C);
        JPanel container = new JPanel(new BorderLayout()); container.setBackground(C); container.add(sp,"Center");

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, container);
        split.setBackground(B); split.setDividerLocation(350); split.setBorder(null);
        content.add(split,"Center");
        main.add(content,"Center");
        setContentPane(main);
        setVisible(true);
    }

    private void addRow(JPanel p, String l, String v){
        JPanel row = new JPanel(new BorderLayout(10,0)); row.setBackground(new Color(20,20,30));
        JLabel ll = new JLabel(l); ll.setForeground(new Color(200,200,200)); ll.setFont(new Font("Arial",Font.BOLD,12));
        JLabel vl = new JLabel(v); vl.setForeground(Color.WHITE);
        row.add(ll,"West"); row.add(vl,"East");
        p.add(row);
    }

    private JPanel theaterCard(Theater t){
        JPanel card = new JPanel(); card.setLayout(new BoxLayout(card,BoxLayout.Y_AXIS));
        card.setBackground(new Color(20,20,30)); card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(60,60,70),1),BorderFactory.createEmptyBorder(15,15,15,15)));
        JLabel name = new JLabel(t.getName()); name.setForeground(P); name.setFont(new Font("Arial",Font.BOLD,14)); name.setAlignmentX(LEFT_ALIGNMENT);
        JLabel loc = new JLabel("📍 "+t.getLocation()); loc.setForeground(new Color(150,150,150)); loc.setAlignmentX(LEFT_ALIGNMENT);
        JPanel times = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10)); times.setBackground(new Color(20,20,30));
        String[][] slots = {{"10:30 AM","Morning",String.valueOf(M.getRGB())},{"2:15 PM","Afternoon",String.valueOf(A.getRGB())},{"6:00 PM","Evening",String.valueOf(E.getRGB())},{"9:45 PM","Night",String.valueOf(N.getRGB())}};
        for(String[] s: slots){
            JButton btn = new JButton(); btn.setLayout(new BoxLayout(btn,BoxLayout.Y_AXIS));
            Color col = s[2].equals(String.valueOf(M.getRGB()))?M:(s[2].equals(String.valueOf(A.getRGB()))?A:(s[2].equals(String.valueOf(E.getRGB()))?E:N));
            btn.setBackground(col); btn.setForeground(Color.WHITE); btn.setBorderPainted(false); btn.setPreferredSize(new Dimension(100,55));
            JLabel tl = new JLabel(s[0]); tl.setFont(new Font("Arial",Font.BOLD,14)); tl.setForeground(Color.WHITE); tl.setAlignmentX(CENTER_ALIGNMENT);
            JLabel ty = new JLabel(s[1]); ty.setFont(new Font("Arial",Font.PLAIN,9)); ty.setForeground(new Color(255,255,255,200)); ty.setAlignmentX(CENTER_ALIGNMENT);
            btn.add(tl); btn.add(ty);
            btn.addActionListener(e->{new SeatSelectionView(t.getTheaterId(),movieId,t.getName());dispose();});
            btn.addMouseListener(new java.awt.event.MouseAdapter(){public void mouseEntered(java.awt.event.MouseEvent e){btn.setBackground(col.darker());}public void mouseExited(java.awt.event.MouseEvent e){btn.setBackground(col);}});
            times.add(btn);
        }
        card.add(name); card.add(Box.createVerticalStrut(5)); card.add(loc); card.add(Box.createVerticalStrut(10)); card.add(times);
        return card;
    }
}