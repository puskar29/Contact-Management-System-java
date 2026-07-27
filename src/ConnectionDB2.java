import javax.swing.plaf.nimbus.State;
import java.sql.*;

public class ConnectionDB2 {
    public static void main(String[] args) {
        Connection connect = null;
        Statement statement = null;
        PreparedStatement ps = null;

        try {
            connect = JdbcUtil.getConnection();

            //Creating statement
            statement = connect.createStatement();

            //Execute query
//            String sql = "SELECT * FROM contact";
        String sql = "UPDATE contact set name='Rita' WHERE id=1";
            boolean status = statement.execute(sql);

            //Process the result
            if (status) {
                //Select
                System.out.println("If Block!");
                ResultSet rs = statement.getResultSet();
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));
                }
            } else {
                //Insert, update, delete
                System.out.println("Else Block!");
                int rows = statement.getUpdateCount();
                if (rows == 0) {
                    System.out.println("Operation Failed!");
                } else {
                    System.out.println("Operation Successful!");
                }
            }


        } catch (Exception e){
            e.printStackTrace();
        } finally {
            //Close the resources
            try {
                JdbcUtil.closeConnection(connect, statement);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
