
import java.sql.*;
import java.util.Scanner;

public class JDBCCrudProgram {

          public static void main(String[] args) {

                    Scanner sc = new Scanner(System.in);

                    try {
                              Class.forName("com.mysql.cj.jdbc.Driver");

                              Connection con = DriverManager.getConnection(
                                                  "jdbc:mysql://localhost:3306/college",
                                                  "root",
                                                  "root");

                              Statement stmt = con.createStatement();

                              int choice;

                              do {
                                        System.out.println("\n===== STUDENT MANAGEMENT =====");
                                        System.out.println("1. Insert Student");
                                        System.out.println("2. Display Students");
                                        System.out.println("3. Update Student");
                                        System.out.println("4. Delete Student");
                                        System.out.println("5. Exit");

                                        System.out.print("Enter your choice: ");
                                        choice = sc.nextInt();

                                        switch (choice) {

                                                  case 1:
                                                            System.out.print("Enter Roll No: ");
                                                            int roll = sc.nextInt();

                                                            sc.nextLine();

                                                            System.out.print("Enter Name: ");
                                                            String name = sc.nextLine();

                                                            System.out.print("Enter Course: ");
                                                            String course = sc.nextLine();

                                                            System.out.print("Enter Marks: ");
                                                            int marks = sc.nextInt();

                                                            String insert = "INSERT INTO student VALUES(" +
                                                                                roll + ",'" + name + "','" + course
                                                                                + "'," +
                                                                                marks + ")";

                                                            stmt.executeUpdate(insert);

                                                            System.out.println("Record Inserted!");
                                                            break;

                                                  case 2:
                                                            ResultSet rs = stmt.executeQuery(
                                                                                "SELECT * FROM student");

                                                            System.out.println("Roll No  Name  Course  Marks");

                                                            while (rs.next()) {
                                                                      System.out.println(
                                                                                          rs.getInt("rollno") + "  " +
                                                                                                              rs.getString("name")
                                                                                                              + "  " +
                                                                                                              rs.getString("course")
                                                                                                              + "  " +
                                                                                                              rs.getInt("marks"));
                                                            }

                                                            rs.close();
                                                            break;

                                                  case 3:
                                                            System.out.print("Enter Roll No to update: ");
                                                            int r = sc.nextInt();

                                                            System.out.print("Enter New Marks: ");
                                                            int m = sc.nextInt();

                                                            String update = "UPDATE student SET marks = " +
                                                                                m + " WHERE rollno = " + r;

                                                            int u = stmt.executeUpdate(update);

                                                            if (u > 0)
                                                                      System.out.println("Record Updated!");
                                                            else
                                                                      System.out.println("Record Not Found!");

                                                            break;

                                                  case 4:
                                                            System.out.print("Enter Roll No to delete: ");
                                                            int d = sc.nextInt();

                                                            String delete = "DELETE FROM student WHERE rollno = " + d;

                                                            int x = stmt.executeUpdate(delete);

                                                            if (x > 0)
                                                                      System.out.println("Record Deleted!");
                                                            else
                                                                      System.out.println("Record Not Found!");

                                                            break;

                                                  case 5:
                                                            System.out.println("Thank You!");
                                                            break;

                                                  default:
                                                            System.out.println("Invalid Choice!");
                                        }

                              } while (choice != 5);

                              stmt.close();
                              con.close();
                              sc.close();

                    } catch (Exception e) {
                              System.out.println(e);
                    }
          }
}
