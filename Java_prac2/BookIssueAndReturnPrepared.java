
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class BookIssueAndReturnPrepared extends JPanel {

    Connection con;
    JTextField searchText;
    JLabel bookValue, memberValue, dateValue, statusValue;

    public BookIssueAndReturnPrepared() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        DBConnection.createTables();
con = DBConnection.getConnection();

        JLabel heading = new JLabel("Book Circulation");
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setForeground(Color.WHITE);
        heading.setBackground(new Color(30, 65, 175));
        heading.setOpaque(true);
        add(heading, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(10, 10));

        JPanel searchPanel = new JPanel();
        searchText = new JTextField("MEM-204", 15);
        JButton searchButton = new JButton("Search");

        searchPanel.add(new JLabel("Search Member:"));
        searchPanel.add(searchText);
        searchPanel.add(searchButton);
        center.add(searchPanel, BorderLayout.NORTH);

        JPanel infoPanel = new JPanel(new GridLayout(4, 2, 10, 15));

        infoPanel.add(new JLabel("Book Title:"));
        bookValue = new JLabel("-");
        infoPanel.add(bookValue);

        infoPanel.add(new JLabel("Member:"));
        memberValue = new JLabel("-");
        infoPanel.add(memberValue);

        infoPanel.add(new JLabel("Due Date:"));
        dateValue = new JLabel("-");
        infoPanel.add(dateValue);

        infoPanel.add(new JLabel("Status:"));
        statusValue = new JLabel("-");
        infoPanel.add(statusValue);

        center.add(infoPanel, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(1, 3, 15, 10));

        JButton issue = new JButton("Issue Book");
        JButton returnBook = new JButton("Return Book");
        JButton fine = new JButton("Fine Due");

        buttons.add(issue);
        buttons.add(returnBook);
        buttons.add(fine);
        add(buttons, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> searchMember());
        issue.addActionListener(e -> updateStatus("Issued"));
        returnBook.addActionListener(e -> updateStatus("Returned"));
        fine.addActionListener(e -> checkFine());
    }

    void searchMember() {
        try {
            String sql = "SELECT * FROM circulation WHERE member_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, searchText.getText());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                bookValue.setText(rs.getString("book_title"));
                memberValue.setText(rs.getString("member_name"));
                dateValue.setText(rs.getString("due_date"));
                statusValue.setText(rs.getString("status"));
            } else {
                JOptionPane.showMessageDialog(this, "Member Not Found!");
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void updateStatus(String status) {
        try {
            String sql = "UPDATE circulation SET status=?, due_date=CURDATE() "
                    + "WHERE member_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setString(2, searchText.getText());

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Book " + status + " Successfully!");
                searchMember();
            } else {
                JOptionPane.showMessageDialog(this, "Member Not Found!");
            }

            ps.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void checkFine() {
        try {
            String sql = "SELECT GREATEST(DATEDIFF(CURDATE(), due_date), 0) * 5 AS fine "
                    + "FROM circulation WHERE member_id=? AND status='Issued'";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, searchText.getText());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this,
                        "Fine Due: Rs. " + rs.getInt("fine"));
            } else {
                JOptionPane.showMessageDialog(this, "No active issue found!");
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Library Management System");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new BookIssueAndReturnPrepared());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
