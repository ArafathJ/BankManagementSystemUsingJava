package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {

    JButton buttonOne, buttonTwo, buttonThree, buttonFour, buttonFive, buttonSix, buttonSeven;

    String pin;

    FastCash(String pin){
        this.pin = pin;

        ImageIcon atmImageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/atm.jpeg"));
        Image atmImage = atmImageIcon.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon renderedAtmImageIcon = new ImageIcon(atmImage);
        JLabel atmLabel = new JLabel(renderedAtmImageIcon);
        atmLabel.setBounds(0,0,1550,830);
        add(atmLabel);


        JLabel label = new JLabel("SELECT WITHDRAWAL AMOUNT");
        label.setBounds(450, 180, 700, 35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("System", Font.BOLD, 23));
        atmLabel.add(label);

        buttonOne = new JButton("Rs. 100");
        buttonOne.setForeground(Color.WHITE);
        buttonOne.setBackground(new Color(65,125,128));
        buttonOne.addActionListener(this);
        buttonOne.setBounds(410,270,150,35);
        atmLabel.add(buttonOne);

        buttonTwo = new JButton("Rs. 500");
        buttonTwo.setForeground(Color.WHITE);
        buttonTwo.setBackground(new Color(65,125,128));
        buttonTwo.addActionListener(this);
        buttonTwo.setBounds(700,270,150,35);
        atmLabel.add(buttonTwo);


        buttonThree = new JButton("Rs. 1000");
        buttonThree.setForeground(Color.WHITE);
        buttonThree.setBackground(new Color(65,125,128));
        buttonThree.addActionListener(this);
        buttonThree.setBounds(410,318,150,35);
        atmLabel.add(buttonThree);

        buttonFour = new JButton("Rs. 2000");
        buttonFour.setForeground(Color.WHITE);
        buttonFour.setBackground(new Color(65,125,128));
        buttonFour.addActionListener(this);
        buttonFour.setBounds(700,318,150,35);
        atmLabel.add(buttonFour);


        buttonFive = new JButton("Rs. 5000");
        buttonFive.setForeground(Color.WHITE);
        buttonFive.setBackground(new Color(65,125,128));
        buttonFive.addActionListener(this);
        buttonFive.setBounds(410,362,150,35);
        atmLabel.add(buttonFive);


        buttonSix = new JButton("Rs. 10000");
        buttonSix.setForeground(Color.WHITE);
        buttonSix.setBackground(new Color(65,125,128));
        buttonSix.addActionListener(this);
        buttonSix.setBounds(700,362,150,35);
        atmLabel.add(buttonSix);


        buttonSeven = new JButton("BACK");
        buttonSeven.setForeground(Color.WHITE);
        buttonSeven.setBackground(new Color(65,125,128));
        buttonSeven.addActionListener(this);
        buttonSeven.setBounds(700,406,150,35);
        atmLabel.add(buttonSeven);



        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == buttonSeven){
            setVisible(false);
            new Home(pin);
        }else{
            String amount = ((JButton)e.getSource()).getText().substring(4);
            DBConnection dbConnection = new DBConnection();
            Date date = new Date();
            try{
                String query = "select * from bank where pin = '"+pin+"'";
                ResultSet  resultSet = dbConnection.statement.executeQuery(query);

                int balance = 0;
                while(resultSet.next()){
                    if(resultSet.getString("type").equals("Deposit")){
                        balance += Integer.parseInt(resultSet.getString("amount"));
                    }else{
                        balance -= Integer.parseInt(resultSet.getString("amount"));
                    }
                }
                String num = "17";
                if(e.getSource() != buttonSeven && balance < Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }
                String query1 = "insert into bank values('"+pin+"', '"+date+"', 'withdrawal', '"+amount+"')";
                dbConnection.statement.executeUpdate(query1);
                JOptionPane.showMessageDialog(null, "Rs. "+amount + " Debited successfully");

            }catch (Exception ex){
                ex.printStackTrace();
            }

            setVisible(false);
            new Home(pin);
        }
    }
}
