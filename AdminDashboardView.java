package view;

import controller.AdminController;
import model.Movie;
import model.Theater;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Timestamp;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.swing.filechooser.FileNameExtensionFilter;

public class AdminDashboardView extends JFrame {
    private AdminController ac = new AdminController();
    private JTable movieTable;
    private DefaultTableModel movieModel;
    private Color PRIMARY = new Color(230, 70, 70);
    private Color BG = new Color(20, 20, 30);
    private Color CARD = new Color(30, 30, 40);
    private String selectedImagePath = null;
    private File selectedImageFile = null;

    public AdminDashboardView() {
        setTitle("Admin Dashboard - Popcorn");
        setSize(1300, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        new File("resources/images").mkdirs();

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);

        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(BG);
        bar.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));
        JLabel logo = new JLabel("👑 ADMIN DASHBOARD");
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setForeground(PRIMARY);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT,10,0));
        right.setBackground(BG);
        JButton report = new JButton("📊 Reports");
        report.setBackground(new Color(52,152,219));
        report.setForeground(Color.WHITE);
        report.setBorderPainted(false);
        report.addActionListener(e->new ReportFrame());
        JButton logout = new JButton("🚪 Logout");
        logout.setBackground(PRIMARY);
        logout.setForeground(Color.WHITE);
        logout.setBorderPainted(false);
        logout.addActionListener(e->{new LoginView(); dispose();});
        right.add(report);
        right.add(logout);
        bar.add(logo,"West");
        bar.add(right,"East");
        main.add(bar,"North");

        main.add(createMoviesPanel(),"Center");
        setContentPane(main);
        setVisible(true);
        loadMovies();
    }

    private JPanel createMoviesPanel() {
        JPanel p = new JPanel(new BorderLayout(10,10));
        p.setBackground(BG);
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
        btns.setBackground(BG);
        JButton add = btn("➕ Add Movie", PRIMARY);
        JButton edit = btn("✏️ Edit Movie", new Color(52,152,219));
        JButton del = btn("🗑️ Delete Movie", new Color(231,76,60));
        add.addActionListener(e->addMovie());
        edit.addActionListener(e->editMovie());
        del.addActionListener(e->deleteMovie());
        btns.add(add); btns.add(edit); btns.add(del);

        movieModel = new DefaultTableModel(new String[]{"ID","Title","Release Date","Duration","Image"},0){
            public boolean isCellEditable(int r,int c){return false;}
        };
        movieTable = new JTable(movieModel);
        style(movieTable);
        movieTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        JScrollPane sp = new JScrollPane(movieTable);
        sp.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY),"Movie List",TitledBorder.LEFT,TitledBorder.TOP,new Font("Arial",Font.BOLD,14),Color.WHITE));
        p.add(btns,"North"); p.add(sp,"Center");
        return p;
    }

    private void style(JTable t){
        t.setBackground(CARD);
        t.setForeground(Color.WHITE);
        t.setSelectionBackground(PRIMARY);
        t.setRowHeight(35);
        t.getTableHeader().setBackground(CARD);
        t.getTableHeader().setForeground(Color.WHITE);
    }

    private JButton btn(String t, Color c){
        JButton b=new JButton(t);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(130,40));
        return b;
    }

    private void loadMovies(){
        movieModel.setRowCount(0);
        for(Movie m:ac.getAllMovies()){
            String img=m.getImagePath()!=null?m.getImagePath():"No Image";
            String disp=img.contains("/")||img.contains("\\")?img.substring(Math.max(img.lastIndexOf("/"),img.lastIndexOf("\\"))+1):img;
            if(disp.length()>35)disp=disp.substring(0,32)+"...";
            movieModel.addRow(new Object[]{m.getMovieId(),m.getTitle(),m.getReleaseDate(),m.getDuration(),disp});
        }
    }

    private void addMovie(){selectedImagePath=null;selectedImageFile=null;showMovieDialog("Add",null);}

    private void editMovie(){
        int r=movieTable.getSelectedRow();
        if(r==-1){JOptionPane.showMessageDialog(this,"Select a movie!","Error",0);return;}
        Movie m=ac.getMovieById((int)movieModel.getValueAt(r,0));
        selectedImagePath=m.getImagePath();
        selectedImageFile=selectedImagePath!=null&&!selectedImagePath.isEmpty()?new File(selectedImagePath):null;
        if(selectedImageFile!=null&&!selectedImageFile.exists())selectedImageFile=null;
        showMovieDialog("Edit",m);
    }

    private void showMovieDialog(String mode, Movie movie){
        JDialog d=new JDialog(this,mode+" Movie",true);
        d.setSize(650,700);
        d.setLocationRelativeTo(this);
        d.setLayout(new BorderLayout());
        JPanel form=new JPanel(new GridBagLayout());
        form.setBackground(CARD);
        GridBagConstraints g=new GridBagConstraints();
        g.fill=GridBagConstraints.HORIZONTAL;
        g.insets=new Insets(10,10,10,10);

        JTextField title=new JTextField(movie!=null?movie.getTitle():"",20);
        JTextField date=new JTextField(movie!=null?movie.getReleaseDate():"",20);
        JTextField dur=new JTextField(movie!=null?movie.getDuration():"",20);

        JLabel preview=new JLabel();
        preview.setPreferredSize(new Dimension(300,200));
        preview.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        preview.setHorizontalAlignment(JLabel.CENTER);
        preview.setBackground(new Color(40,40,50));
        preview.setOpaque(true);

        JButton browse=new JButton("📁 Browse");
        browse.setBackground(new Color(52,152,219));
        browse.setForeground(Color.WHITE);

        if(selectedImagePath!=null)loadPreview(preview,selectedImagePath);
        else{preview.setText("No Image");preview.setForeground(Color.WHITE);}

        browse.addActionListener(e->{
            JFileChooser fc=new JFileChooser();
            fc.setFileFilter(new FileNameExtensionFilter("Images","jpg","jpeg","png","gif"));
            if(fc.showOpenDialog(d)==JFileChooser.APPROVE_OPTION){
                selectedImageFile=fc.getSelectedFile();
                selectedImagePath=selectedImageFile.getAbsolutePath();
                loadPreview(preview,selectedImagePath);
            }
        });

        JPanel imgPanel=new JPanel(new BorderLayout());
        imgPanel.setBackground(CARD);
        imgPanel.add(preview,"Center");
        imgPanel.add(browse,"South");

        addField(form,"Title:",title,g,0);
        addField(form,"Release Date (YYYY-MM-DD):",date,g,1);
        addField(form,"Duration:",dur,g,2);

        g.gridx=0;g.gridy=3;
        form.add(new JLabel("Poster:"),g);
        g.gridx=1;g.gridheight=2;
        form.add(imgPanel,g);

        JButton save=new JButton(mode.equals("Add")?"Save":"Update");
        save.setBackground(PRIMARY);
        save.setForeground(Color.WHITE);
        JButton cancel=new JButton("Cancel");
        cancel.setBackground(Color.GRAY);

        save.addActionListener(e->{
            if(title.getText().trim().isEmpty()||date.getText().trim().isEmpty()||dur.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(d,"Fill all fields!","Error",0);return;
            }
            Movie m=movie!=null?movie:new Movie();
            m.setTitle(title.getText().trim());
            m.setReleaseDate(date.getText().trim());
            m.setDuration(dur.getText().trim());
            if(selectedImageFile!=null&&selectedImageFile.exists()){
                try{
                    String ext=selectedImageFile.getName().substring(selectedImageFile.getName().lastIndexOf("."));
                    String fn=m.getTitle().toLowerCase().replaceAll("[^a-z0-9]","_")+"_"+System.currentTimeMillis()+ext;
                    Files.copy(selectedImageFile.toPath(),new File("resources/images/"+fn).toPath(),StandardCopyOption.REPLACE_EXISTING);
                    m.setImagePath("resources/images/"+fn);
                }catch(Exception ex){JOptionPane.showMessageDialog(d,"Image save failed!","Error",0);}
            }else if(movie!=null)m.setImagePath(movie.getImagePath());
            boolean ok=mode.equals("Add")?ac.addMovie(m):ac.updateMovie(m);
            if(ok){loadMovies();d.dispose();JOptionPane.showMessageDialog(this,"Success!");}
            else JOptionPane.showMessageDialog(d,"Failed!","Error",0);
        });
        cancel.addActionListener(e->d.dispose());

        JPanel btns=new JPanel();
        btns.add(save);btns.add(cancel);
        d.add(form,"Center");d.add(btns,"South");
        d.setVisible(true);
    }

    private void loadPreview(JLabel p, String path){
        try{
            File f=new File(path);
            if(!f.exists())f=new File("resources/images/"+new File(path).getName());
            if(f.exists()){
                Image img=new ImageIcon(f.getPath()).getImage().getScaledInstance(300,200,Image.SCALE_SMOOTH);
                p.setIcon(new ImageIcon(img));
                p.setText("");
            }else p.setText("Not found");
        }catch(Exception e){p.setText("Error");}
    }

    private void deleteMovie(){
        int r=movieTable.getSelectedRow();
        if(r==-1){JOptionPane.showMessageDialog(this,"Select a movie!","Error",0);return;}
        if(JOptionPane.showConfirmDialog(this,"Delete movie?","Confirm",0)==0){
            if(ac.deleteMovie((int)movieModel.getValueAt(r,0))){loadMovies();JOptionPane.showMessageDialog(this,"Deleted!");}
            else JOptionPane.showMessageDialog(this,"Delete failed!","Error",0);
        }
    }

    private void addField(JPanel p, String l, JComponent f, GridBagConstraints g, int r){
        g.gridx=0;g.gridy=r;g.weightx=0.3;
        JLabel lbl=new JLabel(l);
        lbl.setForeground(Color.WHITE);
        p.add(lbl,g);
        g.gridx=1;g.weightx=0.7;
        p.add(f,g);
    }
}