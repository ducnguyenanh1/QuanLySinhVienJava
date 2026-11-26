import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ClassForm extends JFrame {
    JTextField code=new JTextField(12), name=new JTextField(20), faculty=new JTextField(20);
    DefaultTableModel model=new DefaultTableModel(new String[]{"Mã lớp","Tên lớp","Khoa"},0);
    JTable table=new JTable(model);
    public ClassForm(){
        setTitle("Form 2 - Quản lý lớp");setSize(650,420);setLocationRelativeTo(null);
        JPanel top=new JPanel(new GridLayout(2,3,5,5));top.add(new JLabel("Mã lớp"));top.add(new JLabel("Tên lớp"));top.add(new JLabel("Khoa"));
        top.add(code);top.add(name);top.add(faculty);
        JButton add=new JButton("Thêm"), update=new JButton("Sửa"), delete=new JButton("Xóa"), clear=new JButton("Làm mới");
        JPanel bottom=new JPanel();bottom.add(add);bottom.add(update);bottom.add(delete);bottom.add(clear);
        add(top,BorderLayout.NORTH);add(new JScrollPane(table),BorderLayout.CENTER);add(bottom,BorderLayout.SOUTH);
        refresh();
        add.addActionListener(e->insert());update.addActionListener(e->update());delete.addActionListener(e->delete());clear.addActionListener(e->clear());
        table.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting()&&table.getSelectedRow()>=0)fill();});
    }
    void refresh(){
        model.setRowCount(0);
        try(Connection c=DBConnection.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT MaLop,TenLop,Khoa FROM Lop")){
            while(r.next())model.addRow(new Object[]{r.getString(1),r.getString(2),r.getString(3)});
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Tải lớp lỗi: "+ex.getMessage());}
    }
    void insert(){
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO Lop(MaLop,TenLop,Khoa) VALUES(?,?,?)")){
            p.setString(1,code.getText().trim());p.setString(2,name.getText().trim());p.setString(3,faculty.getText().trim());p.executeUpdate();refresh();
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Thêm lỗi: "+ex.getMessage());}
    }
    void update(){
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE Lop SET TenLop=?,Khoa=? WHERE MaLop=?")){
            p.setString(1,name.getText().trim());p.setString(2,faculty.getText().trim());p.setString(3,code.getText().trim());
            p.executeUpdate();refresh();
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Sửa lỗi: "+ex.getMessage());}
    }
    void delete(){
        if(JOptionPane.showConfirmDialog(this,"Xóa lớp đã chọn?","Xác nhận",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM Lop WHERE MaLop=?")){
            p.setString(1,code.getText().trim());p.executeUpdate();refresh();clear();
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Xóa lỗi (lớp có sinh viên có thể không xóa được): "+ex.getMessage());}
    }
    void fill(){int r=table.getSelectedRow();code.setText(String.valueOf(model.getValueAt(r,0)));name.setText(String.valueOf(model.getValueAt(r,1)));faculty.setText(String.valueOf(model.getValueAt(r,2)));}
    void clear(){code.setText("");name.setText("");faculty.setText("");table.clearSelection();}
}
