import java.sql.*;

// JDBC url -> jdbc://postgresql://localhost:5432/Contact-Management
public class ConnectionDB {
    public static void main(String[] args) throws SQLException {

        String url = "jdbc:postgresql://localhost:5432/Contact-Management";
        String user = "postgres";
        String password = "";

        Connection connect = DriverManager.getConnection(url, user, password);


        //Creating Statement
        Statement statement = connect.createStatement();

        //execute query
//        String sql = "INSERT INTO contact(id, name, address) VALUES(1, 'Shyam' , 'Btr'), (2, 'Ram', 'Ktm'), (3, 'Hari', 'Ltr')"; //Add Values
//        String sql = "UPDATE contact set name='Sita' WHERE id=2";
//        int rowAffected = statement.executeUpdate(sql);
//
//        //process the result
//        if (rowAffected == 0){
//            System.out.println("Failed");
//        } else {
//            System.out.println("Successful");
//        }

        //Deleting data
        String del = "DELETE FROM contact WHERE id=2";
        statement.executeUpdate(del);

//        Retrieve the data
        String sql = "SELECT * FROM contact";
        ResultSet rs = statement.executeQuery(sql);

        while (rs.next()){
//            int id = rs.getInt(1);
//            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(2));
            System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getString("address"));
        }




        //close the resources
//        rs.close();
        statement.close();
        connect.close();
    }
}