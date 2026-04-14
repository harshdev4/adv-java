import java.sql.*;
public class BatchExample {
     public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/college";
            String user = "root";
            String password = "Himu@770";

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Connected to MySQL!");
            Statement s=con.createStatement();
            String s1="insert into student values(101,'kartik')";
            String s2="insert into student values(102,'bhaskar')";
            String s3="insert into student values(103,'ashutosh')";
            s.addBatch(s1);
            s.addBatch(s2);
            s.addBatch(s3);
            s.executeBatch();
            ResultSet rs=s.executeQuery("select * from student ");
            while(rs.next()){
                System.out.println("id = "+rs.getInt(1)+" name = "+rs.getString(2));
            }
            con.close();
            rs.close();
            s.close();

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
