import java.sql.*;

public class SavePoint {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/college";
            String user = "root";
            String password = "Himu@770";

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Connected to MySQL!");
            con.setAutoCommit(false);
            Statement s=con.createStatement();
            s.executeUpdate("insert into student values(45,'vaishali')");
            System.out.println("insert data 1");
            Savepoint sp=con.setSavepoint("SP1");
            s.executeUpdate("insert into student values(42,'shweta')");
            System.out.println("insert data 2");
            con.rollback(sp);
            con.commit();
            System.out.println("transaction commited");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    
}
