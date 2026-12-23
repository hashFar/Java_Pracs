import javax.swing.*;
import java.awt.*;

public class BookIssueAndReturn extends JPanel {

          public BookIssueAndReturn() {
                    setLayout(new BorderLayout(15, 15));
                    setBackground(Color.WHITE);
                    setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

                    JLabel heading = new JLabel("Book Circulation");
                    heading.setFont(new Font("Arial", Font.BOLD, 20));
                    heading.setForeground(Color.WHITE);
                    heading.setBackground(new Color(30, 65, 175));
                    heading.setOpaque(true);

                    add(heading, BorderLayout.NORTH);

                    JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
                    centerPanel.setBackground(Color.WHITE);

                    JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
                    searchPanel.setBackground(Color.WHITE);

                    JLabel searchLabel = new JLabel("Search Member:");
                    searchLabel.setFont(new Font("Arial", Font.BOLD, 14));

                    JTextField searchText = new JTextField("MEM-204", 15);

                    JButton searchButton = new JButton("Search");
                    searchButton.setBackground(new Color(35, 100, 220));
                    searchButton.setForeground(Color.WHITE);

                    searchPanel.add(searchLabel);
                    searchPanel.add(searchText);
                    searchPanel.add(searchButton);

                    centerPanel.add(searchPanel, BorderLayout.NORTH);

                    JPanel infoPanel = new JPanel(new GridLayout(4, 2, 10, 15));
                    infoPanel.setBackground(Color.WHITE);

                    infoPanel.add(new JLabel("Book Title:"));
                    infoPanel.add(new JLabel("Operating Systems"));

                    infoPanel.add(new JLabel("Member:"));
                    infoPanel.add(new JLabel("Siddharth Rao"));

                    infoPanel.add(new JLabel("Due Date:"));
                    infoPanel.add(new JLabel("05-12-2026"));

                    infoPanel.add(new JLabel("Status:"));
                    infoPanel.add(new JLabel("Issued"));

                    centerPanel.add(infoPanel, BorderLayout.CENTER);
                    add(centerPanel, BorderLayout.CENTER);

                    JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 15, 10));
                    buttonPanel.setBackground(Color.WHITE);

                    JButton issueBook = new JButton("Issue Book");
                    JButton returnBook = new JButton("Return Book");
                    JButton fineDue = new JButton("Fine Due");

                    issueBook.setBackground(new Color(40, 150, 90));
                    issueBook.setForeground(Color.WHITE);

                    returnBook.setBackground(new Color(230, 110, 40));
                    returnBook.setForeground(Color.WHITE);

                    fineDue.setBackground(new Color(210, 40, 40));
                    fineDue.setForeground(Color.WHITE);

                    buttonPanel.add(issueBook);
                    buttonPanel.add(returnBook);
                    buttonPanel.add(fineDue);

                    add(buttonPanel, BorderLayout.SOUTH);

                    issueBook.addActionListener(e -> JOptionPane.showMessageDialog(this, "Book Issued Successfully!"));

                    returnBook.addActionListener(
                                        e -> JOptionPane.showMessageDialog(this, "Book Returned Successfully!"));

                    fineDue.addActionListener(e -> JOptionPane.showMessageDialog(this, "Fine Due Checked."));
          }

          public static void main(String[] args) {
                    JFrame frame = new JFrame("Library Management System");

                    frame.setSize(600, 400);
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.add(new BookIssueAndReturn());
                    frame.setLocationRelativeTo(null);
                    frame.setVisible(true);
          }
}