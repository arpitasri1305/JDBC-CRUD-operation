package Helper;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnect {
    //singleton class
    public static Connection db_instance;
    private DBconnect(){

    }
    public static Connection getDBConnection(){
        if(DBconnect.db_instance == null){

            //logic
            try {
                Class.forName(DBconfig.getDbDriver());
                System.out.println("Driver loaded successfully");
            } catch (ClassNotFoundException e) {
                System.out.println("Driver connection Error"+e.getMessage());
            }

            //connection create
            try {
                DBconnect.db_instance = DriverManager.getConnection(DBconfig.getDbUrl(),DBconfig.getDbUser(),DBconfig.getDbPassword());
                System.out.println("DB Connected successfully");
            } catch (SQLException e) {
                System.out.println("Cannot connect to database"+e.getMessage());
            }
        }
        return DBconnect.db_instance;

    }

}
