
	import java.sql.*;

	public class JobDAO {

	    // 1. Register user
	    public void register(User u) throws Exception {
	        Connection con = DBConnection.getConnection();
	        String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, u.name);
	        ps.setString(2, u.email);
	        ps.setString(3, u.password);
	        ps.executeUpdate();
	    }

	    // 2. Login
	    public boolean login(String email, String password) throws Exception {
	        Connection con = DBConnection.getConnection();
	        String sql = "SELECT * FROM users WHERE email=? AND password=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, email);
	        ps.setString(2, password);
	        ResultSet rs = ps.executeQuery();
	        return rs.next();
	    }

	    // 3. Add job
	    public void addJob(Job j) throws Exception {
	        Connection con = DBConnection.getConnection();
	        String sql = "INSERT INTO jobs(title,company,location,salary) VALUES(?,?,?,?)";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, j.title);
	        ps.setString(2, j.company);
	        ps.setString(3, j.location);
	        ps.setDouble(4, j.salary);
	        ps.executeUpdate();
	    }

	    // 4. View jobs
	    public void viewJobs() throws Exception {
	        Connection con = DBConnection.getConnection();
	        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM jobs");

	        while (rs.next()) {
	            System.out.println(rs.getInt(1) + " " +
	                rs.getString(2) + " " +
	                rs.getString(3) + " " +
	                rs.getString(4) + " " +
	                rs.getDouble(5));
	        }
	    }

	    // 5. Apply job
	    public void apply(int userId, int jobId) throws Exception {
	        Connection con = DBConnection.getConnection();
	        String sql = "INSERT INTO applications(user_id,job_id) VALUES(?,?)";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, userId);
	        ps.setInt(2, jobId);
	        ps.executeUpdate();
	    }
	}

