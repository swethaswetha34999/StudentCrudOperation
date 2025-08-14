import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBClass {
	//server details
	String url="jdbc:mysql://localhost/aim";
	String user="root";
	String psw="loakash05";
	
	Connection con;
	
	public  DBClass() throws SQLException
	{
		con=DriverManager.getConnection(url,user,psw);
	}
	
	public int add(String name, String date, String gender, String course, int fees) throws SQLException
	{
		String q="insert into StudentDB(SName, SDate, SGender, SCourse, SFees) values(?,?,?,?,?)";
		PreparedStatement pst=con.prepareStatement(q);
		pst.setString(1, name);
		pst.setString(2, date);
		pst.setString(3, gender);
		pst.setString(4, course);
		pst.setInt(5, fees);
		
		int r=pst.executeUpdate();
		return r;
		
}
	
	public void view() throws SQLException{
		Statement smt=con.createStatement();
		String q="Select * from StudentDB order by SName";
				ResultSet rs=smt.executeQuery(q);
				int k=0;
				//fetch
				while(rs.next())
				{
					System.out.println("\nRegNO : "+rs.getInt(1));
					System.out.println("Name : "+rs.getString(2));
					System.out.println("DOB : "+rs.getString(3));

					System.out.println("Gender : "+rs.getString(4));

					System.out.println("Course : "+rs.getString(5));

					System.out.println("Fees : "+rs.getInt(6));
					k++;
				}
				System.out.println("total no of students records : "+k);
		
		
	}

	public void view(int id) throws SQLException{
		
		String q="Select SName,SDate, SGender, SCourse, SFees from StudentDB where SRegno=?";
		PreparedStatement pst=con.prepareStatement(q);
		pst.setInt(1, id);
				ResultSet rs=pst.executeQuery();
				int k=0;
				//fetch
				while(rs.next())
				{
					System.out.println("RegNO : "+id);
					System.out.println("Name : "+rs.getString(1));
					System.out.println("DOB : "+rs.getString(2));

					System.out.println("Gender : "+rs.getString(3));

					System.out.println("Course : "+rs.getString(4));

					System.out.println("Fees : "+rs.getInt(5));
					k++;
				}
				if(k==0) {
					System.out.println("No records found!!");
				}
		
		
	}
	
	public int edit(int id,int fees)throws SQLException
	{
		String q="update StudentDB set SFees=? where SRegno=?";
		PreparedStatement pst=con.prepareStatement(q);
		pst.setInt(1, id);
		pst.setInt(2, fees);
		
		int r=pst.executeUpdate();
		return r;
	}
	
	public int remove(int id)throws SQLException
	{
		String q="delete from StudentDB where SRegno=?";
		PreparedStatement pst=con.prepareStatement(q);
		pst.setInt(1, id);
	
		
		int r=pst.executeUpdate();
		return r;
	}
}
	
