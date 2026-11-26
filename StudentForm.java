import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class StudentForm extends JFrame {
    JTextField id=new JTextField(10), name=new JTextField(18), birth=new JTextField(10),
            gender=new JTextField(10), address=new JTextField(18), phone=new JTextField(12), classId=new JTextField(10);
    DefaultTableModel model = new DefaultTableModel(new String[]{"Mã SV","Họ tên","Ngày sinh (yyyy-mm-dd)","Giới tính","Địa chỉ","SĐT","Mã lớp"},0);
    JTable table=new JTable(model);

    public StudentForm() {
        setTitle("Form 1 - Quản lý sinh viên"); setSize(900,560); setLocationRelativeTo(null);
        JPanel fields=new JPanel(new GridLayout(4,4,6,6));
        fields.add(new JLabel("Mã SV")); fields.add(id); fields.add(new JLabel("Họ tên")); fields.add(name);
        fields.add(new JLabel("Ngày sinh")); fields.add(birth); fields.add(new JLabel("Giới tính")); fields.add(gender);
        fields.add(new JLabel("Địa chỉ")); fields.add(address); fields.add(new JLabel("Điện thoại")); fields.add(phone);
        fields.add(new JLabel("Mã lớp")); fields.add(classId); fields.add(new JLabel("")); fields.add(new JLabel(""));
        JButton add=new JButton("Thêm"), update=new JButton("Sửa"), delete=new JButton("Xóa"), clear=new JButton("Làm mới");
        JPanel buttons=new JPanel(); buttons.add(add); buttons.add(update); buttons.add(delete); buttons.add(clear);
        add(fields,BorderLayout.NORTH); add(new JScrollPane(table),BorderLayout.CENTER); add(buttons,BorderLayout.SOUTH);
        loadData();
        add.addActionListener(e -> insert()); update.addActionListener(e -> update()); delete.addActionListener(e -> delete());
        clear.addActionListener(e -> clearFields());
        table.getSelectionModel().addListSelectionListener(e -> {if(!e.getValueIsAdjusting() && table.getSelectedRow()>=0) fillFields();});
    }
    void loadData(){
        model.setRowCount(0);
        String sql="SELECT MaSV, HoTen, NgaySinh, GioiTinh, DiaChi, SDT, MaLop FROM SinhVien";
        try(Connection c=DBConnection.getConnection(); Statement s=c.createStatement(); ResultSet r=s.executeQuery(sql)){
            while(r.next()) model.addRow(new Object[]{r.getString(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5),r.getString(6),r.getString(7)});
        }catch(Exception ex){ JOptionPane.showMessageDialog(this,"Không tải được dữ liệu: "+ex.getMessage());}
    }
    void insert(){
        String sql="INSERT INTO SinhVien(MaSV,HoTen,NgaySinh,GioiTinh,DiaChi,SDT,MaLop) VALUES(?,?,?,?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            bind(p); p.executeUpdate(); loadData(); JOptionPane.showMessageDialog(this,"Thêm sinh viên thành công!");
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Thêm thất bại: "+ex.getMessage());}
    }
    void update(){
        String sql="UPDATE SinhVien SET HoTen=?,NgaySinh=?,GioiTinh=?,DiaChi=?,SDT=?,MaLop=? WHERE MaSV=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,name.getText().trim()); p.setDate(2,Date.valueOf(birth.getText().trim()));
            p.setString(3,gender.getText().trim()); p.setString(4,address.getText().trim()); p.setString(5,phone.getText().trim());
            p.setString(6,classId.getText().trim()); p.setString(7,id.getText().trim());
            if(p.executeUpdate()>0){loadData();JOptionPane.showMessageDialog(this,"Cập nhật thành công!");}
            else JOptionPane.showMessageDialog(this,"Không tìm thấy mã sinh viên để sửa.");
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Sửa thất bại: "+ex.getMessage());}
    }
    void delete(){
        if(JOptionPane.showConfirmDialog(this,"Bạn có chắc muốn xóa sinh viên này?","Xác nhận",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("DELETE FROM SinhVien WHERE MaSV=?")){
            p.setString(1,id.getText().trim()); p.executeUpdate(); loadData(); clearFields();
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Xóa thất bại: "+ex.getMessage());}
    }
    void bind(PreparedStatement p)throws SQLException{
        p.setString(1,id.getText().trim()); p.setString(2,name.getText().trim());
        p.setDate(3,Date.valueOf(birth.getText().trim())); p.setString(4,gender.getText().trim());
        p.setString(5,address.getText().trim()); p.setString(6,phone.getText().trim()); p.setString(7,classId.getText().trim());
    }
    void fillFields(){
        int row=table.getSelectedRow();
        id.setText(String.valueOf(model.getValueAt(row,0))); name.setText(String.valueOf(model.getValueAt(row,1)));
        birth.setText(String.valueOf(model.getValueAt(row,2))); gender.setText(String.valueOf(model.getValueAt(row,3)));
        address.setText(String.valueOf(model.getValueAt(row,4))); phone.setText(String.valueOf(model.getValueAt(row,5)));
        classId.setText(String.valueOf(model.getValueAt(row,6)));
    }
    void clearFields(){id.setText("");name.setText("");birth.setText("");gender.setText("");address.setText("");phone.setText("");classId.setText("");table.clearSelection();}
}
