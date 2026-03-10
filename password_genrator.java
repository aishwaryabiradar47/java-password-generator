package passgen;
import java.awt.*; 
import java.awt.event.*; 
import java.security.SecureRandom; 
public class password_genrator extends Frame implements ActionListener {
    Label lLength, lans;
    TextField tLength, tans;
    Checkbox lbox, ubox, nbox, sbox;
    Button bGenerate;
    SecureRandom random = new SecureRandom();
    
    String lcase = "abcdefghijklmnopqrstuvwxyz";
    String ucase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    String num = "0123456789";
    String symb = "!@#$&*";
    
    password_genrator() {
        setTitle("Password Generator");         setSize(900,700);
        setLayout(new GridLayout(3,1));
       
        Panel p1= new Panel();
        Panel p2= new Panel();
        Panel p3= new Panel();
        
        lLength = new Label("Enter Password Length (between 1 to 20)");
        lLength.setAlignment(Label.CENTER);         tLength = new TextField(5);
     
        lLength.setFont(new Font ("Arial",Font.BOLD,25));                 lans=new Label ("select option");
        
        lbox = new Checkbox("Lowercase");         lbox.setFont(new Font ("Arial",Font.BOLD,20));
        ubox = new Checkbox("Uppercase");         ubox.setFont(new Font ("Arial",Font.BOLD,20));
        nbox = new Checkbox("Numbers");
        nbox.setFont(new Font ("Arial",Font.BOLD,20));
        sbox = new Checkbox("Symbols");
        sbox.setFont(new Font ("Arial",Font.BOLD,20));
        bGenerate = new Button("Generate");
        bGenerate .setFont(new Font ("Arial",Font.BOLD,25));
        lans = new Label("Generated Password:");         lans.setFont(new Font ("Arial",Font.BOLD,25));         tans = new TextField(30);
        tans.setFont(new Font ("Arial",Font.BOLD,20));         tans.setEditable(false);
        
                
        p1.setBackground(Color.LIGHT_GRAY);         p2.setBackground(Color.LIGHT_GRAY);         p3.setBackground(Color.LIGHT_GRAY);
        
        p1.add(lLength);         p1.add(tLength);         p2.add(lbox);         p2.add(ubox);         p2.add(nbox);         p2.add(sbox);         p3.add(bGenerate);         p3.add(lans);         p3.add(tans);
                add(p1);         add(p2);         add(p3);
        bGenerate.addActionListener(this);
        addWindowListener(new WindowAdapter() {             public void windowClosing(WindowEvent e) {                 dispose();
            }         });
        setVisible(true);
    }     public void actionPerformed(ActionEvent e) {         String store = "";         int length = Integer.parseInt(tLength.getText());
        if (lbox.getState())             store += lcase;
        if (ubox.getState())             store += ucase;
        if (nbox.getState())             store += num;
        if (sbox.getState())             store += symb;
        if (store.isEmpty() || length > 20) {             tans.setText("Invalid Input");             return;
        }
        StringBuffer password = new StringBuffer();
        for (int i = 0; i < length; i++) {             int index = random.nextInt(store.length());             password.append(store.charAt(index));
        }
        tans.setText(password.toString());
    }
    public static void main(String[] args) {         new password_genrator();
    }
}
