package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SignUp3 extends JFrame implements ActionListener {

    JRadioButton savingsRadioButton, currentRadioButton, fixedDepositRadioButton, depositRadioButton;

    JCheckBox serviceOne, serviceTwo, serviceThree, serviceFour, serviceFive,  serviceSix;

    JButton submitButton, cancelButton;

    String formNumber;

    public SignUp3(String formNumber){
        super("APPLICATION FORM :");

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/bank.jpeg"));
        Image image = imageIcon.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon renderedImage = new ImageIcon(image);
        JLabel jImageIcon = new JLabel(renderedImage);
        jImageIcon.setBounds(150, 5, 100, 100);
        add(jImageIcon);


        JLabel pageLabel = new JLabel("Page 3:");
        pageLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        pageLabel.setBounds(280, 40, 400, 40);
        add(pageLabel);

        JLabel accountDetails = new JLabel("Account Details:");
        accountDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        accountDetails.setBounds(280, 70, 400, 40);
        add(accountDetails);


        JLabel accountType = new JLabel("Account Type:");
        accountType.setBounds(100, 140, 200, 30);
        accountType.setFont(new Font("Raleway", Font.BOLD, 18));
        add(accountType);


        savingsRadioButton = new JRadioButton("Saving Account");
        savingsRadioButton.setFont(new Font("Raleway", Font.BOLD, 16));
        savingsRadioButton.setBounds(100, 180, 150, 30);
        savingsRadioButton.setBackground(new Color(212, 241, 217));
        add(savingsRadioButton);


        fixedDepositRadioButton = new JRadioButton("Fixed Deposit");
        fixedDepositRadioButton.setFont(new Font("Raleway", Font.BOLD, 16));
        fixedDepositRadioButton.setBounds(100, 220, 150, 30);
        fixedDepositRadioButton.setBackground(new Color(212, 241, 217));
        add(fixedDepositRadioButton);


        currentRadioButton = new JRadioButton("Current Account");
        currentRadioButton.setFont(new Font("Raleway", Font.BOLD, 16));
        currentRadioButton.setBounds(300, 180, 150, 30);
        currentRadioButton.setBackground(new Color(212, 241, 217));
        add(currentRadioButton);


        depositRadioButton = new JRadioButton("Deposit Account");
        depositRadioButton.setFont(new Font("Raleway", Font.BOLD, 16));
        depositRadioButton.setBounds(300, 220, 150, 30);
        depositRadioButton.setBackground(new Color(212, 241, 217));
        add(depositRadioButton);


        ButtonGroup accountTypeButtonGroup = new ButtonGroup();
        accountTypeButtonGroup.add(savingsRadioButton);
        accountTypeButtonGroup.add(fixedDepositRadioButton);
        accountTypeButtonGroup.add(currentRadioButton);
        accountTypeButtonGroup.add(depositRadioButton);


        JLabel cardNumberLabel = new JLabel("Card Number:");
        cardNumberLabel.setBounds(100, 300, 200, 30);
        cardNumberLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        add(cardNumberLabel);


        JLabel providedCardNumberLabel = new JLabel("(Your 16-digit Card Number)");
        providedCardNumberLabel.setBounds(100, 330, 200, 20);
        providedCardNumberLabel.setFont(new Font("Raleway", Font.BOLD, 12));
        add(providedCardNumberLabel);


        JLabel cardNumber = new JLabel("XXXX-XXXX-XXXX-4841");
        cardNumber.setBounds(330, 300, 250, 30);
        cardNumber.setFont(new Font("Raleway", Font.BOLD, 18));
        add(cardNumber);


        JLabel cardStatement = new JLabel("(It would appear on atm card/cheque Book and Statements)");
        cardStatement.setBounds(330, 325, 500, 30);
        cardStatement.setFont(new Font("Raleway", Font.BOLD, 12));
        add(cardStatement);


        JLabel pinNumberLabel = new JLabel("PIN :");
        pinNumberLabel.setBounds(100, 370, 200, 30);
        pinNumberLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        add(pinNumberLabel);


        JLabel pinNumber = new JLabel("XXXX");
        pinNumber.setBounds(330, 370, 200, 30);
        pinNumber.setFont(new Font("Raleway", Font.BOLD, 18));
        add(pinNumber);


        JLabel providedPinNumberLabel = new JLabel("(4-digit Password)");
        providedPinNumberLabel.setBounds(100, 400, 200, 30);
        providedPinNumberLabel.setFont(new Font("Raleway", Font.BOLD, 12));
        add(providedPinNumberLabel);


        JLabel requiredServiceLabel = new JLabel("Services Required:");
        requiredServiceLabel.setBounds(100, 450, 200, 30);
        requiredServiceLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        add(requiredServiceLabel);


        serviceOne = new JCheckBox("ATM CARD");
        serviceOne.setBackground(new Color(215, 252, 252));
        serviceOne.setFont(new Font("Raleway", Font.BOLD, 16));
        serviceOne.setBounds(100, 500, 200, 30);
        add(serviceOne);


        serviceTwo = new JCheckBox("INTERNET BANKING");
        serviceTwo.setBackground(new Color(215, 252, 252));
        serviceTwo.setFont(new Font("Raleway", Font.BOLD, 16));
        serviceTwo.setBounds(350, 500, 200, 30);
        add(serviceTwo);


        serviceThree = new JCheckBox("MOBILE BANKING");
        serviceThree.setBackground(new Color(215, 252, 252));
        serviceThree.setFont(new Font("Raleway", Font.BOLD, 16));
        serviceThree.setBounds(100, 550, 200, 30);
        add(serviceThree);


        serviceFour = new JCheckBox("EMAIL ALERTS");
        serviceFour.setBackground(new Color(215, 252, 252));
        serviceFour.setFont(new Font("Raleway", Font.BOLD, 16));
        serviceFour.setBounds(350, 550, 200, 30);
        add(serviceFour);


        serviceFive = new JCheckBox("CHEQUE BOOK");
        serviceFive.setBackground(new Color(215, 252, 252));
        serviceFive.setFont(new Font("Raleway", Font.BOLD, 16));
        serviceFive.setBounds(100, 600, 200, 30);
        add(serviceFive);


        serviceSix = new JCheckBox("E-STATEMENT");
        serviceSix.setBackground(new Color(215, 252, 252));
        serviceSix.setFont(new Font("Raleway", Font.BOLD, 16));
        serviceSix.setBounds(350, 600, 200, 30);
        add(serviceSix);


        JCheckBox declarationStatement = new JCheckBox("I here by declares that the above entered details correct to the best of my knowledge.", true);
        declarationStatement.setFont(new Font("Raleway", Font.BOLD, 12));
        declarationStatement.setBackground(new Color(215, 252, 252));
        declarationStatement.setBounds(100, 640, 600, 30);
        add(declarationStatement);

        this.formNumber = formNumber;

        JLabel formNumberLabel = new JLabel("Form Number :");
        formNumberLabel.setBounds(700, 10,200,30);
        formNumberLabel.setFont(new Font("Raleway", Font.BOLD, 14));
        add(formNumberLabel);


        JLabel providedFormNumber = new JLabel(formNumber);
        providedFormNumber.setFont(new Font("Raleway", Font.BOLD, 14));
        providedFormNumber.setBounds(760, 10, 60,  30);
        add(providedFormNumber);


        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Raleway", Font.BOLD, 14));
        submitButton.setBounds(280, 700, 100,30);
        submitButton.setForeground(Color.WHITE);
        submitButton.setBackground(Color.BLACK);
        submitButton.addActionListener(this);
        add(submitButton);


        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Raleway", Font.BOLD, 14));
        cancelButton.setBounds(480, 700, 100,30);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBackground(Color.BLACK);
        cancelButton.addActionListener(this);
        add(cancelButton);


        getContentPane().setBackground(new Color(212, 241, 217));
        setLayout(null);
        setSize(850, 800);
        setLocation(400, 20);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String atype = null;
        if(savingsRadioButton.isSelected())
            atype = "Savings  Account";
        else if(fixedDepositRadioButton.isSelected())
            atype = "Fixed Deposit Account";
        else if(currentRadioButton.isSelected())
            atype = "Current Account";
        else if(depositRadioButton.isSelected())
            atype = "Deposit Account";


        Random random = new Random();
        long firstSevenDigit = (random.nextLong() % 90000000L) + 1409963000000000L;
        String cardNo = "" + Math.abs(firstSevenDigit);


        long firstThreeDigit = (random.nextLong() % 9000L) + 1000L;
        String pin  = "" + Math.abs(firstThreeDigit);


        String facility = "";
        if(serviceOne.isSelected())
            facility = facility + "ATM CARD";
        else if (serviceTwo.isSelected())
            facility = facility + "Internet Banking";
        else if(serviceThree.isSelected())
            facility = facility + "Mobile Banking";
        else if(serviceFour.isSelected())
            facility = facility + "EMAIL Alerts";
        else if(serviceFive.isSelected())
            facility = facility + "Cheque Book";
        else if(serviceSix.isSelected())
            facility = facility + "E-Statement";


        try{

            if(e.getSource() == submitButton){
                if(atype.equals("")){
                    JOptionPane.showMessageDialog(null,"Fill all the fields");
                }else{
                    DBConnection dbConnection = new DBConnection();
                    String queryOne = "insert into signupthree values('"+formNumber+"', '"+atype+"', '"+cardNo+"', '"+pin+"', '"+facility+"')";
                    String queryTwo = "insert into login values('"+formNumber+"', '"+cardNo+"', '"+pin+"')";

                    dbConnection.statement.executeUpdate(queryOne);
                    dbConnection.statement.executeUpdate(queryTwo);

                    JOptionPane.showMessageDialog(null, "Card Number :"+cardNo+"\n Pin :"+pin);
                    new Login();
                    setVisible(false);
                }
            }else if(e.getSource() == cancelButton){
                System.exit(0);
            }

        }catch (Exception ex){
            ex.printStackTrace();
        }

    }
}
