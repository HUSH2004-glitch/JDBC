import java.sql.*;

public class connection {
    public static void main(String[] args) throws ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Drivers loaded successfully");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
       String url = "jdbc:mysql://localhost:3306/jdbc_trial";
        String user_name = "root";
        String password = "";
        String query = "Select * from student;";

        try{
            Connection con = DriverManager.getConnection(url,user_name,password);
            // Connection is an interface  and con is the instance have the value of url username and pass through getConnection method of DriverManager class
            System.out.println("Connection established successfully!");

            //Statement interface is used for running the query and geet the data through the con.createStatement()
            Statement s = con.createStatement();
            // After Running the query the  Data retrieved from the db will be stored in the instance of ResultSet(Interface);
            // executeQuery(""); requires a String in the parameter we usually provide  our Query in it , which will retrieve data from the and store it the resultSet instance ;
           ResultSet rs = s.executeQuery(query);

           // Retrieving the data from the ResultSet instance
            // we'll use the loop cause it goes through the data of whole table
            //rs.getdataType("column name in the db"); will be used ;
            while(rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String Father_name = rs.getString("son_of");
                int age = rs.getInt("Age");

                System.out.println("<==================================================>");
                System.out.println("ID :" + id);
                System.out.println("Name :" + name);
                System.out.println("Son of :" + Father_name);
                System.out.println("Age :" + age);
            }
            rs.close();
            s.close();
            con.close();
            }catch (SQLException E){
            System.out.println(E.getMessage());
        }
    }
}

