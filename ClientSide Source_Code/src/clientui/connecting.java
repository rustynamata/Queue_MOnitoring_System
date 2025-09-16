package clientui;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
public class connecting {
    OtherFunctions otf = new OtherFunctions();
    String date = otf.Date();
    String time = otf.Time();
    // JDBC URL, username, and password of MySQL server
    private static final String USER = "Damson";
    private static final String PASSWORD = "daMNson_123";
    private static Connection conn;
    public  Statement state;
    public PreparedStatement ps;
    public ResultSet rs;
    public Connection open(String IPv4) throws ClassNotFoundException {
        String URL = String.format("jdbc:mysql://%s:3306/systemdb",IPv4);
        String URL1 = String.format("jdbc:mysql://%s:3306",IPv4);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            return conn;
            
        } catch (SQLException e) {
            e.printStackTrace();
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(URL1, USER, PASSWORD);
                db_query("CREATE DATABASE systemdb");
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
                return conn;
            }catch (SQLException ex) {
                return null;
            }
            
            
        }
    }
    public void db_query (String query)
    {
        try {
                state = conn.createStatement();
                state.execute(query);
                state.close();   
            }
        catch (SQLException exception) {
            System.out.println(exception);
        }
    }
     // function ends
    
    public void RegFn(String Name,String MiddleName,String LastName,String Gender,String Gmail,String AppPass,String UserName,String Password, String Office){
       
        try {
             String sql = "INSERT INTO Accounts(Name, MiddleName, LastName, Gender, Gmail, AppPass, UserName, Password, OfficeName) VALUE ( ?, ?, ?, ?, ?, ?, ?, ?,?)";
             try (PreparedStatement preparedStatement = conn.prepareStatement(sql)) {
                    // Set values for the parameters
                    preparedStatement.setString(1, Name);
                    preparedStatement.setString(2, MiddleName);
                    preparedStatement.setString(3, LastName);
                    preparedStatement.setString(4, Gender);
                    preparedStatement.setString(5, Gmail);
                    preparedStatement.setString(6, AppPass);
                    preparedStatement.setString(7, UserName);
                    preparedStatement.setString(8, Password);
                    preparedStatement.setString(9, Office);
                    int rowsAffected = preparedStatement.executeUpdate();
                    System.out.println(rowsAffected + " row(s) affected.");
                }

                    //statement.close();
        }catch (SQLException exception) {
            System.out.println(exception);
        }
    }
     public void AppointFn(int PriorityNum, String Name,String LastName,String Gender,String Gmail,String Purpose,String Fill_outTime ){
        try {
             String sql = "INSERT INTO "+date+"Appointee(PriorityNumber, Name, LastName, Gender, Gmail,Purpose, Time_Appointing) VALUE ( ?, ?, ?, ?, ?,?,?)";
             try (PreparedStatement preparedStatement = conn.prepareStatement(sql)) {
                    // Set values for the parameters
                    preparedStatement.setInt(1, PriorityNum);
                    preparedStatement.setString(2, Name);
                    preparedStatement.setString(3, LastName);
                    preparedStatement.setString(4, Gender);
                    preparedStatement.setString(5, Gmail);
                    preparedStatement.setString(6, Purpose);
                    preparedStatement.setString(6, Purpose);
                    preparedStatement.setString(7, Fill_outTime);
                    int rowsAffected = preparedStatement.executeUpdate();
                    System.out.println(rowsAffected + " row(s) affected.");
                }

                    //statement.close();
        }catch (SQLException exception) {
            System.out.println(exception);
        }
    }
     public void close ()
    {
        try {
            conn.close();   
            }
        catch (SQLException exception) {
            System.out.println(exception);
        }
    }
    public int AppointNum(){
             try {
            final String queryCheck = "SELECT PriorityNumber from "+date+"Appointee";
            try {
                ps = conn.prepareStatement(queryCheck);
            } catch (SQLException ex) {
                Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
            }
            rs = ps.executeQuery();
            while(rs.next()) {
              if(rs.isLast()) {
                  System.out.println(rs.getInt(1));
                  return rs.getInt(1);
                }
            }
            return 000;
        } catch (SQLException ex) {
            Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
            return 000;
        }
     }
     public int nextBtnFetch(){
     try {
            final String queryCheck = "SELECT * FROM "+date+"Appointee WHERE Status IS NULL OR Status = ''";
            try {
                ps = conn.prepareStatement(queryCheck);
            } catch (SQLException ex) {
                Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
            }
            rs = ps.executeQuery();
            if(rs.next()){
                System.out.println(rs.getInt(1)+rs.getString(2)+" "+rs.getString(6)+" "+rs.getString(7));
                return rs.getInt(1);
            }
            return 0;
        } catch (SQLException ex) {
            Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
            return 0;
        } 
     
     }
     public void uptStatus(int Prio, String start){
      String done = "Done";
      String updateQuery = "UPDATE "+date+"Appointee SET Status = ?,Time_Start = ?, Time_Finnish = ? WHERE PriorityNumber = ?";
        try {
            ps = conn.prepareStatement(updateQuery);
            ps.setString(1, done);
             ps.setString(2, start);
            ps.setString(3, time);
           
            ps.setInt(4, Prio);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Update successful. " + rowsAffected + " rows affected.");
            } else {
                System.out.println("Update failed. No rows affected.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
        }
     
     }
     
     public String takemail(String Username){
         System.out.println(Username);
     final String queryCheck = "SELECT * from Accounts where UserName = ?";
     try {
                ps = conn.prepareStatement(queryCheck);
                ps.setString(1, Username);
                rs = ps.executeQuery();
                
                if(rs.next()) {
                    
                    return rs.getString("Gmail");
                }
        } catch (SQLException ex) {
            Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
        }return null;
     }
     public String takekey(String Username){
         final String queryCheck = "SELECT * from Accounts where UserName = ?";
     try {
                ps = conn.prepareStatement(queryCheck);
                ps.setString(1, Username);
                rs = ps.executeQuery();
                
                if(rs.next()) {
                    
                    return rs.getString("AppPass");
                }
            
        } catch (SQLException ex) {
            Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
        }return null;
     }
    
    public boolean log_inFn(String username, String password){
        try {
            final String queryCheck = "SELECT * from Accounts WHERE Username = ?";
            try {
                ps = conn.prepareStatement(queryCheck);
            } catch (SQLException ex) {
                Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
            }
            ps.setString(1, username);
            rs = ps.executeQuery();
            if(rs.next()){
                return rs.getString("UserName").equals(username) && rs.getString("Password").equals(password);
            }
            return false;
        } catch (SQLException ex) {
            Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }  
     }

     public String take5thmail(int fifth){
     final String queryCheck = "SELECT * from "+date+"Appointee where PriorityNumber = ?";
     try {
                ps = conn.prepareStatement(queryCheck);
                ps.setInt(1, fifth+5);
                rs = ps.executeQuery();
                if(rs.next()) {
                    System.out.println(rs.getString("Gmail"));
                    return rs.getString("Gmail");
                }
        } catch (SQLException ex) {
            Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
        }return null;
     
     }
     public String username(){
     final String queryCheck = "SELECT * from Accounts where State =\"Online\"";
     try {
                ps = conn.prepareStatement(queryCheck);
                rs = ps.executeQuery();
                
                if(rs.next()) {
                    
                    return rs.getString("UserName");
                }
        } catch (SQLException ex) {
            Logger.getLogger(connecting.class.getName()).log(Level.SEVERE, null, ex);
        }return null;
     }
}