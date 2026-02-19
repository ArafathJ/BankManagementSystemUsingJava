package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Mini extends JFrame implements ActionListener {

    String pin;

    JButton button;
    Mini(String pin) {
        this.pin = pin;

        getContentPane().setBackground(new Color(255, 204, 204));
        setSize(400, 600);
        setLocation(20, 20);
        setLayout(null);

        JLabel labelOne = new JLabel();
        labelOne.setBounds(20, 140, 400, 20);
        add(labelOne);


        JLabel labelTwo = new JLabel("Arafath J");
        labelTwo.setFont(new Font("System", Font.BOLD, 15));
        labelTwo.setBounds(150, 20, 200, 20);
        add(labelTwo);


        JLabel labelThree = new JLabel();
        labelThree.setBounds(20, 80, 300, 20);
        add(labelThree);


        JLabel labelFour = new JLabel();
        labelFour.setBounds(20, 150, 300, 20);
        add(labelFour);


        try {
            DBConnection dbConnection = new DBConnection();
            String query = "select * from login where pin =  '" + pin + "'";
            ResultSet resultSet = dbConnection.statement.executeQuery(query);

            while (resultSet.next()) {
                labelThree.setText("Card Number :" + resultSet.getString("card_number").substring(0, 4) + "XXXXXXXX" + resultSet.getString("card_number").substring(12));

            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        try {

            DBConnection dbConnection = new DBConnection();
            String query = "select * from bank where pin = '" + pin + "'";
            ResultSet resultSet = dbConnection.statement.executeQuery(query);

            int balance = 0;
            while (resultSet.next()) {
                labelOne.setText(labelOne.getText() + "<html>" + resultSet.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + resultSet.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + resultSet.getString("amount") + "<br><br><br><html>");


                if (resultSet.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("amount"));
                } else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }
            labelFour.setText("Your Total Balance is Rs " + balance);

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        button = new JButton("Exit");
        button.setBounds(20, 500, 100, 25);
        button.setBackground(Color.BLACK);
        button.addActionListener(this);
        button.setForeground(Color.WHITE);
        add(button);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }
}
