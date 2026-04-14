import java.sql.*;
import java.util.*;
public class PreparedStatementExample {
   public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
    try {
         Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/college";
            String user = "root";
            String password = "Himu@770";

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Connected to MySQL!");
            // String query="insert into student(id,name) values(?,?)";
            // String query="update student set name=? where id=?";
            //  String query="delete from student where id=?";
            // PreparedStatement pst=con.prepareStatement(query);
            // pst.setString(1,"Himu");
            // pst.setInt(1,6);
            //  pst.setInt(1,7);
            // pst.setString(2,"Ayush");
            // pst.executeUpdate();
            // System.out.println("Deleted");
            int id=sc.nextInt();
            sc.nextLine();
            String name=sc.nextLine();
            String query="update  student set id=? where name=?";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setInt(1,id);
            pst.setString(2,name);
            pst.executeUpdate();
            // String query2="select * from student";
            // PreparedStatement pst1=con.prepareStatement(query2);
            // ResultSet rs=pst1.executeQuery();
            // while(rs.next()){
            //    System.out.println("id = "+rs.getInt(1)+" name  = "+rs.getString(2));
            // }

            con.close();
            // pst1.close();
            // rs.close();
            pst.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
   } 
}
