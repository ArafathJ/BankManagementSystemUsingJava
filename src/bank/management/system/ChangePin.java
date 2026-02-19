package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class ChangePin extends JFrame implements ActionListener {

    JButton buttonOne, buttonTwo;
    JPasswordField passwordFieldOne, passwordFieldTwo;
    String pin;
    ChangePin(String pin){

        this.pin = pin;

        ImageIcon atmImageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/atm.jpeg"));
        Image atmImage = atmImageIcon.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon renderedAtmImageIcon = new ImageIcon(atmImage);
        JLabel atmLabel = new JLabel(renderedAtmImageIcon);
        atmLabel.setBounds(0,0,1550,830);
        add(atmLabel);

        JLabel label = new JLabel("CHANGE YOUR PIN");
        label.setFont(new Font("Raleway", Font.BOLD, 16));
        label.setBounds(430,180,400,35 );
        label.setForeground(Color.WHITE);
        atmLabel.add(label);


        JLabel newPinLabel = new JLabel("NEW PIN :");
        newPinLabel.setFont(new Font("Raleway", Font.BOLD, 16));
        newPinLabel.setBounds(430,220,400,35 );
        newPinLabel.setForeground(Color.WHITE);
        atmLabel.add(newPinLabel);


        passwordFieldOne = new JPasswordField();
        passwordFieldOne.setBackground(new Color(65, 125, 128));
        passwordFieldOne.setForeground(Color.WHITE);
        passwordFieldOne.setBounds(430,250,200,35);
        passwordFieldOne.setFont(new Font("Raleway", Font.BOLD, 22));
        atmLabel.add(passwordFieldOne);


        JLabel newPinLabel2 = new JLabel("Re-Enter NEW PIN :");
        newPinLabel2.setFont(new Font("Raleway", Font.BOLD, 16));
        newPinLabel2.setBounds(430,300,400,35 );
        newPinLabel2.setForeground(Color.WHITE);
        atmLabel.add(newPinLabel2);

        passwordFieldTwo = new JPasswordField();
        passwordFieldTwo.setBackground(new Color(65, 125, 128));
        passwordFieldTwo.setForeground(Color.WHITE);
        passwordFieldTwo.setBounds(430,330,200,35);
        passwordFieldTwo.setFont(new Font("Raleway", Font.BOLD, 22));
        atmLabel.add(passwordFieldTwo);



        buttonOne = new JButton("CHANGE");
        buttonOne.setBounds(700, 362, 150, 35);
        buttonOne.setBackground(new Color(65,125,128));
        buttonOne.setForeground(Color.WHITE);
        buttonOne.addActionListener(this);
        atmLabel.add(buttonOne);


        buttonTwo = new JButton("BACK");
        buttonTwo.setBounds(700, 406, 150, 35);
        buttonTwo.setForeground(Color.WHITE);
        buttonTwo.setBackground(new Color(65, 125, 128));
        buttonTwo.addActionListener(this);
        atmLabel.add(buttonTwo);



        setSize(1550,1080);
        setLayout(null);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            String pin1 = Arrays.toString(passwordFieldOne.getPassword());
            String pin2 = Arrays.toString(passwordFieldTwo.getPassword());

            if(!pin1.equals(pin2)){
                JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                return;
            }
            if(e.getSource() == buttonOne){
                if(pin1.equals("")){
                    JOptionPane.showMessageDialog(null, "Enter New PIN");
                    return;
                }
                if(pin2.equals("")){
                    JOptionPane.showMessageDialog(null, "Re-Enter New PIN");
                    return;
                }

                DBConnection dbConnection = new DBConnection();
                String queryOne = "update bank set pin = '"+pin1+"' where pin = '"+this.pin+"'";
                String queryTwo = "update login set pin = '"+pin1+"' where pin = '"+this.pin+"'";
                String queryThree = "update signupthree set pin = '"+pin1+"' where pin =  '"+this.pin+"'";

                dbConnection.statement.executeUpdate(queryOne);
                dbConnection.statement.executeUpdate(queryTwo);
                dbConnection.statement.executeUpdate(queryThree);

                this.pin = pin1;

                JOptionPane.showMessageDialog(null, "PIN Changed Successfully.");
                setVisible(false);
                new Home(pin1);
            }else if(e.getSource() == buttonTwo){
                new Home(pin1);
            }
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
