import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    public Main() {
        setTitle("Phần mềm Quản lý Sinh viên");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 360);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        JLabel title = new JLabel("PHẦN MỀM QUẢN LÝ SINH VIÊN", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(3,1,10,10));
        JButton btnStudents = new JButton("Form 1 - Quản lý sinh viên");
        JButton btnClasses = new JButton("Form 2 - Quản lý lớp");
        JButton btnSearch = new JButton("Form 3 - Tìm kiếm sinh viên");
        btnStudents.addActionListener(e -> new StudentForm().setVisible(true));
        btnClasses.addActionListener(e -> new ClassForm().setVisible(true));
        btnSearch.addActionListener(e -> new SearchForm().setVisible(true));
        panel.add(btnStudents); panel.add(btnClasses); panel.add(btnSearch);
        add(panel, BorderLayout.CENTER);
        JLabel note = new JLabel("Java Swing + SQL Server", SwingConstants.CENTER);
        add(note, BorderLayout.SOUTH);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
