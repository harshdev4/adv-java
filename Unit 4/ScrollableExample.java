import java.sql.*;
public class ScrollableExample {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/college";
            String user = "root";
            String password = "Himu@770";

           Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to MySQL!");

            Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
            ResultSet rs=st.executeQuery("SELECT * from student");
            // while(rs.next()){
            //     System.out.println(rs.getInt(1)+" "+rs.getString(2));
            // }
            System.out.println("Now print in backward direction");
            rs.afterLast();
            while(rs.previous()){
                System.out.println(rs.getInt(1)+" "+rs.getString(2));
            }
            // If you want to explicitally print 5 row
            System.out.println("print 5 row");
            rs.absolute(5);
            System.out.println(rs.getInt(1)+" "+rs.getString(2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
