import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class SearchForm extends JFrame {
    JTextField keyword=new JTextField(24);
    DefaultTableModel model=new DefaultTableModel(new String[]{"Mã SV","Họ tên","Ngày sinh","Giới tính","Địa chỉ","SĐT","Mã lớp"},0);
    JTable table=new JTable(model);
    public SearchForm(){
        setTitle("Form 3 - Tìm kiếm sinh viên");setSize(900,500);setLocationRelativeTo(null);
        JPanel top=new JPanel();top.add(new JLabel("Từ khóa (mã SV/tên/lớp):"));top.add(keyword);
        JButton search=new JButton("Tìm kiếm"), all=new JButton("Hiển thị tất cả");top.add(search);top.add(all);
        add(top,BorderLayout.NORTH);add(new JScrollPane(table),BorderLayout.CENTER);
        search.addActionListener(e->find());all.addActionListener(e->loadAll());
        loadAll();
    }
    void loadAll(){runQuery("SELECT MaSV,HoTen,NgaySinh,GioiTinh,DiaChi,SDT,MaLop FROM SinhVien",null);}
    void find(){
        String sql="SELECT MaSV,HoTen,NgaySinh,GioiTinh,DiaChi,SDT,MaLop FROM SinhVien WHERE MaSV LIKE ? OR HoTen LIKE ? OR MaLop LIKE ?";
        String q="%"+keyword.getText().trim()+"%";
        runQuery(sql,q);
    }
    void runQuery(String sql,String q){
        model.setRowCount(0);
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            if(q!=null){p.setString(1,q);p.setString(2,q);p.setString(3,q);}
            try(ResultSet r=p.executeQuery()){
                while(r.next())model.addRow(new Object[]{r.getString(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5),r.getString(6),r.getString(7)});
            }
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Truy vấn lỗi: "+ex.getMessage());}
    }
}
