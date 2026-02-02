import javax.swing.*;
import java.awt.*;

public class LoginFile extends JFrame {

    JLabel l1,l2,l3;
    JTextField t1,t2;
    JButton b1,b2;
    GridBagConstraints gbc;
    List opp;
    public LoginFile()
    {
        setVisible(true);
        setSize(400,400);
        setLayout(new GridBagLayout());

        opp = new List();
        gbc = new GridBagConstraints();

        l1 = new JLabel("Username");
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(l1,gbc);
        l2 = new JLabel("Password");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(l2,gbc);

        t1 = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(t1,gbc);
        t2 = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(t2,gbc);

        b1 = new JButton("Save");
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(b1,gbc);
        b2 = new JButton("Read");
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(b2,gbc);

        l3 = new JLabel("Data");
        gbc.gridx = 1;
        gbc.gridy = 3;
        add(l3,gbc);

    }

    public static void main(String[] args) {
        new LoginFile();
    }
}
