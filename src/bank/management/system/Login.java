package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;

public class Login extends JFrame implements ActionListener {

    JLabel jLabelForHeader, jLabelForCardNumber, jLabelForPinNumber;
    JTextField textFieldForCardNumber;
    JPasswordField passwordFieldForPinNumber;
    JButton signInButton, clearButton, signUpButton;

    public Login(){
        super("Bank Management System");

        // For First Image
        ImageIcon imageIcon_1 = new ImageIcon(ClassLoader.getSystemResource("Icon/Bank.jpeg"));
        Image image_1 = imageIcon_1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon imageIconRender_1 = new ImageIcon(image_1);
        JLabel jImage_1 = new JLabel(imageIconRender_1);
        jImage_1.setBounds(350,10,100,100);
        add(jImage_1);

        // For Second Image
        ImageIcon imageIcon_2 = new ImageIcon(ClassLoader.getSystemResource("Icon/Card.jpeg"));
        Image image_2 = imageIcon_2.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon imageIconRender_2 = new ImageIcon(image_2);
        JLabel jImage_2 = new JLabel(imageIconRender_2);
        jImage_2.setBounds(630, 350, 100, 100);
        add(jImage_2);


        // HEADER LABEL "WELCOME TO ATM" MESSAGE
        jLabelForHeader = new JLabel("WELCOME TO ATM");
        jLabelForHeader.setForeground(Color.WHITE);
        jLabelForHeader.setFont(new Font("AvantGarde", Font.BOLD, 38));
        jLabelForHeader.setBounds(230, 125, 450, 40);
        add(jLabelForHeader);


        // CARD NUMBER LABEL
        jLabelForCardNumber = new JLabel("Card Number: ");
        jLabelForCardNumber.setFont(new Font("Railway",Font.BOLD, 28));
        jLabelForCardNumber.setForeground(Color.WHITE);
        jLabelForCardNumber.setBounds(150, 190, 375, 30);
        add(jLabelForCardNumber);


        // PIN NUMBER LABEL
        jLabelForPinNumber = new JLabel("Pin Number: ");
        jLabelForPinNumber.setFont(new Font("Railway", Font.BOLD, 28));
        jLabelForPinNumber.setForeground(Color.WHITE);
        jLabelForPinNumber.setBounds(150, 250, 375, 30);
        add(jLabelForPinNumber);


        // TEXT FIELD FOR CARD NUMBER
        textFieldForCardNumber = new JTextField(15);
        textFieldForCardNumber.setBounds(350, 190, 230, 30);
        textFieldForCardNumber.setFont(new Font("Arial", Font.BOLD, 18));
        add(textFieldForCardNumber);


        // TEXT FIELD FOR PIN NUMBER
        passwordFieldForPinNumber = new JPasswordField(15);
        passwordFieldForPinNumber.setBounds(350, 250, 230, 30);
        passwordFieldForPinNumber.setFont(new Font("Arial", Font.BOLD, 18));
        add(passwordFieldForPinNumber);


        // SIGN IN BUTTON
        signInButton = new JButton("SIGN IN");
        signInButton.setFont(new Font("Arial", Font.BOLD, 14));
        signInButton.setForeground(Color.WHITE);
        signInButton.setBackground(Color.BLACK);
        signInButton.setBounds(300, 300, 100, 30);
        signInButton.addActionListener(this);
        add(signInButton);


        // CLEAR BUTTON
        clearButton = new JButton("CLEAR");
        clearButton.setBackground(Color.BLACK);
        clearButton.setForeground(Color.WHITE);
        clearButton.setBounds(430, 300, 100, 30);
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.addActionListener(this);
        add(clearButton);


        // SIGN UP BUTTON
        signUpButton = new JButton("SIGN UP");
        signUpButton.setForeground(Color.WHITE);
        signUpButton.setBackground(Color.BLACK);
        signUpButton.setFont(new Font("Arial", Font.BOLD, 14));
        signUpButton.setBounds(300, 350, 230, 30);
        signUpButton.addActionListener(this);
        add(signUpButton);


        // For Background
        ImageIcon imageIcon_3 = new ImageIcon(ClassLoader.getSystemResource("Icon/BackLog.jpeg"));
        Image image_3 = imageIcon_3.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon imageIconRender_3 = new ImageIcon(image_3);
        JLabel jImage_3 = new JLabel(imageIconRender_3);
        jImage_3.setBounds(0, 0, 850, 480);
        add(jImage_3);



        setLayout(null);// by default JFrame provides BorderLayout so, I am ignoring it
        setSize(850, 480);
        setLocation(450, 200);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object eventSource = e.getSource();
        if(eventSource == signInButton){

            DBConnection dbConnection = new DBConnection();
            String cardno = (String)textFieldForCardNumber.getText();
            String  pin = passwordFieldForPinNumber.getText();
            String query = "select * from login where card_number = '"+cardno+"' and pin = '"+pin+"'";

            try {
                ResultSet resultSet = dbConnection.statement.executeQuery(query);
                if(resultSet.next()){
                    setVisible(false);
                    new Home(pin);
                }else{
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
                }
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }


        }else if(eventSource == signUpButton){

            setVisible(false);
            new SignUp();

        }else if(eventSource == clearButton){
            textFieldForCardNumber.setText("");
            passwordFieldForPinNumber.setText("");
        }
    }

    static void main() {
        new Login();
    }
}
