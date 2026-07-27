import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class PrepareStatement {
    public static void main(String[] args) {
        Connection connect = null;
        PreparedStatement pstmnt = null;

        try {
            connect = JdbcUtil.getConnection();

            String sql = "UPDATE contact SET name=?, address=? WHERE id=?";
            pstmnt = connect.prepareStatement(sql);

            Scanner in = new Scanner(System.in);
            System.out.println("Please enter the details to update: ");
            System.out.println("Enter the id need to be update: ");
            Integer id = in.nextInt();
            in.nextLine();

            System.out.println("Enter the name to update: ");
            String name = in.nextLine();

            System.out.println("Enter the address to update: ");
            String address = in.nextLine();

            in.close();
            pstmnt.setString(1, name);
            pstmnt.setString(2, address);

            pstmnt.setInt(3, id);


            int rowAffected = pstmnt.executeUpdate();

            if (rowAffected == 0) {
                System.out.println("Unable to update the data");
            } else {
                System.out.println("Data updated successfully");
            }

//            String query = "SELECT * FROM contact";
            String query = "SELECT name, address FROM contact WHERE id =5";
            PreparedStatement pss = connect.prepareStatement(query);
            ResultSet rs = pss.executeQuery();

            System.out.println("ID\tName\tAddress");
            System.out.println("----------------------------");

            if (rs.next()) {
                while (rs.next()) {
                    int cid = rs.getInt("id");
                    String cname = rs.getString("name");
                    String caddress = rs.getString("address");

                    System.out.println(cid + "\t" + cname + "\t" + caddress);
                }
            } else {
                System.out.println("Record invlaid!");
            }

        } catch (SQLException e) {
          e.printStackTrace();
        } finally {
            try {
                JdbcUtil.closeConnection(connect, pstmnt);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
