import javax.swing.*;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ItemListener;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class FileOperationsManager extends JFrame {
    JTextField sur,des;
    JLabel l1,l2;
    JTextArea com;
    JList<String> opr,type;
    JPanel p1,p2,p3;
    GridBagConstraints gbc;
    public FileOperationsManager()
    {
        setSize(600,600);
        setVisible(true);
        setLayout(new GridBagLayout());
        gbc = new GridBagConstraints();
        gbc.insets=new Insets(5,5,5,5);

        p1 = new JPanel();
        p1.setLayout(new GridBagLayout());
        l1=new JLabel("Source");
        gbc.gridx=0;
        gbc.gridy=0;
        p1.add(l1,gbc);

        sur = new JTextField(20);
        gbc.gridx=1;
        gbc.gridy=0;
        p1.add(sur,gbc);

        l2=new JLabel("Destination");
        gbc.gridx=0;
        gbc.gridy=1;
        p1.add(l2,gbc);

        des = new JTextField(20);
        gbc.gridx=1;
        gbc.gridy=1;
        p1.add(des,gbc);
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(p1,gbc);


        p3 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        com = new JTextArea(20,30);
        p3.add(com);
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(p3,gbc);

        p2 = new JPanel();
        p2.setLayout(new GridLayout(1,2,10,0));
        String op[]={"Create","Rename","Delete","Read","Write"};
        opr = new JList<>(op);
        opr.setBorder((BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY),"Operation")));
        String typ[]={".exe",".txt",".docx",".pdf",".java",".cpp"};
        type = new JList(typ);
        type.setBorder((BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY),"File Type")));
        p2.add(opr);
        p2.add(type);
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(p2,gbc);

        opr.addListSelectionListener(e ->
        {
            if(!e.getValueIsAdjusting())
            {
                MyOption();
            }
        });
    }

    public static void main(String[] args) {
        new FileOperationsManager();
    }

    public void createMyFile()
    {
        String Source =sur.getText();
        String FileType = type.getSelectedValue();
        try
        {
        File MyFile = new File(Source+FileType);

            if(MyFile.createNewFile()){
                JOptionPane.showMessageDialog(this,"File created successfully");
            }else{
                    JOptionPane.showMessageDialog(this,"already exists");
                }
        }
        catch (Exception os)
        {
            JOptionPane.showMessageDialog(this,"Error creating file");
        }
    }
    public void renameMyFile()
    {
        String Source =sur.getText();
        String Destination = des.getText();
        try
        {
        File MyFile = new File(Source);
        File NewFile = new File(Destination);

            if(MyFile.renameTo(NewFile)){
                JOptionPane.showMessageDialog(this,"File renamed successfully");
            }else{
                JOptionPane.showMessageDialog(this,"already exists");
            }
        }
        catch (Exception os)
        {
            JOptionPane.showMessageDialog(this,"Error renaming file");
        }
    }
    public void deleteMyFile()
    {
        String Source =sur.getText();
        try
        {
            File MyFile = new File(Source);
            if(MyFile.delete()){
                JOptionPane.showMessageDialog(this,"File deleted successfully");
            }
        }
        catch (Exception os)
        {
            JOptionPane.showMessageDialog(this,"Error deleting file");
        }
    }

    public void readMyFile()
    {
        String Source =sur.getText();
        try {
            FileReader MyFile = new FileReader(Source);
            int firstChar = MyFile.read();
            while(firstChar != -1){
                com.append(String.valueOf((char)firstChar));
                firstChar = MyFile.read();
            }
            MyFile.close();
        }
        catch (Exception os)
        {
            JOptionPane.showMessageDialog(this,"Error reading the file");
        }
    }

    public void writeMyFile()
    {
        String Source =sur.getText();
        try {
            FileWriter MyFile = new FileWriter(Source);
            MyFile.write(com.getText());
            com.setText("");
            MyFile.close();
        }
        catch (Exception os)
        {
            JOptionPane.showMessageDialog(this,"Error reading the file");
        }
    }

    public void MyOption(){
        String opt = opr.getSelectedValue();
        switch(opt){
            case "Create":createMyFile();break;
            case "Rename":renameMyFile();break;
            case "Delete":deleteMyFile();break;
            case "Read":readMyFile();break;
            case "Write":writeMyFile();break;
        }
    }


}
