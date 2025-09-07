// it's basic admin maintaining the data of the students in the db via JDBC

import java.util.Scanner;
import java.sql.*;

public class admin_simulation_via_prepStatement {
    public static void main(String[] args) throws ClassNotFoundException {
        // importing the drivers
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Drivers loaded successfully");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        String url = "jdbc:mysql://localhost:3306/jdbc_trial";
        String user_name = "root";
        String password = "";


        //making the connections and statements;

        try {
            //establishing the connection
            Connection c = DriverManager.getConnection(url, user_name, password);

            while (true) {
                // Now here the program front working starts
                System.out.println("WELCOME TO THE SYSTEM:");
                System.out.println("<=======================>");
                System.out.println("1. Add the student.");
                System.out.println("2. Remove the Student.");
                System.out.println("3. List all the students.");
                System.out.println("4. Show specific student.");
                System.out.println("0. Exit.");

                Scanner sc = new Scanner(System.in);
                int input = sc.nextInt();


                if (input < 0 || input > 4) {
                    System.out.println("Invalid Input Try Again....");
                    System.out.println("|~~~~~~~~~~~~~~~~~~~~~~~~~~~~|");
                    continue;// unsure

                }
                //switch cases
                switch (input) {

                    case 0:
                        System.out.println("Exiting...");
                        sc.close();
                        c.close();  // Close connection
                        System.exit(0);  // End program

                    case 1:
                        System.out.println("Enter the details.");
                        System.out.println("ID");
                        int id_insert = sc.nextInt();
                        System.out.println("Name");
                        String name_insert = sc.next();
                        System.out.println("Father Name");
                        String so_insert = sc.next();
                        System.out.println("Age ");
                        int age_insert = sc.nextInt();
                        System.out.println("Gender ");
                        String gender_insert = sc.next();
                        System.out.println("City ");
                        String city_insert = sc.next();

                        String query_insert = "INSERT INTO student_details (id, name, father_name, age, gender, city) VALUES(?,?,?,?,?,?);";
                        //creating the preparedStatement for Running the queries
                        PreparedStatement ps = c.prepareStatement(query_insert);
                        // ADDING VALUES IN THE STATEMENT
                        ps.setInt(1, id_insert);
                        ps.setString(2, name_insert);
                        ps.setString(3, so_insert);
                        ps.setInt(4, age_insert);
                        ps.setString(5, gender_insert);
                        ps.setString(6, city_insert);

                        int rows_affected = ps.executeUpdate();
                        if (rows_affected > 0) {
                            System.out.println("Data inserted Successfully .");
                        } else {
                            System.out.println("Insertion Failed.");
                        }
                        break;
                    case 2:
                        System.out.println("Enter the ID:");
                        int id_remove = sc.nextInt();
                        String query_remove = "DELETE from student_details where ID = ?;";
                        PreparedStatement ps2 = c.prepareStatement(query_remove);
                        ps2.setInt(1, id_remove);
                        int deleted_rows = ps2.executeUpdate();
                        if (deleted_rows > 0) {
                            System.out.println("Data deleted !");
                        } else {
                            System.out.println("Deletion Failed !");
                        }
                        break;
                    case 3:
                        System.out.println("Here's the list of the Student.");
                        String query_retrieve = "SELECT * FROM STUDENT_DETAILS;";
                        PreparedStatement ps3 = c.prepareStatement(query_retrieve);
                        ResultSet rs = ps3.executeQuery();
                        while (rs.next()) {
                            int id_retrieve = rs.getInt("id");
                            String name_retrieve = rs.getString("name");
                            String so_retrieve = rs.getString("father_name");
                            int age_retrieve = rs.getInt("age");
                            String gender_retrieve = rs.getString("gender");
                            String city_retrieve = rs.getString("city");
                            System.out.println("<+--------------------------------+>");
                            System.out.println("ID :" + id_retrieve);
                            System.out.println("Name :" + name_retrieve);
                            System.out.println("Son_of :" + so_retrieve);
                            System.out.println("Age :" + age_retrieve);
                            System.out.println("Gender :" + gender_retrieve);
                            System.out.println("City :" + city_retrieve);
                            System.out.println("<+--------------------------------+>");


                        }
                        break;
                    case 4:
                        System.out.println("Enter the ID to get the Details :");
                        int id_retrieve_spec = sc.nextInt();
                        String query_retrieve_spec = "SELECT * FROM STUDENT_DETAILS WHERE ID = ?;";

                        PreparedStatement ps4 = c.prepareStatement(query_retrieve_spec);
                        ps4.setInt(1, id_retrieve_spec);
                        ResultSet rs4 = ps4.executeQuery();
                        while (rs4.next()) {
                            int temp = rs4.getInt("id");
                            if (temp == id_retrieve_spec) {
                                int id_retrieve = rs4.getInt("id");
                                String name_retrieve = rs4.getString("name");
                                String so_retrieve = rs4.getString("father_name");
                                int age_retrieve = rs4.getInt("age");
                                String gender_retrieve = rs4.getString("gender");
                                String city_retrieve = rs4.getString("city");
                                System.out.println("<+--------------------------------+>");
                                System.out.println("ID :" + id_retrieve);
                                System.out.println("Name :" + name_retrieve);
                                System.out.println("Son_of :" + so_retrieve);
                                System.out.println("Age :" + age_retrieve);
                                System.out.println("Gender :" + gender_retrieve);
                                System.out.println("City :" + city_retrieve);
                                System.out.println("<+--------------------------------+>");
                            }
                        }
                        break;
                    default:
                        System.out.println("Invalid Input.... Try Again.");
                        break;
                }
            }

        } catch (SQLException se) {
            System.out.println(se.getMessage());
        }
    }
}
