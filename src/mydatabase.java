import java.sql.Connection;
import java.sql.DriverManager;

public class mydatabase {
    
    public static void main (String[]args){
        Connection conn = null;
        
        try{
            conn = DriverManager.getConnection ("jdbc:mysql://localhost:3306/attendance?autoReconnect=true&useSSL=false","Joe Neil","1288121055");
            if(conn!=null)
            {
                System.out.println("connected to the database succesfully");
            }
        }catch(Exception e)
        {
            System.out.println("you are not connected to database");
        }
    }
    
}