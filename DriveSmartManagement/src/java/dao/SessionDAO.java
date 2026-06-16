package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.SessionBean;

public class SessionDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/drivesmart_db";
    private String jdbcUsername = "root"; 
    private String jdbcPassword = ""; 

    private final String INSERT_SESSION = "INSERT INTO Training_Sessions (student_name, branch_location, lesson_type, status) VALUES (?,?,?,?)";
    private final String SELECT_ALL_SESSIONS = "SELECT * FROM Training_Sessions ORDER BY branch_location ASC";
    
    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public boolean bookSession(SessionBean sessionBean){
        boolean rowInserted = false;
        
        try(Connection connection = getConnection(); PreparedStatement pstmt = connection.prepareStatement(INSERT_SESSION);){
            pstmt.setString(1, sessionBean.getStudentName());
            pstmt.setString(2, sessionBean.getBranchLocation());
            pstmt.setString(3, sessionBean.getLessonType());
            pstmt.setString(4, sessionBean.getStatus());
            rowInserted = pstmt.executeUpdate() > 0;
        }catch(SQLException e){
            e.printStackTrace();
        }
        return rowInserted;
    }
    
    public List<SessionBean> getAllSessions(){
        List<SessionBean> sessionBean = new ArrayList<>();
        
        try(Connection connection = getConnection(); PreparedStatement pstmt = connection.prepareStatement(SELECT_ALL_SESSIONS)){
            ResultSet rs = pstmt.executeQuery();
            while(rs.next()){
                int id = rs.getInt("session_id");
                String name = rs.getString("student_name");
                String branch = rs.getString("branch_location");
                String type = rs.getString("lesson_type");
                String status = rs.getString("status");
                
                sessionBean.add(new SessionBean(id, name, branch, type, status));
          
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return sessionBean;
    }
}