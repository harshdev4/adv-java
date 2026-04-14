import java.sql.*;

public class ScrollableUpdate {
     public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/college";
            String user = "root";
            String password = "Himu@770";

           Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to MySQL!");

            Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
            ResultSet rs=st.executeQuery("SELECT  id,name from student");

            // Updation By using row
            // rs.absolute(5);
            // rs.updateString("name","tiwari");
            // rs.updateRow();

            // Updation by using id
            while(rs.next()){
                int line=rs.getInt("id");
                if(line==5){
                    rs.updateString("name","Sahas");
                    rs.updateRow();
                    break;
                }
            }

         //   Insertion
            // rs.moveToInsertRow();
            // rs.updateInt("id",5);
            // rs.updateString("name","Himu");
            // rs.insertRow();

            // Deletion
            // rs.absolute(5);
            // rs.deleteRow();
            // rs.close();
            // st.close();
            // con.close();
           
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
