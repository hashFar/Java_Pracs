
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {

          public static Connection getConnection() {
                    try {
                              Class.forName("com.mysql.cj.jdbc.Driver");

                              Connection con = DriverManager.getConnection(
                                                  "jdbc:mysql://localhost:3306/librarydb",
                                                  "root",
                                                  "root");

                              return con;

                    } catch (Exception e) {
                              System.out.println("Database connection failed.");
                              e.printStackTrace();
                              return null;
                    }
          }

          public static void createTables() {
                    try {
                              Connection con = getConnection();
                              Statement st = con.createStatement();

                              st.executeUpdate(
                                                  "CREATE TABLE IF NOT EXISTS circulation (" +
                                                                      "member_id VARCHAR(20) PRIMARY KEY, " +
                                                                      "member_name VARCHAR(50), " +
                                                                      "book_title VARCHAR(100), " +
                                                                      "due_date DATE, " +
                                                                      "status VARCHAR(20), " +
                                                                      "fine INT)");

                              st.close();
                              con.close();

                    } catch (Exception e) {
                              e.printStackTrace();
                    }
          }
}
