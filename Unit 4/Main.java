import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
// for compilation ->  javac -cp ".;lib/mysql-connector-j-9.6.0.jar" Main.java
public class Main {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/college";
            String user = "root";
            String password = "Himu@770";

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Connected to MySQL!");

            Statement st = con.createStatement();
            // String query = "CREATE TABLE student(id INT PRIMARY KEY, name VARCHAR(20))";
            // st.executeUpdate(query);
            // System.out.println("created");
            // st.executeUpdate("INSERT INTO student VALUES(1,'Devansh')");
            // st.executeUpdate("INSERT INTO student VALUES(2,'Harsh')");
            // st.executeUpdate("INSERT INTO student VALUES(3,'Hemank')");
            // st.executeUpdate("INSERT INTO student VALUES(4,'Hemant')");
            // st.executeUpdate("INSERT INTO student VALUES(5,'tiwari')");
            // st.executeUpdate("INSERT INTO student VALUES(6,'Ayush')");
            // st.executeUpdate(" INSERT INTO student VALUES(7,'Devansh')");
            // st.executeUpdate(" DELETE FROM student WHERE id=6");
        //    int n= st.executeUpdate(" UPDATE  student SET name='Aryan' WHERE id=5");  // if i want to know how many rows effected after my query
        //    System.out.println(n+" rows effected");
        //     System.out.println("Data inserted successfully!");

        // SELECT QUERY
        String query="select * from student";
        ResultSet rs=st.executeQuery(query);
        while(rs.next()){
            int id=rs.getInt(1);
            String name=rs.getString("name");
            System.out.println(id+" "+name);
        }

            st.close();
            con.close();
            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}