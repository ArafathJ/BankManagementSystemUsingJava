package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SignUp extends JFrame implements ActionListener {

    Random random = new Random();
    long fourDigitNumber = (random.nextLong() % 9000L) + 1000L;
    String first = "" + Math.abs(fourDigitNumber);

    JTextField userName, userFatherName, userEmailAddress, userResidenceAddress, userCityPlace, userPinCode, userState;
    JDateChooser dateChooser;
    JRadioButton maleRadioButton, femaleRadioButton;
    JButton nextButton;
    public SignUp(){
        super("APPLICATION FORM");


        // BANK ICON
        ImageIcon imageIcon1 = new ImageIcon(ClassLoader.getSystemResource("icon/Bank.jpeg"));
        Image image1 = imageIcon1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon renderedImage1 = new ImageIcon(image1);
        JLabel jImageIcon = new JLabel(renderedImage1);
        jImageIcon.setBounds(25, 10, 100, 100);
        add(jImageIcon);


        // APPLICATION FORM NUMBER LABEL
        JLabel applicationFormNumber = new JLabel("Application Form Number: "+first);
        applicationFormNumber.setBounds(130, 20, 600, 40);
        applicationFormNumber.setForeground(Color.BLACK);
        applicationFormNumber.setFont(new Font("Raleway", Font.BOLD, 38));
        add(applicationFormNumber);


        // PAGE NUMBER 1
        JLabel pageNumber = new JLabel("Page 1");
        pageNumber.setFont(new Font("Raleway", Font.BOLD, 22));
        pageNumber.setForeground(Color.BLACK);
        pageNumber.setBounds(330, 70, 600, 30);
        add(pageNumber);


        // Personal Information
        JLabel personalInfo  = new JLabel("Personal Details: ");
        personalInfo.setFont(new Font("Raleway", Font.BOLD, 22));
        personalInfo.setForeground(Color.BLACK);
        personalInfo.setBounds(290, 90, 600, 30);
        add(personalInfo);


        // Name Label
        JLabel nameLabel = new JLabel("Name : ");
        nameLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        nameLabel.setForeground(Color.BLACK);
        nameLabel.setBounds(100, 190, 100, 30);
        add(nameLabel);


        // Enter Name by User
        userName = new JTextField();
        userName.setFont(new Font("Raleway", Font.BOLD, 14));
        userName.setBounds(350, 190, 400, 30);
        add(userName);


        // Father Name Label
        JLabel fatherName = new JLabel("Father's Name :");
        fatherName.setFont(new Font("Raleway", Font.BOLD, 20));
        fatherName.setBounds(100, 240, 200, 30);
        fatherName.setForeground(Color.BLACK);
        add(fatherName);


        // Enter Father Name of User
        userFatherName = new JTextField();
        userFatherName.setBounds(350, 240, 400, 30);
        userFatherName.setFont(new Font("Raleway", Font.BOLD, 14));
        add(userFatherName);


        // Date Of Birth Label
        JLabel dateOfBirthLabel = new JLabel("Date Of Birth :");
        dateOfBirthLabel.setForeground(Color.BLACK);
        dateOfBirthLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        dateOfBirthLabel.setBounds(100, 290, 200, 30);
        add(dateOfBirthLabel);


        // Calender
        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105, 105, 105));
        dateChooser.setBounds(350, 290, 400, 30);
        add(dateChooser);


        // Gender Label
        JLabel genderLabel = new JLabel("Gender :");
        genderLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        genderLabel.setForeground(Color.BLACK);
        genderLabel.setBounds(100, 340, 100, 30);
        add(genderLabel);


        // Radio Button For Male
        maleRadioButton = new JRadioButton("Male");
        maleRadioButton.setFont(new Font("Raleway", Font.BOLD, 14));
        maleRadioButton.setBackground(new Color(212, 241, 217));
        maleRadioButton.setBounds(350, 340, 100, 30);
        add(maleRadioButton);


        // Radio Button For Female
        femaleRadioButton = new JRadioButton("Female");
        femaleRadioButton.setFont(new Font("Raleway", Font.BOLD,  14));
        femaleRadioButton.setBackground(new Color(212, 241, 217));
        femaleRadioButton.setBounds(450, 340, 100, 30);
        add(femaleRadioButton);


        // GROUPING THE GENDER RADIO BUTTONS TO SELECT ONLY ONE GENDER AT A TIME
        ButtonGroup genderButtonGroup = new ButtonGroup();
        genderButtonGroup.add(maleRadioButton);
        genderButtonGroup.add(femaleRadioButton);


        // LABEL FOR EMAIL ADDRESS
        JLabel emailLabel = new JLabel("Email address :");
        emailLabel.setForeground(Color.BLACK);
        emailLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        emailLabel.setBounds(100, 390, 150, 30);
        add(emailLabel);


        // TEXT FIELD FOR EMAIL ADDRESS
        userEmailAddress = new JTextField();
        userEmailAddress.setBounds(350, 390, 400,  30);
        userEmailAddress.setFont(new Font("Raleway", Font.BOLD, 14));
        add(userEmailAddress);


        // USER RESIDENCE ADDRESS LABEL
        JLabel userAddressLabel = new JLabel("Residential Address :");
        userAddressLabel.setForeground(Color.BLACK);
        userAddressLabel.setBounds(100, 440, 250, 30);
        userAddressLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        add(userAddressLabel);


        // USER RESIDENCE ADDRESS TEXT FIELD
        userResidenceAddress = new JTextField();
        userResidenceAddress.setBounds(350, 440, 400, 30);
        userResidenceAddress.setFont(new Font("Raleway", Font.BOLD, 14));
        add(userResidenceAddress);


        // USER LIVING CITY
        JLabel userCity = new JLabel("City :");
        userCity.setForeground(Color.BLACK);
        userCity.setBounds(100, 490, 250, 30);
        userCity.setFont(new Font("Raleway", Font.BOLD, 20));
        add(userCity);


        // USER CITY TEXT FIELD
        userCityPlace = new JTextField();
        userCityPlace.setBounds(350, 490, 400, 30);
        userCityPlace.setFont(new Font("Raleway", Font.BOLD, 14));
        add(userCityPlace);


        // USER PIN CODE LABEL
        JLabel userPinCodeLabel = new JLabel("Pin Code :");
        userPinCodeLabel.setForeground(Color.BLACK);
        userPinCodeLabel.setBounds(100, 540, 200, 30);
        userPinCodeLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        add(userPinCodeLabel);


        // PIN CODE TEXT FIELD
        userPinCode = new JTextField();
        userPinCode.setBounds(350, 540, 400, 30);
        userPinCode.setFont(new Font("Raleway", Font.BOLD, 14));
        add(userPinCode);


        // STATE LABEL
        JLabel userStateLabel = new JLabel("State :");
        userStateLabel.setForeground(Color.BLACK);
        userStateLabel.setBounds(100, 590, 100, 30);
        userStateLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        add(userStateLabel);


        // STATE TEXT FIELD
        userState = new JTextField();
        userState.setBounds(350, 590, 400, 30);
        userState.setFont(new Font("Raleway", Font.BOLD, 14));
        add(userState);


        // NEXT BUTTON
        nextButton = new JButton("Next");
        nextButton.setFont(new Font("Raleway", Font.BOLD, 14));
        nextButton.setBackground(Color.BLACK);
        nextButton.setForeground(Color.WHITE);
        nextButton.setBounds(650, 700, 80, 30);
        nextButton.addActionListener(this);
        add(nextButton);

        getContentPane().setBackground(new Color(212, 241, 217));
        setLayout(null);
        setSize(850, 800);
        setLocation(360, 40);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String formNumber = first;
        String name = userName.getText();
        String fName = userFatherName.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if(maleRadioButton.isSelected()){
            gender = "Male";
        }else if(femaleRadioButton.isSelected()){
            gender = "Female";
        }
        String email = userEmailAddress.getText();
        String address = userResidenceAddress.getText();
        String city = userCityPlace.getText();
        String pincode = userPinCode.getText();
        String state = userState.getText();

        try{
            if(userName.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Fill all the fields");
            }else{
                DBConnection connection = new DBConnection();
                String query = "insert into signup values('"+formNumber+"', '"+name+"', '"+fName+"', '"+dob+"', '"+gender+"', '"+email+"', '"+address+"', '"+city+"', '"+pincode+"', '"+state+"')";
                connection.statement.executeUpdate(query);

                new SignUp2(first);
                setVisible(false);

            }
        }catch (Exception E){
            E.printStackTrace();
        }
    }
}
