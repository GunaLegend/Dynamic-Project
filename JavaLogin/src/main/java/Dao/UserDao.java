package Dao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDao {
	private static final String URL =
	        "jdbc:mysql://localhost:3306/User";
	    private static final String USER = "root";
	    private static final String PASSWORD = "(GUNAVENI.n)1";

	    public static Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(URL, USER, PASSWORD);
	    }


	public static boolean save (String email, String password) throws SQLException{
		String sql = "Insert into users(email,password) values (?,?)";
		PreparedStatement ps = getConnection().prepareStatement(sql);
		ps.setString(1, email);
		ps.setString(2, password);
		return (ps.executeUpdate()>0);
		
		
	}
	
	public static boolean get (String email , String password) throws SQLException {
		String sql ="Select * from users";
		PreparedStatement pstmt = getConnection().prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();
		
		while(rs.next()) {
			String em = rs.getString("email");
			String pass = rs.getString("password");
			
			if(em.equals(email)&&pass.equals(password)) {
				return true;
			}
			
		}
		return false;
	}
}
