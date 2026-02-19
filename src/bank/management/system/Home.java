package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Home extends JFrame implements ActionListener {

    JButton buttonOne, buttonTwo, buttonThree, buttonFour, buttonFive, buttonSix, buttonSeven;
    String pin;
    Home(String pin){

        this.pin = pin;

        ImageIcon atmImageIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/atm.jpeg"));
        Image atmImage = atmImageIcon.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon renderedAtmImageIcon = new ImageIcon(atmImage);
        JLabel atmLabel = new JLabel(renderedAtmImageIcon);
        atmLabel.setBounds(0,0,1550,830);
        add(atmLabel);


        JLabel label = new JLabel("Please Select Your Transaction");
        label.setBounds(430, 180, 700, 35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("System", Font.BOLD, 28));
        atmLabel.add(label);

        buttonOne = new JButton("DEPOSIT");
        buttonOne.setForeground(Color.WHITE);
        buttonOne.setBackground(new Color(65,125,128));
        buttonOne.addActionListener(this);
        buttonOne.setBounds(410,270,150,35);
        atmLabel.add(buttonOne);

        buttonTwo = new JButton("CASH WITHDRAWAL");
        buttonTwo.setForeground(Color.WHITE);
        buttonTwo.setBackground(new Color(65,125,128));
        buttonTwo.addActionListener(this);
        buttonTwo.setBounds(700,270,150,35);
        atmLabel.add(buttonTwo);


        buttonThree = new JButton("FAST CASH");
        buttonThree.setForeground(Color.WHITE);
        buttonThree.setBackground(new Color(65,125,128));
        buttonThree.addActionListener(this);
        buttonThree.setBounds(410,318,150,35);
        atmLabel.add(buttonThree);

        buttonFour = new JButton("MINI STATEMENT");
        buttonFour.setForeground(Color.WHITE);
        buttonFour.setBackground(new Color(65,125,128));
        buttonFour.addActionListener(this);
        buttonFour.setBounds(700,318,150,35);
        atmLabel.add(buttonFour);


        buttonFive = new JButton("PIN CHANGE");
        buttonFive.setForeground(Color.WHITE);
        buttonFive.setBackground(new Color(65,125,128));
        buttonFive.addActionListener(this);
        buttonFive.setBounds(410,362,150,35);
        atmLabel.add(buttonFive);


        buttonSix = new JButton("BALANCE ENQUIRY");
        buttonSix.setForeground(Color.WHITE);
        buttonSix.setBackground(new Color(65,125,128));
        buttonSix.addActionListener(this);
        buttonSix.setBounds(700,362,150,35);
        atmLabel.add(buttonSix);


        buttonSeven = new JButton("EXIT");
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
        if(e.getSource() == buttonOne) {
            setVisible(false);
            new Deposit(pin);

        }else if(e.getSource() == buttonSeven){
            System.exit(0);
        }else if(e.getSource() == buttonTwo){
            setVisible(false);
            new Withdrawal(pin);
        }else if(e.getSource() == buttonSix){
            setVisible(false);
            new BalanceEnquiry(pin);
        }else if(e.getSource() == buttonThree){
            setVisible(false);
            new FastCash(pin);
        } else if (e.getSource() == buttonFive) {
            new ChangePin(pin);
            setVisible(false);
        }else if(e.getSource() == buttonFour){
            new Mini(pin);
            setVisible(false);
        }

    }
}
