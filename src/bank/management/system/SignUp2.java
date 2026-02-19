package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SignUp2 extends JFrame implements ActionListener {

    String formNumber;
    JComboBox religionComboBox, categoryComboBox, incomeComboBox, educationComboBox, occupationComboBox;
    JTextField panCardNumberText, aadharCardNumberText;
    JRadioButton yesRadioButton, noRadioButton, existingRadioButton, notExistingRadioButton;
    JButton nextButton;

    public SignUp2(String first){
        super("APPLICATION FORM");

        ImageIcon imageIcon1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.jpeg"));
        Image image1 = imageIcon1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon renderedImage = new ImageIcon(image1);
        JLabel jImageLabel = new JLabel(renderedImage);
        jImageLabel.setBounds(150, 10, 100, 100);
        add(jImageLabel);

        this.formNumber = first;

        JLabel pageAddress = new JLabel("Page 2 :");
        pageAddress.setFont(new Font("Raleway", Font.BOLD, 22));
        pageAddress.setBounds(300, 30, 600, 40);
        add(pageAddress);


        JLabel additionalInfo = new JLabel("Additional Details :");
        additionalInfo.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalInfo.setBounds(300, 60, 600, 40);
        add(additionalInfo);


        JLabel religionLabel = new JLabel("Religion :");
        religionLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        religionLabel.setBounds(100, 120, 100, 30);
        add(religionLabel);


        String[] religion = {"Hindu", "Muslim", "Christian", "other"};
        religionComboBox = new JComboBox(religion);
        religionComboBox.setBackground(new Color(212, 241, 217));
        religionComboBox.setFont(new Font("Raleway", Font.BOLD, 14));
        religionComboBox.setBounds(350, 120, 320,30);
        add(religionComboBox);


        JLabel categoryLabel = new JLabel("Category :");
        categoryLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        categoryLabel.setBounds(100, 170, 100, 30);
        add(categoryLabel);


        String[] category = {"General", "OBC", "SC", "ST", "OTHER"};
        categoryComboBox = new JComboBox(category);
        categoryComboBox.setBackground(new Color(212, 241, 217));
        categoryComboBox.setFont(new Font("Raleway", Font.BOLD, 14));
        categoryComboBox.setBounds(350, 170, 320,30);
        add(categoryComboBox);


        JLabel incomeLabel = new JLabel("Income :");
        incomeLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        incomeLabel.setBounds(100, 220, 100, 30);
        add(incomeLabel);


        String[] incomeCategory = {"Null", "<1,50,000", "<2,50,000", "<5,00,000", "Upto 10,00,000", "Above 10,00,000"};
        incomeComboBox = new JComboBox(incomeCategory);
        incomeComboBox.setBackground(new Color(212, 241, 217));
        incomeComboBox.setFont(new Font("Raleway", Font.BOLD, 14));
        incomeComboBox.setBounds(350, 220, 320,30);
        add(incomeComboBox);


        JLabel educationLabel = new JLabel("Education :");
        educationLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        educationLabel.setBounds(100, 270, 150, 30);
        add(educationLabel);


        String[] educationCategory = {"Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "OTHER"};
        educationComboBox = new JComboBox(educationCategory);
        educationComboBox.setBackground(new Color(212, 241, 217));
        educationComboBox.setFont(new Font("Raleway", Font.BOLD, 14));
        educationComboBox.setBounds(350, 270, 320,30);
        add(educationComboBox);


        JLabel occupationLabel = new JLabel("Occupation :");
        occupationLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        occupationLabel.setBounds(100, 320, 150, 30);
        add(occupationLabel);


        String[] occupationCategory = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"};
        occupationComboBox = new JComboBox(occupationCategory);
        occupationComboBox.setBackground(new Color(212, 241, 217));
        occupationComboBox.setFont(new Font("Raleway", Font.BOLD, 14));
        occupationComboBox.setBounds(350, 320, 320,30);
        add(occupationComboBox);


        JLabel panCardLabel = new JLabel("Pan Number :");
        panCardLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        panCardLabel.setBounds(100, 370, 150, 30);
        add(panCardLabel);


        panCardNumberText = new JTextField();
        panCardNumberText.setFont(new Font("Raleway", Font.BOLD, 18));
        panCardNumberText.setBounds(350, 370, 320, 30);
        add(panCardNumberText);


        JLabel aadharCardLabel = new JLabel("Aadhar Number :");
        aadharCardLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        aadharCardLabel.setBounds(100, 420, 180, 30);
        add(aadharCardLabel);


        aadharCardNumberText = new JTextField();
        aadharCardNumberText.setFont(new Font("Raleway", Font.BOLD, 18));
        aadharCardNumberText.setBounds(350, 420, 320, 30);
        add(aadharCardNumberText);


        JLabel seniorCitizenLabel = new JLabel("Senior Citizen :");
        seniorCitizenLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        seniorCitizenLabel.setBounds(100, 470, 180, 30);
        add(seniorCitizenLabel);


        yesRadioButton = new JRadioButton("Yes");
        yesRadioButton.setFont(new Font("Raleway", Font.BOLD, 14));
        yesRadioButton.setBackground(new Color(212, 241, 217));
        yesRadioButton.setBounds(350, 470, 100, 30);
        add(yesRadioButton);


        noRadioButton = new JRadioButton("No");
        noRadioButton.setFont(new Font("Raleway", Font.BOLD, 14));
        noRadioButton.setBackground(new Color(212, 241, 217));
        noRadioButton.setBounds(450, 470, 100, 30);
        add(noRadioButton);

        ButtonGroup snrCitizenButtonGroup = new ButtonGroup();
        snrCitizenButtonGroup.add(yesRadioButton);
        snrCitizenButtonGroup.add(noRadioButton);


        JLabel existingAccountLabel = new JLabel("Existing Account :");
        existingAccountLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        existingAccountLabel.setBounds(100, 540, 180, 30);
        add(existingAccountLabel);


        existingRadioButton = new JRadioButton("Yes");
        existingRadioButton.setFont(new Font("Raleway", Font.BOLD, 14));
        existingRadioButton.setBackground(new Color(212, 241, 217));
        existingRadioButton.setBounds(350, 540, 100, 30);
        add(existingRadioButton);


        notExistingRadioButton = new JRadioButton("No");
        notExistingRadioButton.setFont(new Font("Raleway", Font.BOLD, 14));
        notExistingRadioButton.setBackground(new Color(212, 241, 217));
        notExistingRadioButton.setBounds(450, 540, 100, 30);
        add(notExistingRadioButton);


        ButtonGroup existingAccntButtonGroup = new ButtonGroup();
        existingAccntButtonGroup.add(existingRadioButton);
        existingAccntButtonGroup.add(notExistingRadioButton);


        JLabel formNumberLabel = new JLabel("Form No :");
        formNumberLabel.setFont(new Font("Raleway", Font.BOLD, 14));
        formNumberLabel.setForeground(Color.BLACK);
        formNumberLabel.setBounds(700, 10, 100, 30);
        add(formNumberLabel);


        JLabel formNumberOfApplication = new JLabel(formNumber);
        formNumberOfApplication.setFont(new Font("Raleway", Font.BOLD, 14));
        formNumberOfApplication.setForeground(Color.BLACK);
        formNumberOfApplication.setBounds(760, 10, 100, 30);
        add(formNumberOfApplication);


        nextButton = new JButton("Next");
        nextButton.setFont(new Font("Raleway", Font.BOLD, 14));
        nextButton.setBackground(Color.WHITE);
        nextButton.setForeground(Color.BLACK);
        nextButton.setBounds(570,640,100,30);
        nextButton.addActionListener(this);
        add(nextButton);

        setLayout(null);
        setSize(850, 750);
        setLocation(450, 80);
        getContentPane().setBackground(new Color(212, 241, 217));
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String religion = (String) religionComboBox.getSelectedItem();
        String category = (String)categoryComboBox.getSelectedItem();
        String income = (String)incomeComboBox.getSelectedItem();
        String education = (String) educationComboBox.getSelectedItem();
        String occupation = (String) occupationComboBox.getSelectedItem();

        String panNumber =  panCardNumberText.getText();
        String aadharCardNumber =  aadharCardNumberText.getText();

        String seniorCitizen = null;
        if (yesRadioButton.isSelected())
            seniorCitizen = "yes";
        else if(noRadioButton.isSelected())
            seniorCitizen = "no";


        String isExistingAccount = null;
        if(existingRadioButton.isSelected())
            isExistingAccount = "yes";
        else if(notExistingRadioButton.isSelected())
            isExistingAccount = "no";

        try{

            if(panNumber.equals("") || aadharCardNumber.equals("")){
                JOptionPane.showMessageDialog(null, "Fill all the fields");
            }else{
                DBConnection dbConnection = new DBConnection();
                String query = "insert into signuptwo values('"+formNumber+"', '"+religion+"', '"+category+"', '"+income+"', '"+education+"', '"+occupation+"', '"+panNumber+"', '"+aadharCardNumber+"', '"+seniorCitizen+"', '"+isExistingAccount+"')";
                dbConnection.statement.executeUpdate(query);
                new SignUp3(formNumber);
                setVisible(false);
            }

        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
