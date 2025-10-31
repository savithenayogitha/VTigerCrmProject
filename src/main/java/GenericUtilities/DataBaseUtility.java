package GenericUtilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DataBaseUtility {
	
	public Connection con=null;
	
    public Connection  connectToDatabase() throws SQLException {
	 Driver dobj=new Driver();
	 DriverManager.registerDriver(dobj);
	 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/project", "root", "Dhoniyogi@96");
	 return con;
	}
	
	public Connection  connectToDatabase(String url,String un,String pswd) throws SQLException {
		 Driver dobj=new Driver();
		 DriverManager.registerDriver(dobj);
		 con = DriverManager.getConnection(url,un,pswd);
		 return con;
	}
	
	public ResultSet fetchDataFromDatabase(String query) throws SQLException {
		Statement stat = con.createStatement();
		ResultSet result = stat.executeQuery(query);
		return result;
	}
	
	public int updateDataToDatabase(String query) throws SQLException {
		Statement stat = con.createStatement();
		int result = stat.executeUpdate(query);
		return result;
	}
	
	public void closeDBConnection() throws SQLException {
		con.close();
	}
	 
	 
	 
	 

}
