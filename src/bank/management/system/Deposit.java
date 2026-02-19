package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {

    String pin;

    TextField textField;

    JButton buttonOne, buttonTwo;

    Deposit(String pin){

        this.pin = pin;

        ImageIcon atmImageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/atm.jpeg"));
        Image atmImage = atmImageIcon.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon renderedAtmImageIcon = new ImageIcon(atmImage);
        JLabel atmLabel = new JLabel(renderedAtmImageIcon);
        atmLabel.setBounds(0,0,1550,830);
        add(atmLabel);

        JLabel amt = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        amt.setFont(new Font("Raleway", Font.BOLD, 16));
        amt.setBounds(460,180,400,35 );
        amt.setForeground(Color.WHITE);
        atmLabel.add(amt);

        textField = new TextField();
        textField.setBackground(new Color(65, 125, 128));
        textField.setForeground(Color.WHITE);
        textField.setBounds(460,230,320,25);
        textField.setFont(new Font("Raleway", Font.BOLD, 22));
        atmLabel.add(textField);

        buttonOne = new JButton("DEPOSIT");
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

        setLayout(null);
        setSize(1550, 1000);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String amount = (String) textField.getText();
            Date date = new Date();
            if(e.getSource() == buttonOne){
                if(textField.getText().equals("")){
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to Deposit");
                }else{
                    DBConnection dbConnection = new DBConnection();
                    String query = "insert into bank values('"+pin+"', '"+date+"', 'Deposit', '"+amount+"')";
                    dbConnection.statement.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "Rs. "+amount+" Deposited Successfully");
                    setVisible(false);
                    new Home(pin);
                }
            }else if(e.getSource() == buttonTwo){
                setVisible(false);
            }


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
