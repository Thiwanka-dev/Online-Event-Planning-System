package OnlineEventPackage;

import java.sql.*;

public class UserController {

    // validate login credentials
    public static boolean validateUser(String username, String password, String role) {
    	
        boolean isValid = false;
        try (Connection con = dbConnection.getConnection()) {
        	
            String query = "SELECT * FROM users WHERE username=? AND password=? AND role=?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
            	
                isValid = true;
                
            }
            
        } catch(Exception e) {
        	
            e.printStackTrace();
            
        }
        return isValid;
    }

    //check if a username already exists
    public static boolean usernameExists(String username) {
    	
        boolean exists = false;
        try (Connection con = dbConnection.getConnection()) {
        	
            String query = "SELECT * FROM users WHERE username=?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            exists = rs.next();
            
        }catch (Exception e) {
        	
            e.printStackTrace();
            
        }
        return exists;
        
    }

    //register a new guest user
    public static boolean registerGuest(String username, String password, String email) {
    	
        boolean success = false;
        try (Connection con = dbConnection.getConnection()) {
        	
            String query = "INSERT INTO users (username, password, email, role) VALUES (?, ?, ?, 'Guest')";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, email);

            int rows = stmt.executeUpdate();
            success = rows > 0;
            
        }catch (Exception e) {
        	
            e.printStackTrace();
            
        }
        return success;
        
    }

    //Method for Admin to add a manager
    public static boolean addManager(String username, String password, String email, String role) {
    	
        boolean success = false;
        try (Connection con = dbConnection.getConnection()) {
        	
            String query = "INSERT INTO users (username, password, email, role) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, email);
            stmt.setString(4, role);

            int rows = stmt.executeUpdate();
            success = rows > 0;
            
        }catch (Exception e) {
        	
            e.printStackTrace();
            
        }
        return success;
        
    }
    
}
