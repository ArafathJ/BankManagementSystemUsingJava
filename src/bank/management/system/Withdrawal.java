package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawal extends JFrame implements ActionListener {

    String pin;

    TextField textField;

    JButton buttonOne, buttonTwo;

    Withdrawal(String pin){

        this.pin = pin;
        ImageIcon atmImageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/atm.jpeg"));
        Image atmImage = atmImageIcon.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon renderedAtmImageIcon = new ImageIcon(atmImage);
        JLabel atmLabel = new JLabel(renderedAtmImageIcon);
        atmLabel.setBounds(0,0,1550,830);
        add(atmLabel);

        JLabel disclaimer = new JLabel("MAXIMUM WITHDRAWAL IS RS.10,000");
        disclaimer.setFont(new Font("Raleway", Font.BOLD, 16));
        disclaimer.setBounds(460,180,700,35 );
        disclaimer.setForeground(Color.WHITE);
        atmLabel.add(disclaimer);

        JLabel amt = new JLabel("PLEASE ENTER YOUR AMOUNT");
        amt.setFont(new Font("Raleway", Font.BOLD, 16));
        amt.setBounds(460,220,400,35 );
        amt.setForeground(Color.WHITE);
        atmLabel.add(amt);

        textField = new TextField();
        textField.setBackground(new Color(65, 125, 128));
        textField.setForeground(Color.WHITE);
        textField.setBounds(460,260,320,25);
        textField.setFont(new Font("Raleway", Font.BOLD, 22));
        atmLabel.add(textField);

        buttonOne = new JButton("WITHDRAW");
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
        if(e.getSource() == buttonOne) {
            try {
                String amount = textField.getText();
                Date date = new Date();

                if (textField.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw");
                } else {
                    DBConnection dbConnection = new DBConnection();
                    String query = "select * from bank where pin = '" + pin + "'";
                    ResultSet resultSet = dbConnection.statement.executeQuery(query);
                    int balance = 0;
                    while (resultSet.next()) {
                        if (resultSet.getString("type").equals("Deposit")) {
                            balance += Integer.parseInt(resultSet.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(resultSet.getString("amount"));
                        }
                    }
                    if (balance < Integer.parseInt(amount)) {
                        JOptionPane.showMessageDialog(null, "Insufficient Balance");
                        return;
                    }
                    String dmlquery = "insert into bank values('" + pin + "', '" + date + "', 'Withdrawal', '" + amount + "')";
                    dbConnection.statement.executeUpdate(dmlquery);
                    JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully");
                    setVisible(false);
                    new Home(pin);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }else if(e.getSource() == buttonTwo)
            setVisible(false);
            new Home(pin);
    }

}
