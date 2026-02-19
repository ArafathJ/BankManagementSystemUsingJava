package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnquiry extends JFrame implements ActionListener {
    JLabel amt;

    JButton buttonOne;
    String pin;

    BalanceEnquiry(String pin){

        ImageIcon atmImageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/atm.jpeg"));
        Image atmImage = atmImageIcon.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon renderedAtmImageIcon = new ImageIcon(atmImage);
        JLabel atmLabel = new JLabel(renderedAtmImageIcon);
        atmLabel.setBounds(0,0,1550,830);
        add(atmLabel);

        JLabel disclaimer = new JLabel("Your Current Balance is Rs ");
        disclaimer.setFont(new Font("Raleway", Font.BOLD, 16));
        disclaimer.setBounds(430,180,700,35 );
        disclaimer.setForeground(Color.WHITE);
        atmLabel.add(disclaimer);

        amt = new JLabel();
        amt.setFont(new Font("Raleway", Font.BOLD, 16));
        amt.setBounds(430,220,400,35 );
        amt.setForeground(Color.WHITE);
        atmLabel.add(amt);


        buttonOne = new JButton("Back");
        buttonOne.setBounds(700, 406, 150, 35);
        buttonOne.setBackground(new Color(65,125,128));
        buttonOne.setForeground(Color.WHITE);
        buttonOne.addActionListener(this);
        atmLabel.add(buttonOne);

        int balance = 0;

        try{
            DBConnection dbConnection = new DBConnection();
            String query = "select * from bank where pin = '"+pin+"' ";
            ResultSet resultSet = dbConnection.statement.executeQuery(query);
            while(resultSet.next()){
                if(resultSet.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(resultSet.getString("amount"));
                }else{
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }
            amt.setText(""+balance);
        }catch(Exception ex){
            ex.printStackTrace();
        }

        amt.setText(""+balance);

        setLayout(null);
        setSize(1550, 1000);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new Home(pin);
    }
}
