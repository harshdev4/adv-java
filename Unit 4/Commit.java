import java.sql.*;
public class Commit {
    public static void main(String[] args) {
     Connection con = null;
     try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/college";
            String user = "root";
            String password = "Himu@770";
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to MySQL!");
            Statement st=con.createStatement();
            con.setAutoCommit(false);
            st.executeUpdate("insert into student values(20,'shipra')");
            con.commit();
     }
     catch(Exception e){
        e.printStackTrace();
        try {
            if(con != null) {
                con.rollback();
            }
        } catch(SQLException se) {
            se.printStackTrace();
        }
     }
    }
    
}
