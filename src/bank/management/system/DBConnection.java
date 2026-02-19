package bank.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {

    Connection connection;
    Statement statement;

    public DBConnection(){
        try{
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/banksystem", "root", "ajmal123");
            statement = connection.createStatement();


        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
