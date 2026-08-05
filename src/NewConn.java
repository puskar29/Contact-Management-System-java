import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class NewConn {
    public static void main(String[] args){
        Connection connect = null;
//        Statement statement = null;
        PreparedStatement prs = null;

        try {
            connect = JdbcUtil.getConnection();

//        String sql = "INSERT INTO contact(id, name, address) VALUES(1, 'Shyam' , 'Btr'), (2, 'Ram', 'Ktm'), (3, 'Hari', 'Ltr')"; //Add Values
//        String sql = "UPDATE contact set name='Sita' WHERE id=2";
//        int rowAffected = statement.executeUpdate(sql);
            String query = "INSERT INTO contact(id, name, address) VALUES (?, ?, ?)";
            prs = connect.prepareStatement(query);

            System.out.println("Enter the following details: ");
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter your id: ");
            Integer id = sc.nextInt();

            System.out.println("Enter your name: ");
            String name = sc.next();

            System.out.println("Enter your address: ");
            String address = sc.next();

            prs.setInt(1, id);
            prs.setString(2, name);
            prs.setString(3, address);

            int rowAffected = prs.executeUpdate();

            //process the result
            if (rowAffected == 0) {
                System.out.println("Insert Failed");
            } else {
                System.out.println("Insert Successful");
            }
        } catch (SQLException e){
            e.printStackTrace();
        } finally {
            try {
                JdbcUtil.closeConnection(connect, prs);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

